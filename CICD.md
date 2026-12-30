# CI/CD setup

push to main -> Maven build and JUnit tests -> npm build -> Docker images -> Docker Hub
-> Ansible deploys to AWS EC2 -> health check

## Run on your laptop (Docker Desktop running)
    copy .env.example .env      (then edit .env with your own values)
    docker compose up -d --build
App: http://localhost:3002   Health: http://localhost:8085/actuator/health

Registration sends an OTP email, so MAIL_USERNAME and MAIL_PASSWORD (a Gmail app password) must be real.

## GitHub: Settings -> Secrets and variables -> Actions
Secrets for the image push: DOCKERHUB_USERNAME, DOCKERHUB_TOKEN
Secrets for deployment: EC2_HOST, EC2_SSH_KEY, DB_PASSWORD, JWT_SECRET, MAIL_USERNAME,
MAIL_PASSWORD, ADMIN_REGISTRATION_CODE (do not use a single quote ' in these values)
Variable: DEPLOY_ENABLED = true (only when the EC2 server is ready)

## AWS server
Ubuntu 24.04 EC2 instance. Security group: port 80 for users, port 22 for the GitHub runner
(runner IPs change, so use key login only and stop the instance when not in use).
This is plain HTTP for practice: do not enter real passwords.

## Monitoring
The health check runs at deployment time. It is not continuous monitoring.
