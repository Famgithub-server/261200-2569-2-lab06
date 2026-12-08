# AI Usage and Prompt History Log

## 1. Model Information
* **Model:** Gemini 3 Flash (Web)
* **Tier / Mode:** Paid Tier

---

## 2. Prompt History

### Entry 1: Initial Draft Review (`Lab05.pdf`)
* **User Prompt:**
  > วิเคราะห์แบบละเอียดว่าควรแก้ที่จุดไหนบ้างอย่างละเอียด *(Attached: `Lab05.pdf`)*
* **Summary of AI Output:**
  * Reviewed the initial 8-page draft against Design by Contract (DbC) principles.
  * Identified key issues: misclassifying internal state changes (`levelUp`) and JVM heap allocations (`copy`, `main`) as Side Effects instead of Postconditions, listing redundant Preconditions for total methods, revealing private fields (`leftHand`, `rightHand`) in public specs, missing the Interface/Enum contract layer, and rendering typos (`\theta`, missing `*` and `-` operators).
  * Recommended expanding the Code Review to cover rigid hand slots, single-hit `defenseBuff` dissipation, and automated assertions.

---

### Entry 2: Detailed Alignment Check Against Updated Source Code (`Lab05 Method Specifications and Code Review Report_2.pdf`)
* **User Prompt:**
  > อันนี้โค้ดใหม่ จงวิเคราะห์รายงานตามโค้ดที่ให้ไปแบบละเอียดครบถ้วนสมบูณร์ *(Attached: `Lab05 Method Specifications and Code Review Report_2.pdf`, `Accessory.java`, `Lab05.java`, `MurimCharacters.java`, `CharacterClasses.java`)*
* **Summary of AI Output:**
  * Cross-referenced the 9-page updated report line-by-line against all four Java source files.
  * Noted missing constructor specifications and `baseSpeed` values (`12`, `10`, `11`) for `SectSwordSaint`, `SectAlchemist`, and `SectStrategist`, omitted `defenseBuff` side effect in `cauldronShield()`, and uncovered code-level defects to include in the review (e.g., `SectAlchemist.brewElixir()` consuming Qi on defeated targets, `Lab05.main()` lacking test coverage for `cultivateQi()` and failed `equipToHand()` cases, and noun-based method naming in `cultivation()`).

---

### Entry 3: Structural & Duplication Audit (`Lab05 Method Specifications and Code Review Report (1).pdf`)
* **User Prompt:**
  > วิเคราะห์แบบละเอียด *(Attached: `Lab05 Method Specifications and Code Review Report (1).pdf`)*
* **Summary of AI Output:**
  * Detected duplicated sections introduced during document revision: duplicate `SectAlchemist` and `SectStrategist` blocks on Page 8, and out-of-order/duplicated Code Review items (`4 -> 7 -> 8 -> 5 -> 6` on Page 10, followed by duplicate `7 -> 8` on Page 11).
  * Provided a complete checklist of rendering artifacts (`ทull`, `\theta`, missing `*`/`=`/`-` symbols) and formatting fixes.

---

### Entry 4: Final Verification Before Submission (`Lab05 Method Specifications and Code Review Report (2).pdf`)
* **User Prompt:**
  > วิเคราห์แบบละเอียด *(Attached: `Lab05 Method Specifications and Code Review Report (2).pdf`)*
* **Summary of AI Output:**
  * Confirmed that all duplicated blocks and numbering errors were successfully resolved, bringing the report to a clean 9-page structure aligned with DbC standards and the actual source code.
  * Highlighted remaining minor PDF symbol rendering issues (missing `*`, `-`, and `=` operators in formulas and `\theta`/`e` character substitutions) along with a note on `null` handling for `name` in `AbstractAccessory`.

---

### Prompt 1: Initial Request (Method Specifications & Code Review Report)
> 1. write a specification for each of the methods you implemented in the last lab
> ○ preconditions
> ○ postconditions
> ○ side effects
> 2. review the code you implemented in the last lab
> ○ a PDF report of what could be improved (and perhaps what you've already done well)
>
> เน้นอ่านง่ายลายละเอียดครบ วิเคราะห์อย่างละเอียด ไม่ต้องทำเป็นตาราง
> *(Attached files: `Lab05.java`, `Accessory.java`, `MurimCharacters.java`, `CharacterClasses.java`)*

* **Summary of AI Action:** Generated the initial HTML/PDF report (`lab05_review_and_specifications.html`) detailing method specifications (preconditions, postconditions, side effects) across the four Java source files and providing a structured code review covering strengths and areas for improvement.

---

### Prompt 2: Design by Contract (DbC) Corrections, Code Review Refinements, and Typo Fixes
> 1. จุดที่ต้องแก้ในส่วนที่ 1: ความถูกต้องตามหลัก Design by Contract (สำคัญมาก)
> 1.1 การระบุ Side Effects ผิดประเภท (นับการทำงานปกติเป็นผลข้างเคียง)
> - การจองหน่วยความจำ (Heap allocation) ใน copy() และ main(): ... (ควรแก้เป็น ไม่มี (None) สำหรับ copy() และเหลือเฉพาะการพิมพ์ Log ออกหน้าจอสำหรับ main())
> - การเปลี่ยนค่าฟิลด์ของตัวเองใน levelUp(): ... ส่วน Side Effects ของ levelUp() คือ ไม่มี (None)
> 1.2 การเขียน Preconditions ขัดแย้งกับ Postconditions
> - heal(double amount) และ addDefenseBuff(double amount): ... Preconditions ต้องแก้เป็น ไม่มี (None)
> - cultivateQi() และ consumeQi(double baseCost): ... กรณีทางเลือกใน Postconditions
> 1.3 การเขียน Preconditions เป็นการทวนพารามิเตอร์ ...
> 1.4 การเปิดเผยตัวแปรภายใน (private fields) ในสเปกของ Public Methods ...
> 1.5 ขาดสเปกของชั้น Interface และ Enum ...
> 2. จุดที่ต้องปรับในส่วนที่ 2: เนื้อหา Code Review Report
> 2.1 ข้อวิจารณ์เรื่อง void main() และ IO.println (ข้อ 5 ในรายงาน) ... ควรตัดประเด็นเรื่องเวอร์ชัน JDK ออก และคงไว้เฉพาะข้อวิจารณ์เรื่องการตั้งชื่อตัวแปรท้องถิ่นขึ้นต้นด้วยตัวพิมพ์ใหญ่ (Accessory Item) กับการใช้ Default Package แทนการแยก package
> 2.2 การปรับคำอธิบายข้อ 1 (SpiritSword Damage Bonus) ไม่ให้ขัดกับกติกาตัวเอง ... ปรับมุมมองการวิจารณ์เป็นเรื่อง ความชัดเจนในการออกแบบเมธอด (API Clarity) แทน
> 2.3 ประเด็นสำคัญที่ควรเพิ่มใน Code Review เพื่อให้รายงานเฉียบคมขึ้น:
> 1. การฮาร์ดโค้ดช่องสวมใส่เป็น leftHand และ rightHand ... Map<EquipSlot, Accessory>
> 2. กลไก defenseBuff หายทั้งหมดในการโจมตีครั้งเดียว ...
> 3. การทดสอบใน Lab05 ขาดการตรวจสอบอัตโนมัติ (Assertions) ...
> 3. จุดผิดพลาดด้านการพิมพ์และสัญลักษณ์ในเอกสาร (Typos & Formatting) ...
> วิเคราะห์แบบละเอียด

* **Summary of AI Action:** Attempted to update the report with strict Design by Contract rules, interface/enum contracts, updated code review points (Java 25 compliance, API clarity, architectural scalability, shield mechanics, automated assertions), and formatting fixes.

---

### Prompt 3: Missing File Output Recovery
> ไหนไฟล์ pdf ไฟล์
> สร้างแล้ว
> คุณยังไม่ได้สร้างอะไรเลย

* **Summary of AI Action:** Regenerated the complete `lab05_review_and_specifications.html` document block properly so that it rendered visibly in the editor.

---

### Prompt 4: Source-to-Report Verification & Additional Edge Cases
> 1. จุดที่รายงานทำได้ตรงกับโค้ดและหลักวิชาแล้ว (จุดแข็งของรายงานฉบับนี้) ...
> 2. จุดคลาดเคลื่อนและส่วนที่ตกหล่นเมื่อเทียบกับโค้ดจริง (Code-to-Report Discrepancies):
> - Constructors ของ 3 อาชีพ (CharacterClasses.java) ... เพิ่มสเปกของ Constructor ทั้ง 3 คลาสในส่วนที่ 1.6 พร้อมระบุค่า baseSpeed ตั้งต้น (12, 10, 11)
> - Side Effects ของ SectAlchemist ... เพิ่ม "หรือเพิ่มค่า defenseBuff ของตนเอง (ในกรณี cauldronShield)"
> - การอ้างอิงคำสะกดผิด (Accessory.java) ... แก้ข้อความอ้างอิงในรายงานให้ตรงกับโค้ดจริงเป็น "Weigth: "
> - ผลลัพธ์เมื่อโจมตีเป้าหมายที่ตายแล้ว ... ระบุเพิ่มใน Postconditions ว่า "หากเป้าหมายยังมีชีวิตอยู่ (target.getHP() > 0) จะสร้างความเสียหาย..."
> - ชื่อเมธอดใน Interface ... แก้ตัวสะกดเป็น getWeight
> 3. ข้อผิดพลาดด้านสัญลักษณ์และตัวพิมพ์ในไฟล์ PDF (Rendering & Typos) ...
> 4. ประเด็นเพิ่มเติมจากโค้ดจริงที่ควรเสริมในส่วน Code Review (ส่วนที่ 2.2):
> 1. บั๊กการรักษาเป้าหมายที่พ่ายแพ้แล้วใน SectAlchemist.brewElixir() ...
> 2. ความครอบคลุมของการทดสอบใน Lab05.java (Test Coverage Gaps) ...
> 3. การตั้งชื่อเมธอด cultivation() ใน MurimCharacter (เสริมในข้อ 8) ...
> วิเคราะห์แบบละเอียด

* **Summary of AI Action:** Updated the document to include constructor specifications with base speeds (12, 10, 11), `cauldronShield` side effects, alive-target (`target.getHP() > 0`) postconditions, exact `"Weigth: "` typo reference, and the three additional code review findings (`brewElixir` dead-target bug, `cultivateQi`/`equipToHand` test coverage gaps, and `cultivation()` method naming).

---

### Prompt 5: Removing Duplicate Sections & Fixing Numbering Sequence
> 1. จุดวิกฤตที่ต้องแก้ด่วน: เนื้อหาซ้ำซ้อนและลำดับเลขข้อสลับ
> - เนื้อหาซ้ำซ้อนในส่วนที่ 1.6 (หน้า 7 และ หน้า 8): ... ลบเนื้อหาของ SectAlchemist และ SectStrategist ชุดที่อยู่บน หน้า 8 ทิ้งทั้งหมด
> - ลำดับเลขข้อสลับและซ้ำซ้อนในส่วนที่ 2.2 (หน้า 10 และ หน้า 11): ... ลบข้อ 7 และข้อ 8 ฉบับเก่าบน หน้า 11 ทิ้ง แล้วสลับตำแหน่งให้ข้อ 5 และข้อ 6 บนหน้า 10 ขึ้นมาอยู่ต่อจากข้อ 4 เพื่อเรียงลำดับ 1 ถึง 8 ให้ต่อเนื่องกัน
> 2. สิ่งที่ปรับปรุงได้สมบูรณ์แล้วในฉบับนี้ ...
> 3. จุดบกพร่องจากการเรนเดอร์สัญลักษณ์และตัวพิมพ์ (Rendering & Typos) ...
> 4. เช็กลิสต์ตรวจสอบครั้งสุดท้ายก่อนส่งไฟล์ ...

* **Summary of AI Action:** Removed duplicated legacy blocks in Section 1.6 and Section 2.2, reordered Section 2.2 items sequentially from 1 to 8, and verified clean formatting and symbols across the final HTML/PDF report.

---

### Prompt 6: AI Log Generation
> record model & prompt history in AI_LOG.md

* **Summary of AI Action:** Created `AI_LOG.md` containing the model details and the chronological record of all user prompts and corresponding actions.
