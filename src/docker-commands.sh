#!/bin/bash

# Build Docker image
docker build -t angular-project .

# Run Docker container
docker run --rm -v $(pwd):/usr/src/app -w /usr/src/app -p 4200:4200 angular-project ng serve --host 0.0.0.0
