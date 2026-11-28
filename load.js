import http from 'k6/http';
import { check, sleep } from 'k6';

const BASE = __ENV.BASE_URL || 'http://localhost';
const JSON_HEADERS = { 'Content-Type': 'application/json' };

export const options = {
  stages: [
    { duration: '30s', target: 20 },   // ramp up
    { duration: '1m',  target: 20 },   // hold
    { duration: '30s', target: 0 },    // ramp down
  ],
  thresholds: {
    http_req_failed:   ['rate<0.01'],  // under 1% errors
    http_req_duration: ['p(95)<500'],  // 95% of requests under 500ms
  },
};

export function setup() {
  const email = `k6-${Date.now()}@example.com`;
  const password = 'Passw0rd!';

  const reg = http.post(`${BASE}/api/user/register`, JSON.stringify({
    email, password, firstName: 'K6', lastName: 'Test', phoneNumber: '5551234567',
  }), { headers: JSON_HEADERS });
  check(reg, { 'registered': (r) => r.status === 201 });

  const login = http.post(`${BASE}/api/auth/login`,
    JSON.stringify({ email, password }), { headers: JSON_HEADERS });
  check(login, { 'logged in': (r) => r.status === 200 });

  return { token: login.json('token'), userId: reg.json('id') };
}

export default function (data) {
  const params = { headers: { Authorization: `Bearer ${data.token}` } };

  const events = http.get(`${BASE}/api/event/`, params);
  check(events, { 'events 200': (r) => r.status === 200 });

  const me = http.get(`${BASE}/api/user/${data.userId}`, params);
  check(me, { 'profile 200': (r) => r.status === 200 });

  sleep(1);
}