import random
from PIL import Image, ImageDraw, ImageFont

N = 128
img = Image.new('RGBA', (N, N), (0, 0, 0, 0))
px = img.load()
rnd = random.Random(4)

def put(x, y, c):
    if 0 <= x < N and 0 <= y < N:
        px[x, y] = c

def rect(x0, y0, x1, y1, c):
    for y in range(y0, y1 + 1):
        for x in range(x0, x1 + 1):
            put(x, y, c)

def rrect(x0, y0, x1, y1, r, c):
    for y in range(y0, y1 + 1):
        for x in range(x0, x1 + 1):
            dx = max(x0 + r - x, 0, x - (x1 - r))
            dy = max(y0 + r - y, 0, y - (y1 - r))
            if dx * dx + dy * dy <= r * r:
                put(x, y, c)

stone = [(118, 118, 118), (128, 128, 128), (138, 138, 138), (108, 108, 108), (146, 146, 146)]
B = 2
for by in range(0, N, B):
    for bx in range(0, N, B):
        c = rnd.choices(stone, weights=[5, 6, 4, 3, 2])[0] + (255,)
        rect(bx, by, bx + B - 1, by + B - 1, c)
for y in range(N):
    for x in range(N):
        d = min(x, N - 1 - x) // B + min(y, N - 1 - y) // B
        if d < 3 and (min(x, N - 1 - x) < 3 * B and min(y, N - 1 - y) < 3 * B):
            px[x, y] = (0, 0, 0, 0)
for y in range(N):
    for x in range(N):
        p = px[x, y]
        if not p[3]:
            continue
        top = min(x, y) < 2 * B
        bot = max(x, y) >= N - 2 * B
        if top and not bot:
            px[x, y] = tuple(min(255, v + 26) for v in p[:3]) + (255,)
        elif bot:
            px[x, y] = tuple(max(0, v - 34) for v in p[:3]) + (255,)

OUT = (14, 12, 20, 255)
SIDE = (40, 38, 52, 255)
SIDE_D = (30, 28, 40, 255)
FACE = (66, 64, 82, 255)
FACE_HI = (92, 90, 112, 255)
ACC = (128, 72, 230, 255)
x0, y0, x1, y1 = 14, 16, 113, 115
rrect(x0, y0, x1, y1, 10, OUT)
rrect(x0 + 2, y0 + 2, x1 - 2, y1 - 2, 8, SIDE)
rrect(x0 + 2, y0 + 70, x1 - 2, y1 - 2, 8, SIDE_D)
fx0, fy0, fx1, fy1 = 22, 20, 105, 99
rrect(fx0 - 2, fy0 - 0, fx1 + 2, fy1 + 2, 9, OUT)
rrect(fx0, fy0 + 2, fx1, fy1, 8, FACE)
rrect(fx0, fy0 + 2, fx1, fy0 + 12, 8, FACE_HI)
rect(fx0 + 4, fy0 + 9, fx1 - 4, fy0 + 12, FACE)
rect(fx0 + 8, fy1 - 4, fx1 - 8, fy1 - 3, ACC)

FONT = 'C:/Windows/Fonts/malgunbd.ttf'

def glyph(ch, height):
    big = ImageFont.truetype(FONT, 400)
    im = Image.new('L', (600, 600), 0)
    ImageDraw.Draw(im).text((50, 0), ch, font=big, fill=255)
    im = im.crop(im.getbbox())
    w = max(1, round(im.width * height / im.height))
    return im.resize((w, height), Image.LANCZOS)

GH = 26
parts = [glyph('한', GH), glyph('/', GH - 2), glyph('영', GH + 1)]
gap = 3
total = sum(p.width for p in parts) + gap * (len(parts) - 1)
tw = Image.new('L', (N, N), 0)
cx = (fx0 + fx1) // 2 - total // 2
cy = (fy0 + fy1) // 2 - GH // 2 - 1
x = cx
for p in parts:
    tw.paste(p, (x, cy + (GH - p.height + 1) // 2))
    x += p.width + gap
tp = tw.load()
SH = (28, 26, 38, 255)
W = (255, 255, 255, 255)
for y in range(N - 2):
    for x in range(N - 2):
        if tp[x, y] > 120:
            put(x + 2, y + 2, SH)
for y in range(N):
    for x in range(N):
        if tp[x, y] > 120:
            put(x, y, W)
print('widths', [p.width for p in parts], 'total', total)

img.save('logo128.png')
for s in (512, 400, 256):
    img.resize((s, s), Image.NEAREST).save(f'logo{s}.png')
