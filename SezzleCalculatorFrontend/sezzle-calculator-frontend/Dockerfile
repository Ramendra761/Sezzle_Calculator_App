# ---------- Build Stage ----------
FROM node:20-alpine AS builder

# Create application directory
WORKDIR /app

# Copy dependency files
COPY package*.json ./

# Install dependencies
RUN npm install

# Copy application source code
COPY . .

# Build the React application
RUN npm run build


# ---------- Production Stage ----------
FROM nginx:alpine

# Copy React build files to Nginx
COPY --from=builder /app/build /usr/share/nginx/html

# Expose Nginx port
EXPOSE 80

# Start Nginx
CMD ["nginx", "-g", "daemon off;"]