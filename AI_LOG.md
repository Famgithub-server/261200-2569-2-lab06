# AI Usage and Prompt History Log

## 1. Model Information

* **Model:** Gemini 3 Flash (Web)
* **Tier / Mode:** Paid Tier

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
>    ○ preconditions
>    ○ postconditions
>    ○ side effects
>
> 2. review the code you implemented in the last lab
>    ○ a PDF report of what could be improved (and perhaps what you've already done well)
>
> เน้นอ่านง่ายลายละเอียดครบ วิเคราะห์อย่างละเอียด ไม่ต้องทำเป็นตาราง
> *(Attached files: `Lab05.java`, `Accessory.java`, `MurimCharacters.java`, `CharacterClasses.java`)*

* **Summary of AI Action:** Generated the initial HTML/PDF report (`lab05_review_and_specifications.html`) detailing method specifications (preconditions, postconditions, side effects) across the four Java source files and providing a structured code review covering strengths and areas for improvement.

### Prompt 2: Design by Contract (DbC) Corrections, Code Review Refinements, and Typo Fixes

> 1. จุดที่ต้องแก้ในส่วนที่ 1: ความถูกต้องตามหลัก Design by Contract (สำคัญมาก)
>    1.1 การระบุ Side Effects ผิดประเภท (นับการทำงานปกติเป็นผลข้างเคียง) ...
>    1.2 การเขียน Preconditions ขัดแย้งกับ Postconditions ...
>    1.3 การเขียน Preconditions เป็นการทวนพารามิเตอร์ ...
>    1.4 การเปิดเผยตัวแปรภายใน (private fields) ในสเปกของ Public Methods ...
>    1.5 ขาดสเปกของชั้น Interface และ Enum ...
>
> 2. จุดที่ต้องปรับในส่วนที่ 2: เนื้อหา Code Review Report
>    2.1 ข้อวิจารณ์เรื่อง void main() และ IO.println (ข้อ 5 ในรายงาน) ...
>    2.2 การปรับคำอธิบายข้อ 1 (SpiritSword Damage Bonus) ไม่ให้ขัดกับกติกาตัวเอง ...
>    2.3 ประเด็นสำคัญที่ควรเพิ่มใน Code Review เพื่อให้รายงานเฉียบคมขึ้น (Map<EquipSlot, Accessory>, defenseBuff, Assertions) ...
>
> 3. จุดผิดพลาดด้านการพิมพ์และสัญลักษณ์ในเอกสาร (Typos & Formatting) ...
>    วิเคราะห์แบบละเอียด

* **Summary of AI Action:** Updated the report with strict Design by Contract rules, interface/enum contracts, updated code review points (Java 25 compliance, API clarity, architectural scalability, shield mechanics, automated assertions), and formatting fixes.

### Prompt 3: Missing File Output Recovery

> ไหนไฟล์ pdf ไฟล์
> สร้างแล้ว
> คุณยังไม่ได้สร้างอะไรเลย

* **Summary of AI Action:** Regenerated the complete `lab05_review_and_specifications.html` document block properly so that it rendered visibly in the editor.

### Prompt 4: Source-to-Report Verification & Additional Edge Cases

> 1. จุดที่รายงานทำได้ตรงกับโค้ดและหลักวิชาแล้ว (จุดแข็งของรายงานฉบับนี้) ...
>
> 2. จุดคลาดเคลื่อนและส่วนที่ตกหล่นเมื่อเทียบกับโค้ดจริง (Code-to-Report Discrepancies):
>    * Constructors ของ 3 อาชีพ (CharacterClasses.java) ...
>    * Side Effects ของ SectAlchemist ...
>    * การอ้างอิงคำสะกดผิด (Accessory.java) ("Weigth: ") ...
>    * ผลลัพธ์เมื่อโจมตีเป้าหมายที่ตายแล้ว (target.getHP() > 0) ...
>    * ชื่อเมธอดใน Interface (getWeight) ...
>
> 3. ข้อผิดพลาดด้านสัญลักษณ์และตัวพิมพ์ในไฟล์ PDF (Rendering & Typos) ...
>
> 4. ประเด็นเพิ่มเติมจากโค้ดจริงที่ควรเสริมในส่วน Code Review (ส่วนที่ 2.2):
>    * บั๊กการรักษาเป้าหมายที่พ่ายแพ้แล้วใน SectAlchemist.brewElixir() ...
>    * ความครอบคลุมของการทดสอบใน Lab05.java (Test Coverage Gaps) ...
>    * การตั้งชื่อเมธอด cultivation() ใน MurimCharacter (เสริมในข้อ 8) ...
>      วิเคราะห์แบบละเอียด

* **Summary of AI Action:** Updated the document to include constructor specifications with base speeds (12, 10, 11), `cauldronShield` side effects, alive-target (`target.getHP() > 0`) postconditions, exact `"Weigth: "` typo reference, and the three additional code review findings (`brewElixir` dead-target bug, `cultivateQi`/`equipToHand` test coverage gaps, and `cultivation()` method naming).

### Prompt 5: Removing Duplicate Sections & Fixing Numbering Sequence

> 1. จุดวิกฤตที่ต้องแก้ด่วน: เนื้อหาซ้ำซ้อนและลำดับเลขข้อสลับ
>    * เนื้อหาซ้ำซ้อนในส่วนที่ 1.6 (หน้า 7 และ หน้า 8) ...
>    * ลำดับเลขข้อสลับและซ้ำซ้อนในส่วนที่ 2.2 (หน้า 10 และ หน้า 11) ...
>
> 2. สิ่งที่ปรับปรุงได้สมบูรณ์แล้วในฉบับนี้ ...
>
> 3. จุดบกพร่องจากการเรนเดอร์สัญลักษณ์และตัวพิมพ์ (Rendering & Typos) ...
>
> 4. เช็กลิสต์ตรวจสอบครั้งสุดท้ายก่อนส่งไฟล์ ...

* **Summary of AI Action:** Removed duplicated legacy blocks in Section 1.6 and Section 2.2, reordered Section 2.2 items sequentially from 1 to 8, and verified clean formatting and symbols across the report.

### Prompt 6: Initial AI Log Generation

> record model & prompt history in AI_LOG.md

* **Summary of AI Action:** Created `AI_LOG.md` containing the model details and the chronological record of all user prompts and corresponding actions up to Prompt 6.

### Prompt 7: Alignment with Lecture 06 (Declarative Specs, Code Review Rules & Formatting Fixes)

> ไฟล์ Lab06.pdf ยังคงเป็นฉบับร่างเดิมก่อนปรับตามสไลด์ Lecture 06: Designing Specifications และยังมีข้อผิดพลาดจากการเรนเดอร์สัญลักษณ์ทางคณิตศาสตร์หลงเหลืออยู่ครบทั้ง 9 หน้า การแก้ไขให้สมบูรณ์พร้อมส่งควรแบ่งออกเป็น 3 ส่วนหลัก ดังนี้ครับ
>
> 1. ปรับแก้เนื้อหาส่วนที่ 1 (Method Specifications) ให้ตรงตามหลัก Lecture 06
>    * เพิ่ม Precondition (name != null) ใน Constructors (อ้างอิง Slide 6 & 13–14)
>    * ตัดชื่อ private fields และซอร์สโค้ดออกจาก Public Specs (อ้างอิง Slide 11 — Dos and Don'ts)
>    * เปลี่ยนจาก Operational Spec เป็น Declarative Spec (อ้างอิง Slides 15–18)
>
> 2. อัปเกรดส่วนที่ 2 (Code Review) ให้ครอบคลุมกฎทั้ง 6 ข้อจากสไลด์
>    * เพิ่มข้อ 9: การใช้ตัวเลขค่าคงที่ลอยๆ (Rule #1: Avoid Magic Numbers)
>    * เสริมเรื่อง final Parameters ในข้อ 8 (Rule #5: One Purpose for Each Variable)
>    * จัดกลุ่มหัวข้อตามเป้าหมายหลัก 3 ด้านของสไลด์ (Slide 32: Safe from bugs, Easy to understand, Ready for change)
>
> 3. รายการแก้คำผิด สัญลักษณ์หาย และบรรทัดซ้อน (ครบทั้ง 9 หน้า)

* **Summary of AI Action:** Rewrote Section 1 into strict declarative specifications (`requires`, `returns`, `effects`) removing private field/implementation references and adding `name != null` preconditions to constructors. Upgraded Section 2 with Rule #1 (Magic Numbers), Rule #5 (`final` parameters), and Slide 32 quality goals, while wrapping all code and math expressions in `<code>` tags to prevent rendering/symbol corruption.

### Prompt 8: Update AI Log

> record model & prompt history in AI_LOG.md

* **Summary of AI Action:** Updated `AI_LOG.md` to include Prompts 7 and 8 along with their corresponding AI actions.

### Prompt 9: Embed Javadoc Specifications into `Accessory.java`

> *(Provided full `Accessory.java` source code)*
> 1. write a specification for each of the methods you implemented in the last lab
>   - preconditions
>   - postconditions
>   - side effects
> เขียนในโค้ดที่ส่งไปให้หน่อย .java

* **Summary of AI Action:** Generated `Accessory_2.java` with declarative Javadoc specifications (`Preconditions`, `Postconditions`, `Side Effects`) added above every interface method, constructor, and concrete/abstract class method while keeping the original logic intact.

### Prompt 10: Embed Javadoc Specifications into `CharacterClasses.java`

> *(Provided full `CharacterClasses.java` source code)*

* **Summary of AI Action:** Generated `CharacterClasses_2.java` with declarative Javadoc specifications (`Preconditions`, `Postconditions`, `Side Effects`) added above all constructors and methods in `SectSwordSaint`, `SectAlchemist`, and `SectStrategist`.

### Prompt 11: Lecture 06 Slide Review & Alignment Summary

> *(Attached `261200 2569-2 lec06_ Designing Specifications.pdf`)*

* **Summary of AI Action:** Reviewed the attached Lecture 06 slides and summarized the official course standards for specification writing (`requires`, `returns`, `effects`, mutating receiver objects as `effects`, Dos & Don'ts, Deterministic vs. Underdetermined, Declarative vs. Operational) and code review criteria (Rules #1–#6 and the 3 main goals).

### Prompt 12: Text-Based Specification Output for `Accessory_3.java`

> write a specification for each of the methods you implemented in the last lab
> - preconditions
>   - postconditions
>   - side effects
> *(Attached `Accessory_3.java`)*

* **Summary of AI Action:** Provided structured method specifications (`requires`, `returns`, `effects`) following the Lecture 06 conventions for `Accessory_3.java`.

### Prompt 13: Embed Lecture 06 Javadoc (`@param`, `requires`, `returns`, `effects`) Across All `.java` Files

> write a specification for each of the methods you implemented in the last lab
> - preconditions
>   - postconditions
>   - side effects
> เขียนใน code ให้หน่อยแบบใน java พวก requires return
> *(Attached `261200 2569-2 lec06_ Designing Specifications_2.pdf`, `Accessory_4.java`, `Lab05_2.java`, `MurimCharacters_2.java`, `CharacterClasses_3.java`)*

* **Summary of AI Action:** Generated all four Java files (`Accessory_5.java`, `MurimCharacters_3.java`, `CharacterClasses_4.java`, `Lab05_3.java`) with complete Javadoc comments following the exact Lecture 06 format (`@param`, `requires`, `returns`, `effects`) on every interface, enum, constructor, and method.

### Prompt 14: Final AI Log Update

> record model & prompt history in AI_LOG.md

* **Summary of AI Action:** Updated `AI_LOG.md` to record Prompts 9 through 14 and their corresponding outputs.
