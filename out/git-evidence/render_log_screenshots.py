from pathlib import Path
from PIL import Image, ImageDraw, ImageFont

ROOT = Path(r"C:\Users\86159\Desktop\Lab1-2023112455\out\git-evidence")
LOGS = ROOT / "logs"
SHOTS = ROOT / "screenshots"
SHOTS.mkdir(parents=True, exist_ok=True)

SELECTED = [
    "03_r2_first_commit",
    "04_r3_diff_after_first_edit",
    "07_r6_undo_last_commit",
    "10_r8_remote_setup",
    "11_r9_push_master",
    "17_r6_merge_c4_into_b1",
    "19_r8_branch_merge_status",
    "21_r10_push_student_branch",
    "22_r11_version_tree",
]

font = ImageFont.load_default()
line_height = 18
padding = 20
width = 1460
bg = (15, 23, 42)
fg = (226, 232, 240)
accent = (56, 189, 248)

for name in SELECTED:
    text = (LOGS / f"{name}.txt").read_text(encoding="utf-8", errors="ignore")
    lines = text.splitlines()
    wrapped = []
    for line in lines:
        if not line:
            wrapped.append("")
            continue
        while len(line) > 150:
            wrapped.append(line[:150])
            line = line[150:]
        wrapped.append(line)

    height = padding * 2 + line_height * (len(wrapped) + 3)
    image = Image.new("RGB", (width, max(height, 220)), bg)
    draw = ImageDraw.Draw(image)
    draw.rectangle((0, 0, width, 48), fill=(30, 41, 59))
    draw.text((padding, 14), f"{name}.txt", font=font, fill=accent)

    y = 64
    for line in wrapped:
        draw.text((padding, y), line, font=font, fill=fg)
        y += line_height

    image.save(SHOTS / f"{name}.png")
