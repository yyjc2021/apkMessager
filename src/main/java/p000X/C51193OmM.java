package p000X;

/* renamed from: X.OmM */
/* loaded from: classes10.dex */
public class C51193OmM extends PTO {
    public static final long serialVersionUID = 1;
    public final byte[] bytes;

    public C51193OmM(byte[] bytes) {
        if (bytes == null) {
            throw new NullPointerException();
        }
        this.bytes = bytes;
    }

    public int A06() {
        if (this instanceof PTN) {
            return ((PTN) this).bytesOffset;
        }
        return 0;
    }

    @Override // p000X.AbstractC51192OmL
    public final boolean equals(Object other) {
        int iA02;
        AbstractC51192OmL abstractC51192OmL;
        int iA022;
        if (other != this) {
            if ((other instanceof AbstractC51192OmL) && (iA02 = A02()) == (iA022 = (abstractC51192OmL = (AbstractC51192OmL) other).A02())) {
                if (iA02 != 0) {
                    if (!(other instanceof C51193OmM)) {
                        return other.equals(this);
                    }
                    int i = this.hash;
                    int i2 = abstractC51192OmL.hash;
                    if (i == 0 || i2 == 0 || i == i2) {
                        if (iA02 > iA022) {
                            throw AbstractC50865Og0.A0i(iA02);
                        }
                        if (!(abstractC51192OmL instanceof C51193OmM)) {
                            return abstractC51192OmL.A03(iA02).equals(A03(iA02));
                        }
                        C51193OmM c51193OmM = (C51193OmM) abstractC51192OmL;
                        byte[] bArr = this.bytes;
                        byte[] bArr2 = c51193OmM.bytes;
                        int iA06 = A06();
                        int i3 = iA02 + iA06;
                        int iA062 = c51193OmM.A06();
                        while (iA06 < i3) {
                            if (bArr[iA06] == bArr2[iA062]) {
                                iA06++;
                                iA062++;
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
