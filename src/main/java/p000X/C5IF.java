package p000X;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5IF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5IF {
    public int A00;
    public int[] A01;
    public Object[] A02 = new Object[8];

    public C5IF() {
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.A01 = iArr;
        this.A00 = -1;
    }

    public final String A00() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("$");
        int i = this.A00 + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = this.A02[i2];
            String strAlO = "]";
            if (obj instanceof SerialDescriptor) {
                boolean zAreEqual = C24750yX.areEqual(((SerialDescriptor) obj).AvE(), C5IN.A00);
                int[] iArr = this.A01;
                int i3 = iArr[i2];
                if (zAreEqual) {
                    if (i3 != -1) {
                        sbA0k.append("[");
                        sbA0k.append(iArr[i2]);
                        sbA0k.append(strAlO);
                    }
                } else if (i3 >= 0) {
                    sbA0k.append(".");
                    strAlO = ((SerialDescriptor) obj).AlO(i3);
                    sbA0k.append(strAlO);
                }
            } else if (obj != C7B5.A00) {
                sbA0k.append("[");
                sbA0k.append("'");
                sbA0k.append(obj);
                sbA0k.append("'");
                sbA0k.append(strAlO);
            }
        }
        return C24750yX.A03(sbA0k);
    }

    public String toString() {
        return A00();
    }
}
