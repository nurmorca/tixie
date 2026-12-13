package database

import "fmt"

type Config struct {
	Host                  string
	Port                  string
	Username              string
	Password              string
	DBname                string
	MaxConnection         string
	MaxConnectionIdleTime string
}

func (c Config) DSN() string {
	return fmt.Sprintf("host=%s port=%s user=%s password=%s dbname=%s sslmode=disable",
		c.Host, c.Port, c.Username, c.Password, c.DBname)
}
