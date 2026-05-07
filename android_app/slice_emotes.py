import cv2
import os

img = cv2.imread('/Users/chandankumar/.gemini/antigravity/brain/7eb22164-f2ff-416b-bfbf-596587411a78/media__1777713063088.png')
out_dir = '/Users/chandankumar/Izooto_Automation/daily diamond /android_app/app/src/main/assets/emotes'
os.makedirs(out_dir, exist_ok=True)

width = 220
height = 145
hw = width // 2
hh = height // 2

centers = [
    (167, 273), (409, 273),
    (167, 440), (409, 440),
    (167, 607), (409, 607),
    (167, 773), (409, 773),
    (167, 940), (409, 940)
]

for i, (cx, cy) in enumerate(centers):
    x1 = cx - hw
    y1 = cy - hh
    x2 = cx + hw
    y2 = cy + hh
    # clip just in case
    y1 = max(0, y1)
    y2 = min(img.shape[0], y2)
    x1 = max(0, x1)
    x2 = min(img.shape[1], x2)
    
    cropped = img[y1:y2, x1:x2]
    filename = f'emote_icon_{i+1}.png'
    cv2.imwrite(os.path.join(out_dir, filename), cropped)
    print(f"Saved {filename}")
