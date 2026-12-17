# Use Nginx as our web server
FROM nginx:alpine

# Copy website files into Nginx web directory
COPY index.html /usr/share/nginx/html/
COPY styles.css /usr/share/nginx/html/
COPY script.js /usr/share/nginx/html/

# Expose the web server port
EXPOSE 80
