#!/bin/bash
# run-local.sh — Load .env file and start the Spring Boot app locally
# Usage: bash run-local.sh

if [ ! -f .env ]; then
  echo "Error: .env file not found. Copy .env.example to .env and fill in your values."
  exit 1
fi

# Export all variables from .env (ignores comment lines)
set -a
source .env
set +a

echo "Environment loaded. Starting Spring Boot..."
mvn spring-boot:run
