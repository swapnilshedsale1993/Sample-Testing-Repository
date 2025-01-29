#!/bin/bash -e

# First parameter to script is configuration
which node
node --version

npm install
npm run ng build -- --configuration --project Sample-Repository-Testing --stats-json