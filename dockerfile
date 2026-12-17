# Use Nginx as our web server
FROM nginx:alpine

# Copy website files into Nginx web directory
COPY index.html /usr/share/nginx/html/
COPY style.css /usr/share/nginx/html/
COPY app.js /usr/share/nginx/html/

# Expose the web server port
EXPOSE 80
