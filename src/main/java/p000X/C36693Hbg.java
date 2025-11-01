package p000X;

import java.util.Arrays;

/* renamed from: X.Hbg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36693Hbg {
    public final int A00;
    public final int A01;
    public final String A02;

    public C36693Hbg(int i, int i2, String str) {
        this.A00 = i;
        this.A01 = i2;
        this.A02 = str;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.areEqual(getClass(), obj.getClass())) {
                C36693Hbg c36693Hbg = (C36693Hbg) obj;
                if (this.A00 == c36693Hbg.A00 && this.A01 == c36693Hbg.A01) {
                    String str = this.A02;
                    if (str.length() == 0) {
                        if (c36693Hbg.A02.length() == 0) {
                        }
                    } else if (str.equals(c36693Hbg.A02)) {
                        return true;
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A02});
    }
}
