package p000X;

/* renamed from: X.PRm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public class C51997PRm extends AbstractC51998PRn {
    public static final long serialVersionUID = 1;
    public final byte[] bytes;

    public C51997PRm(byte[] bytes) {
        if (bytes == null) {
            throw new NullPointerException();
        }
        this.bytes = bytes;
    }

    public int A05() {
        if (this instanceof C51996PRl) {
            return ((C51996PRl) this).bytesOffset;
        }
        return 0;
    }

    @Override // p000X.RKS
    public final boolean equals(Object other) {
        int iA02;
        RKS rks;
        int iA022;
        if (other != this) {
            if ((other instanceof RKS) && (iA02 = A02()) == (iA022 = (rks = (RKS) other).A02())) {
                if (iA02 != 0) {
                    if (!(other instanceof C51997PRm)) {
                        return other.equals(this);
                    }
                    int i = this.hash;
                    int i2 = rks.hash;
                    if (i == 0 || i2 == 0 || i == i2) {
                        if (iA02 > iA022) {
                            throw AbstractC50865Og0.A0i(iA02);
                        }
                        if (!(rks instanceof C51997PRm)) {
                            return rks.A03(iA02).equals(A03(iA02));
                        }
                        C51997PRm c51997PRm = (C51997PRm) rks;
                        byte[] bArr = this.bytes;
                        byte[] bArr2 = c51997PRm.bytes;
                        int iA05 = A05();
                        int i3 = iA02 + iA05;
                        int iA052 = c51997PRm.A05();
                        while (iA05 < i3) {
                            if (bArr[iA05] == bArr2[iA052]) {
                                iA05++;
                                iA052++;
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
