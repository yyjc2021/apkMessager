package p000X;

/* loaded from: classes10.dex */
public class PPP extends PPQ {
    public static final long serialVersionUID = 1;
    public final byte[] bytes;

    public PPP(byte[] bytes) {
        if (bytes == null) {
            throw new NullPointerException();
        }
        this.bytes = bytes;
    }

    public int A05() {
        if (this instanceof PPO) {
            return ((PPO) this).bytesOffset;
        }
        return 0;
    }

    @Override // p000X.RKR
    public final boolean equals(Object other) {
        int iA02;
        RKR rkr;
        int iA022;
        if (other != this) {
            if ((other instanceof RKR) && (iA02 = A02()) == (iA022 = (rkr = (RKR) other).A02())) {
                if (iA02 != 0) {
                    if (!(other instanceof PPP)) {
                        return other.equals(this);
                    }
                    int i = this.hash;
                    int i2 = rkr.hash;
                    if (i == 0 || i2 == 0 || i == i2) {
                        if (iA02 > iA022) {
                            throw AbstractC50865Og0.A0i(iA02);
                        }
                        if (!(rkr instanceof PPP)) {
                            return rkr.A03(iA02).equals(A03(iA02));
                        }
                        PPP ppp = (PPP) rkr;
                        byte[] bArr = this.bytes;
                        byte[] bArr2 = ppp.bytes;
                        int iA05 = A05();
                        int i3 = iA02 + iA05;
                        int iA052 = ppp.A05();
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
