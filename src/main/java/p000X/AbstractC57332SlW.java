package p000X;

/* renamed from: X.SlW */
/* loaded from: classes11.dex */
public abstract class AbstractC57332SlW {
    public int A00;
    public int[] A01;

    public final int A01(int i) {
        if (i >= 0 && i < this.A00) {
            return this.A01[i];
        }
        THX.A01("Index must be between 0 and size");
        throw C0RU.createAndThrow();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AbstractC57332SlW)) {
            return false;
        }
        AbstractC57332SlW abstractC57332SlW = (AbstractC57332SlW) obj;
        int i = abstractC57332SlW.A00;
        int i2 = this.A00;
        if (i != i2) {
            return false;
        }
        int[] iArr = this.A01;
        int[] iArr2 = abstractC57332SlW.A01;
        C066307b c066307bA09 = AbstractC066207a.A09(0, i2);
        int i3 = c066307bA09.A00;
        int i4 = c066307bA09.A01;
        if (i3 <= i4) {
            while (iArr[i3] == iArr2[i3]) {
                if (i3 != i4) {
                    i3++;
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int[] iArr = this.A01;
        int i = this.A00;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3] * 31;
        }
        return i2;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append((CharSequence) "[");
        int[] iArr = this.A01;
        int i = this.A00;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                sbA0k.append((CharSequence) "]");
                break;
            }
            int i3 = iArr[i2];
            if (i2 == -1) {
                sbA0k.append((CharSequence) "...");
                break;
            }
            if (i2 != 0) {
                sbA0k.append((CharSequence) ", ");
            }
            sbA0k.append(i3);
            i2++;
        }
        return C24750yX.A03(sbA0k);
    }
}
