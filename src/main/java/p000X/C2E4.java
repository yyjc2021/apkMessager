package p000X;

import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.2E4, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2E4 {
    public static final C2E5 A03 = new C2E5();
    public static final C0K4 A04 = AnonymousClass016.A00(C0RG.A00, C2E6.A00);
    public List A00;
    public int A01;
    public final C2E7 A02 = new C2E7();

    public C2E4() {
        A00(this);
    }

    public static final void A00(C2E4 c2e4) {
        c2e4.A01 = c2e4.A02.A00;
        List list = c2e4.A00;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                c2e4.A01 = Math.max(c2e4.A01, ((C4B3) it.next()).ArJ());
            }
        }
    }

    public final C2Da A01(InputStream inputStream) {
        int i;
        int i2 = this.A01;
        byte[] bArr = new byte[i2];
        if (i2 < i2) {
            throw C18N.A0k();
        }
        if (inputStream.markSupported()) {
            try {
                inputStream.mark(i2);
                if (i2 < 0) {
                    throw new IndexOutOfBoundsException("len is negative");
                }
                i = 0;
                while (i < i2) {
                    int i3 = inputStream.read(bArr, i, i2 - i);
                    if (i3 == -1) {
                        break;
                    }
                    i += i3;
                }
            } finally {
                inputStream.reset();
            }
        } else {
            if (i2 < 0) {
                throw new IndexOutOfBoundsException("len is negative");
            }
            i = 0;
            while (i < i2) {
                int i4 = inputStream.read(bArr, i, i2 - i);
                if (i4 == -1) {
                    break;
                }
                i += i4;
            }
        }
        C2Da c2DaAOA = this.A02.AOA(bArr, i);
        if (C24750yX.areEqual(c2DaAOA, C2E0.A01)) {
            c2DaAOA = C2Da.A02;
        }
        C2Da c2Da = C2Da.A02;
        if (c2DaAOA == c2Da) {
            List list = this.A00;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    c2DaAOA = ((C4B3) it.next()).AOA(bArr, i);
                    if (c2DaAOA != c2Da) {
                    }
                }
            }
            return c2Da;
        }
        return c2DaAOA;
    }
}
