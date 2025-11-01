package p000X;

/* renamed from: X.2lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C59122lj {
    public int A00;
    public short[] A01;

    public void A00(short s) {
        short[] sArr = this.A01;
        int length = sArr.length;
        if (length == this.A00 + 1) {
            short[] sArr2 = new short[length * 2];
            System.arraycopy(sArr, 0, sArr2, 0, length);
            this.A01 = sArr2;
            sArr = sArr2;
        }
        int i = this.A00 + 1;
        this.A00 = i;
        sArr[i] = s;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("<ShortStack vector:[");
        int i = 0;
        while (true) {
            short[] sArr = this.A01;
            if (i >= sArr.length) {
                return AnonymousClass001.A0e("]>", sbA0k);
            }
            if (i != 0) {
                sbA0k.append(" ");
            }
            int i2 = this.A00;
            if (i == i2) {
                sbA0k.append(">>");
            }
            sbA0k.append((int) sArr[i]);
            if (i == i2) {
                sbA0k.append("<<");
            }
            i++;
        }
    }
}
