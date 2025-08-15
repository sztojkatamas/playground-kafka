import http from 'k6/http';
import { group, sleep, check } from 'k6';

export const options = {
  discardResponseBodies: false,
  scenarios: {
    test_case: {
  	executor: 'ramping-vus',
  	startVUs: 0,
  	stages: [
  		{ duration: '5s', target: 5 },
  		{ duration: '10s', target: 20 },{ duration: '10s', target: 150 },
  		{ duration: '5s', target: 0 },
  	],
    gracefulRampDown: '5s',
  }}
};


export default function () {

  // NOTE!!! Using the container name of the app we created
	const url = 'http://kafkaapp:8088/data';
	const payload = "This is a message";

	const params = { headers: {'Content-Type': 'application/json',},};
  http.setResponseCallback(
    http.expectedStatuses(200)
  );
	const res = http.post(url, payload, params);

  const statusCode = res.status;

  check(res, {
    'is status 200 or 429': (r) => r.status === 200,    
  });
  
  sleep(0.1) // Not to kill the machine
}