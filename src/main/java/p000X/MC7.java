package p000X;

/* loaded from: classes9.dex */
public final class MC7 extends MC8 {
    public final char[] A00;

    public MC7(NGY ngy) {
        super(ngy, null);
        char[] cArr = new char[512];
        this.A00 = cArr;
        char[] cArr2 = ngy.A07;
        int i = 0;
        if (cArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        do {
            cArr[i] = cArr2[i >>> 4];
            cArr[i | 256] = cArr2[i & 15];
            i++;
        } while (i < 256);
    }
}
