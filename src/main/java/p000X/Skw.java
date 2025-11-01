package p000X;

/* loaded from: classes11.dex */
public abstract class Skw {
    public int A00;
    public long[] A01;

    public boolean equals(Object obj) {
        if (!(obj instanceof Skw)) {
            return false;
        }
        Skw skw = (Skw) obj;
        int i = skw.A00;
        int i2 = this.A00;
        if (i != i2) {
            return false;
        }
        long[] jArr = this.A01;
        long[] jArr2 = skw.A01;
        C066307b c066307bA09 = AbstractC066207a.A09(0, i2);
        int i3 = c066307bA09.A00;
        int i4 = c066307bA09.A01;
        if (i3 <= i4) {
            while (jArr[i3] == jArr2[i3]) {
                if (i3 != i4) {
                    i3++;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long[] jArr = this.A01;
        int i = this.A00;
        int iA03 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iA03 += AbstractC22358AkJ.A03(jArr[i2]);
        }
        return iA03;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        long[] jArr = this.A01;
        int i = this.A00;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sbA0k.append((CharSequence) "]");
                break;
            }
            long j = jArr[i2];
            if (i2 == -1) {
                sbA0k.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sbA0k.append((CharSequence) ", ");
            }
            sbA0k.append(j);
            i2++;
        }
        return C24750yX.A03(sbA0k);
    }
}
