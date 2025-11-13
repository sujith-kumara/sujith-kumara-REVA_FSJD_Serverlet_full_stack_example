# Dockerfile for Frontend (React Application)
#
# This Dockerfile builds the React app and serves it using Nginx.
#
# STAGES:
# 1. Node Build Stage: Builds the React application
# 2. Nginx Runtime Stage: Serves the built static files

# Stage 1: Build React Application
FROM node:18-alpine AS build

# Set working directory
WORKDIR /app

# Copy package.json and package-lock.json (if exists)
# This allows Docker to cache dependencies
COPY package*.json ./

# Install dependencies
RUN npm install

# Copy source code
COPY . .

# Build the React application
# This creates optimized production build in 'build' directory
RUN npm run build

# Stage 2: Nginx Runtime
FROM nginx:alpine

# Copy built React app from build stage to Nginx html directory
# Nginx serves files from /usr/share/nginx/html
COPY --from=build /app/build /usr/share/nginx/html

# Copy custom Nginx configuration (optional)
# This can be used to configure proxy settings, CORS, etc.
COPY nginx.conf /etc/nginx/conf.d/default.conf

# Expose port 80 (Nginx default HTTP port)
EXPOSE 80

# Start Nginx
CMD ["nginx", "-g", "daemon off;"]

