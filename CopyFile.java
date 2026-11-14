// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
import java.io.FileReader;
import java.io.FileWriter;

class CopyFile {
   CopyFile() {
   }

   public static void main(String[] var0) throws Exception {
      FileReader var1 = new FileReader("f1.txt");
      FileWriter var2 = new FileWriter("f2.txt");

      int var3;
      while((var3 = var1.read()) != -1) {
         var2.write(Character.toUpperCase((char)var3));
         var1.close();
         var2.close();
      }

   }
}
