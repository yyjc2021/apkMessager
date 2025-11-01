package p000X;

import java.util.HashMap;

/* renamed from: X.3z6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C85793z6 {
    public static final int A00(C85813z8 c85813z8) {
        byte bA00 = c85813z8.A00();
        byte bA002 = c85813z8.A00();
        return (c85813z8.A00() << 24) + ((c85813z8.A00() & 255) << 16) + ((bA002 & 255) << 8) + (bA00 & 255);
    }

    public static final long A01(C85813z8 c85813z8) {
        long jA00 = c85813z8.A00();
        long jA002 = c85813z8.A00();
        long jA003 = c85813z8.A00();
        long jA004 = c85813z8.A00();
        long jA005 = c85813z8.A00();
        return (c85813z8.A00() << 56) + ((c85813z8.A00() & 255) << 48) + ((c85813z8.A00() & 255) << 40) + ((jA005 & 255) << 32) + ((jA004 & 255) << 24) + ((jA003 & 255) << 16) + ((jA002 & 255) << 8) + (jA00 & 255);
    }

    public static final boolean A02(C85813z8 c85813z8) {
        return c85813z8.A00() != 0;
    }

    public final String A03(C85813z8 c85813z8) {
        int iA00 = A00(c85813z8);
        String str = new String(c85813z8.A02, c85813z8.A00, iA00, AbstractC90914Me.A01);
        int i = c85813z8.A00 + iA00;
        if (i > c85813z8.A01) {
            throw C18N.A0k();
        }
        c85813z8.A00 = i;
        return str;
    }

    public final HashMap A04(C85813z8 c85813z8) {
        int iA00 = A00(c85813z8);
        HashMap map = new HashMap(iA00);
        for (int i = 0; i < iA00; i++) {
            map.put(A03(c85813z8), A03(c85813z8));
        }
        return map;
    }
}
