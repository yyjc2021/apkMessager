package p000X;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NDZ {
    public C48325MzK A00;
    public OYE A01;
    public InterfaceC50485OUx A02;
    public C48148Muh A03;
    public List A04;

    public static File A00(NDZ ndz, File file, List list) throws IOException {
        File fileA0F = AnonymousClass001.A0F(file, "redblock_logs.txt");
        try {
            FileWriter fileWriter = new FileWriter(fileA0F);
            fileWriter.write("Bug Reporter logs\n\n");
            ndz.A00.A00(fileWriter);
            Iterator it = list.iterator();
            int i = 1;
            while (it.hasNext()) {
                MT2 mt2 = (MT2) it.next();
                fileWriter.write(AbstractC10760Rg.A0i("\nTask ", " logs\n\n", i));
                mt2.A00.A00(fileWriter);
                i++;
            }
            fileWriter.close();
            return fileA0F;
        } catch (IOException unused) {
            return null;
        }
    }

    public static void A01(NDZ ndz, String str) {
        C48325MzK c48325MzK = ndz.A00;
        C24750yX.A0G(str, 0);
        c48325MzK.A00.add(AbstractC10760Rg.A0Z("ERROR: ", str));
    }
}
