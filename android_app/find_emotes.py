import cv2
import numpy as np
import os

img = cv2.imread('/Users/chandankumar/.gemini/antigravity/brain/7eb22164-f2ff-416b-bfbf-596587411a78/media__1777713063088.png')
# Find all bounding boxes of bright blue
b, g, r = cv2.split(img)
_, mask = cv2.threshold(b, 100, 255, cv2.THRESH_BINARY)
contours, _ = cv2.findContours(mask, cv2.RETR_EXTERNAL, cv2.CHAIN_APPROX_SIMPLE)

for cnt in contours:
    x, y, w, h = cv2.boundingRect(cnt)
    if w > 50 and h > 50:
        print(f"Candidate: x={x}, y={y}, w={w}, h={h}")
