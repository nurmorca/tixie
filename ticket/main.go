package main

import (
	"context"
	"fmt"
	"log"
	"os"
	"ticket/common/app"
	"ticket/common/cache"
	"ticket/common/database"
	"ticket/controller"
	"ticket/repository"
	"ticket/service"

	"github.com/labstack/echo/v4"
)

func main() {
	ctx := context.Background()
	e := echo.New()
	configManager := app.NewConfigManager()
	dbPool := database.GetConnectionPool(ctx, configManager.PostgreSqlConfig)
	if err := database.RunMigrations(configManager.PostgreSqlConfig); err != nil {
		log.Fatalf("migration failed: %v", err)
	}
	rdb := cache.GetRedisClient(ctx, configManager.RedisConfig)
	ticketRepository := repository.NewTicketRepository(dbPool)
	ticketService := service.NewTicketService(ticketRepository, rdb)
	productController := controller.NewTicketController(ticketService)
	secret := []byte(os.Getenv("JWT_SECRET"))
	if len(secret) < 32 {
		log.Fatal("JWT_SECRET must be set and at least 32 bytes")
	}
	productController.RegisterRoutes(e, secret)
	for _, r := range e.Routes() {
		fmt.Printf("ROUTE: %s %s\n", r.Method, r.Path)
	}
	e.Logger.Fatal(e.Start(":8081"))
}
