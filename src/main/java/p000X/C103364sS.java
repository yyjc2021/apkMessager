package p000X;

import java.io.File;
import java.io.IOException;

/* renamed from: X.4sS */
/* loaded from: classes4.dex */
public final class C103364sS {
    public final File A00;

    public C103364sS(File file) {
        this.A00 = file;
    }

    public final String A00(File file) throws IOException {
        String strA00 = C1SX.A00(this.A00);
        String strA002 = C1SX.A00(file);
        if (C24750yX.areEqual(strA00, strA002)) {
            return "";
        }
        String strA0Z = AbstractC10760Rg.A0Z(strA00, File.separator);
        if (AbstractC18140lj.A0d(strA002, strA0Z, false)) {
            return AbstractC93734aB.A18(strA002, strA0Z.length());
        }
        return null;
    }
}
