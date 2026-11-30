design and implement a class for an RPG character
1.how and where to store data
Where : แยกเก็บตามความเป็นเจ้าของเป็น 3 คลาส
RPGCharacter: เก็บข้อมูลพื้นฐานของตัวละคร (level, currentHP, currentMana, baseRunSpeed, equippedSword, equippedShield)
Sword: เก็บเฉพาะข้อมูลของดาบ (baseDamage, level)
Shield: เก็บเฉพาะข้อมูลของโล่ (baseDefense, level)
How : ประกาศตัวแปรทุกตัวเป็น private 

2.what operations are needed
การอัพเลเวล : levelUp() ในทั้ง 3 คลาส เพื่อเพิ่มเลเวลทีละ 1
การใส่/ถอดอุปกรณ์ : equipSword(), unequipSword(), equipShield(), unequipShield() ใน RPGCharacter เพื่อให้ใส่หรือถอดอุปกรณ์ได้อิสระ
การต่อสู้ : attack(RPGCharacter target) ใน RPGCharacter เพื่อส่งค่าดาเมจจากดาบไปหักลบกับพลังป้องกันของโล่เป้าหมาย
การดึงค่าสถานะ : printStatus() สำหรับอ่านค่าต่างๆ 

3.how and where to compute information
Where : คำคิดในคลาสของสิ่งที่เก็บ
Sword คิด getDamage() และ getRunSpeedDecrease() ของดาบ
Shield คิด getDefense() และ getRunSpeedDecrease() ของโล่
RPGCharacter คิด getMaxHP(), getMaxMana(), getMaxRunSpeed() และดึงค่าจากดาบ/โล่ที่สวมใส่อยู่มาคิด getCurrentRunSpeed() กับ takeDamage()
How : คิดใหม่ทุกครั้งที่มีการเรียกใช้ เพราะค่าเปลี่ยนตาม level ตลอดเวลา 
