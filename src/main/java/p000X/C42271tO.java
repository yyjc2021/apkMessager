package p000X;

import java.util.Arrays;

/* renamed from: X.1tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C42271tO {
    public static final C42271tO A02 = new C42271tO(0, "RED_WITH_TEXT");
    public final int A00;
    public final String A01;

    public C42271tO(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C42271tO c42271tO = (C42271tO) obj;
        return this.A00 == c42271tO.A00 && this.A01.equals(c42271tO.A01);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A00), this.A01});
    }
}
