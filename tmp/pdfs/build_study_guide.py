from pathlib import Path
import re
from reportlab.lib import colors
from reportlab.lib.enums import TA_CENTER
from reportlab.lib.pagesizes import A4
from reportlab.lib.styles import getSampleStyleSheet, ParagraphStyle
from reportlab.lib.units import mm
from reportlab.platypus import SimpleDocTemplate, Paragraph, Spacer, PageBreak, KeepTogether, HRFlowable

root = Path.cwd()
source = root / 'SYSTEMS_INFORMATION_ARCHITECTURE_TEST_PREPARATION.md'
out = root / 'output' / 'pdf' / 'SYSTEMS_INFORMATION_ARCHITECTURE_TEST_PREPARATION.pdf'
out.parent.mkdir(parents=True, exist_ok=True)

styles = getSampleStyleSheet()
navy = colors.HexColor('#17324D')
teal = colors.HexColor('#147D86')
styles.add(ParagraphStyle(name='DocTitle', parent=styles['Title'], fontName='Helvetica-Bold', fontSize=23, leading=28, textColor=navy, alignment=TA_CENTER, spaceAfter=9*mm))
styles.add(ParagraphStyle(name='Subtitle', parent=styles['Normal'], fontSize=10, leading=15, textColor=colors.HexColor('#536575'), alignment=TA_CENTER, spaceAfter=7*mm))
styles.add(ParagraphStyle(name='H1x', parent=styles['Heading1'], fontName='Helvetica-Bold', fontSize=17, leading=21, textColor=navy, spaceBefore=6*mm, spaceAfter=3*mm, keepWithNext=True))
styles.add(ParagraphStyle(name='H2x', parent=styles['Heading2'], fontName='Helvetica-Bold', fontSize=12.5, leading=16, textColor=teal, spaceBefore=4*mm, spaceAfter=2*mm, keepWithNext=True))
styles.add(ParagraphStyle(name='Bodyx', parent=styles['BodyText'], fontName='Helvetica', fontSize=9.4, leading=13.4, textColor=colors.HexColor('#202B36'), spaceAfter=2.2*mm))
styles.add(ParagraphStyle(name='Bulletx', parent=styles['BodyText'], fontName='Helvetica', fontSize=9.2, leading=13, leftIndent=13, firstLineIndent=-8, bulletIndent=1, spaceAfter=1.1*mm))
styles.add(ParagraphStyle(name='Codex', parent=styles['Code'], fontName='Courier', fontSize=8, leading=11, leftIndent=5*mm, rightIndent=5*mm, backColor=colors.HexColor('#F1F5F8'), borderColor=colors.HexColor('#D6E0E8'), borderWidth=.5, borderPadding=6, spaceBefore=2*mm, spaceAfter=3*mm))

def inline(text):
    text = text.replace('→', '->').replace('↓', 'v').replace('—', '-').replace('–', '-')
    text = text.replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;')
    text = re.sub(r'`([^`]+)`', r'<font name="Courier" color="#9B3F2F">\1</font>', text)
    text = re.sub(r'\*\*(.+?)\*\*', r'<b>\1</b>', text)
    text = re.sub(r'(?<!\*)\*([^*]+)\*(?!\*)', r'<i>\1</i>', text)
    return text

lines = source.read_text(encoding='utf-8-sig').splitlines()
flow = []
paragraph = []
code_mode = False
code_lines = []
first_heading = True

def flush_para():
    if paragraph:
        text = ' '.join(s.strip() for s in paragraph)
        flow.append(Paragraph(inline(text), styles['Bodyx']))
        paragraph.clear()

for raw in lines:
    line = raw.rstrip()
    if line.startswith('```'):
        flush_para()
        if code_mode:
            code = '\n'.join(code_lines).replace('&', '&amp;').replace('<', '&lt;').replace('>', '&gt;')
            flow.append(Paragraph(code.replace('\n', '<br/>'), styles['Codex']))
            code_lines.clear()
            code_mode = False
        else:
            code_mode = True
        continue
    if code_mode:
        code_lines.append(line)
        continue
    if not line.strip():
        flush_para()
        continue
    if line.strip() == '---':
        flush_para()
        flow.append(HRFlowable(width='100%', thickness=.6, color=colors.HexColor('#D6E0E8'), spaceBefore=2*mm, spaceAfter=2*mm))
        continue
    if line.startswith('# '):
        flush_para()
        title = line[2:].strip()
        flow.append(Paragraph(inline(title), styles['DocTitle']))
        flow.append(Paragraph('Project-focused review notes for Spring, application architecture, and SOLID', styles['Subtitle']))
        first_heading = False
        continue
    if line.startswith('## '):
        flush_para()
        flow.append(Paragraph(inline(line[3:].strip()), styles['H1x']))
        continue
    if line.startswith('### '):
        flush_para()
        flow.append(Paragraph(inline(line[4:].strip()), styles['H2x']))
        continue
    if line.startswith('- '):
        flush_para()
        flow.append(Paragraph('- ' + inline(line[2:].strip()), styles['Bulletx']))
        continue
    m = re.match(r'^(\d+)\.\s+(.*)$', line)
    if m:
        flush_para()
        flow.append(Paragraph(f"{m.group(1)}. " + inline(m.group(2)), styles['Bulletx']))
        continue
    paragraph.append(line)
flush_para()
if code_mode and code_lines:
    flow.append(Paragraph('<br/>'.join(code_lines), styles['Codex']))

def page(canvas, doc):
    canvas.saveState()
    w, h = A4
    if doc.page > 1:
        canvas.setStrokeColor(colors.HexColor('#D6E0E8'))
        canvas.line(20*mm, h-14*mm, w-20*mm, h-14*mm)
        canvas.setFont('Helvetica', 8)
        canvas.setFillColor(colors.HexColor('#536575'))
        canvas.drawString(20*mm, h-11*mm, 'Systems Information and Architecture | Test Preparation')
    canvas.setStrokeColor(colors.HexColor('#D6E0E8'))
    canvas.line(20*mm, 14*mm, w-20*mm, 14*mm)
    canvas.setFont('Helvetica', 8)
    canvas.setFillColor(colors.HexColor('#536575'))
    canvas.drawString(20*mm, 9*mm, 'Project study guide')
    canvas.drawRightString(w-20*mm, 9*mm, f'Page {doc.page}')
    canvas.restoreState()

doc = SimpleDocTemplate(str(out), pagesize=A4, rightMargin=20*mm, leftMargin=20*mm, topMargin=21*mm, bottomMargin=20*mm, title='Systems Information and Architecture - Test Preparation', author='')
doc.build(flow, onFirstPage=page, onLaterPages=page)
print(out)
print(out.stat().st_size)


