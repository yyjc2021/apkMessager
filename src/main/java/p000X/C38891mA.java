package p000X;

import java.io.IOException;

/* renamed from: X.1mA */
/* loaded from: classes2.dex */
public final class C38891mA extends C89314En {
    public static final C38891mA A00;
    public static final String A01;
    public static final long serialVersionUID = 1;
    public final int charsPerLevel;
    public final String eol;
    public final char[] indents;

    static {
        String property;
        try {
            property = System.getProperty("line.separator");
        } catch (Throwable unused) {
            property = "\n";
        }
        A01 = property;
        A00 = new C38891mA(property);
    }

    public C38891mA(String str) {
        int length = "  ".length();
        this.charsPerLevel = length;
        this.indents = new char[length * 16];
        int i = 0;
        int i2 = 0;
        do {
            "  ".getChars(0, length, this.indents, i2);
            i2 += length;
            i++;
        } while (i < 16);
        this.eol = str;
    }

    @Override // p000X.C89314En, p000X.InterfaceC76293eu
    public void DMO(C4MK c4mk, int i) throws IOException {
        c4mk.A18(this.eol);
        if (i <= 0) {
            return;
        }
        int length = i * this.charsPerLevel;
        while (true) {
            char[] cArr = this.indents;
            int length2 = cArr.length;
            if (length <= length2) {
                c4mk.A1E(cArr, length);
                return;
            } else {
                c4mk.A1E(cArr, length2);
                length -= this.indents.length;
            }
        }
    }

    @Override // p000X.C89314En, p000X.InterfaceC76293eu
    public boolean isInline() {
        return false;
    }

    public C38891mA() {
        this(A01);
    }
}
