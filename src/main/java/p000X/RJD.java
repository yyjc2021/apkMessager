package p000X;

import androidx.media3.common.util.CodecSpecificDataUtil;
import com.google.common.base.Preconditions;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJD implements InterfaceC55947Rt1 {
    public long A00;
    public C6OJ A01;
    public InterfaceC56102Rvs A02;
    public C53601QQz A03;
    public C53601QQz A04;
    public C53601QQz A05;
    public C53601QQz A06;
    public C53601QQz A07;
    public C52775PtB A08;
    public String A09;
    public boolean[] A0A;
    public long A0B;
    public C53512QKx A0C;
    public String A0D;
    public boolean A0E;

    private void A00(long j, int i, int i2, long j2) {
        C53512QKx c53512QKx = this.A0C;
        boolean z = this.A0E;
        if (c53512QKx.A0A && c53512QKx.A07) {
            c53512QKx.A0C = c53512QKx.A09;
            c53512QKx.A0A = false;
        } else if (c53512QKx.A06 || c53512QKx.A07) {
            if (z && c53512QKx.A0B) {
                C53512QKx.A00(c53512QKx, i + ((int) (j - c53512QKx.A01)));
            }
            c53512QKx.A03 = c53512QKx.A01;
            c53512QKx.A04 = c53512QKx.A02;
            c53512QKx.A0C = c53512QKx.A09;
            c53512QKx.A0B = true;
        }
        if (!this.A0E) {
            C53601QQz c53601QQz = this.A07;
            c53601QQz.A02(i2);
            C53601QQz c53601QQz2 = this.A05;
            c53601QQz2.A02(i2);
            C53601QQz c53601QQz3 = this.A03;
            c53601QQz3.A02(i2);
            if (c53601QQz.A01 && c53601QQz2.A01 && c53601QQz3.A01) {
                String str = this.A0D;
                String str2 = this.A09;
                int i3 = c53601QQz.A00;
                byte[] bArr = new byte[i3 + c53601QQz2.A00 + c53601QQz3.A00];
                System.arraycopy(c53601QQz.A03, 0, bArr, 0, i3);
                System.arraycopy(c53601QQz2.A03, 0, bArr, c53601QQz.A00, c53601QQz2.A00);
                System.arraycopy(c53601QQz3.A03, 0, bArr, c53601QQz.A00 + c53601QQz2.A00, c53601QQz3.A00);
                String strA02 = null;
                C52727PsL c52727PsLA05 = AbstractC54069Qnd.A05(null, c53601QQz2.A03, 3, c53601QQz2.A00);
                C52672PrQ c52672PrQ = c52727PsLA05.A0E;
                if (c52672PrQ != null) {
                    int i4 = c52672PrQ.A03;
                    boolean z2 = c52672PrQ.A04;
                    strA02 = CodecSpecificDataUtil.A02(c52672PrQ.A05, i4, c52672PrQ.A02, c52672PrQ.A01, c52672PrQ.A00, z2);
                }
                C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                c133136NoA0M.A0W = str;
                c133136NoA0M.A01(str2);
                c133136NoA0M.A02("video/hevc");
                c133136NoA0M.A0U = strA02;
                c133136NoA0M.A0O = c52727PsLA05.A0C;
                c133136NoA0M.A0B = c52727PsLA05.A09;
                c133136NoA0M.A08 = c52727PsLA05.A08;
                c133136NoA0M.A07 = c52727PsLA05.A07;
                C51123OkT c51123OkT = new C51123OkT();
                c51123OkT.A02 = c52727PsLA05.A05;
                c51123OkT.A01 = c52727PsLA05.A04;
                c51123OkT.A03 = c52727PsLA05.A06;
                c51123OkT.A04 = c52727PsLA05.A02 + 8;
                c51123OkT.A00 = c52727PsLA05.A01 + 8;
                c133136NoA0M.A0Q = c51123OkT.A00();
                c133136NoA0M.A01 = c52727PsLA05.A00;
                c133136NoA0M.A0D = c52727PsLA05.A0A;
                c133136NoA0M.A0E = c52727PsLA05.A0B + 1;
                c133136NoA0M.A0a = Collections.singletonList(bArr);
                C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                this.A02.AVT(c132756McA0O);
                int i5 = c132756McA0O.A0F;
                Preconditions.checkState(AbstractC93754aD.A1U(i5, -1));
                this.A08.A00.A01(i5);
                this.A0E = true;
            }
        }
        C53601QQz c53601QQz4 = this.A04;
        if (c53601QQz4.A02(i2)) {
            int iA01 = AbstractC54069Qnd.A01(c53601QQz4.A03, c53601QQz4.A00);
            C6OJ c6oj = this.A01;
            c6oj.A0Z(c53601QQz4.A03, iA01);
            c6oj.A0Y(5);
            this.A08.A00.A02(c6oj, j2);
        }
        C53601QQz c53601QQz5 = this.A06;
        if (c53601QQz5.A02(i2)) {
            int iA012 = AbstractC54069Qnd.A01(c53601QQz5.A03, c53601QQz5.A00);
            C6OJ c6oj2 = this.A01;
            c6oj2.A0Z(c53601QQz5.A03, iA012);
            c6oj2.A0Y(5);
            this.A08.A00.A02(c6oj2, j2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01(long j, int i, int i2, long j2) {
        boolean z;
        C53512QKx c53512QKx = this.A0C;
        boolean z2 = this.A0E;
        c53512QKx.A07 = false;
        c53512QKx.A06 = false;
        c53512QKx.A02 = j2;
        c53512QKx.A00 = 0;
        c53512QKx.A01 = j;
        if (i2 < 32) {
            if (i2 >= 16) {
                z = true;
                if (i2 > 21) {
                }
            }
            c53512QKx.A09 = z;
            c53512QKx.A08 = !z || i2 <= 9;
            if (!this.A0E) {
                this.A07.A00(i2);
                this.A05.A00(i2);
                this.A03.A00(i2);
            }
            this.A04.A00(i2);
            this.A06.A00(i2);
        }
        if (i2 != 40) {
            if (c53512QKx.A0B && !c53512QKx.A0A) {
                if (z2) {
                    C53512QKx.A00(c53512QKx, i);
                }
                c53512QKx.A0B = false;
            }
            if (i2 <= 35 || i2 == 39) {
                c53512QKx.A06 = !c53512QKx.A0A;
                c53512QKx.A0A = true;
            }
        }
        z = false;
        c53512QKx.A09 = z;
        c53512QKx.A08 = !z || i2 <= 9;
        if (!this.A0E) {
        }
        this.A04.A00(i2);
        this.A06.A00(i2);
    }

    private void A02(byte[] bArr, int i, int i2) {
        C53512QKx c53512QKx = this.A0C;
        if (c53512QKx.A08) {
            int i3 = c53512QKx.A00;
            int i4 = (i + 2) - i3;
            if (i4 < i2) {
                c53512QKx.A07 = AnonymousClass001.A1N(bArr[i4] & 128);
                c53512QKx.A08 = false;
            } else {
                c53512QKx.A00 = i3 + (i2 - i);
            }
        }
        if (!this.A0E) {
            this.A07.A01(bArr, i, i2);
            this.A05.A01(bArr, i, i2);
            this.A03.A01(bArr, i, i2);
        }
        this.A04.A01(bArr, i, i2);
        this.A06.A01(bArr, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0064  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        int i;
        AbstractC116205dI.A02(this.A02);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i2 = c6oj.A01;
            int i3 = c6oj.A00;
            byte[] bArr = c6oj.A02;
            this.A0B += iA05;
            this.A02.CtJ(c6oj, iA05);
            while (i2 < i3) {
                int iA02 = AbstractC54069Qnd.A02(bArr, this.A0A, i2, i3);
                if (iA02 == i3) {
                    A02(bArr, i2, i3);
                    return;
                }
                int i4 = (bArr[iA02 + 3] & 126) >> 1;
                if (iA02 > 0) {
                    int i5 = iA02 - 1;
                    if (bArr[i5] == 0) {
                        iA02 = i5;
                        i = 4;
                    } else {
                        i = 3;
                    }
                }
                int i6 = iA02 - i2;
                if (i6 > 0) {
                    A02(bArr, i2, iA02);
                }
                int i7 = i3 - iA02;
                long j = this.A0B - i7;
                A00(j, i7, i6 < 0 ? -i6 : 0, this.A00);
                A01(j, i7, i4, this.A00);
                i2 = iA02 + i;
            }
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0D = C53979QkH.A01(c53979QkH);
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 2);
        this.A02 = interfaceC56102RvsDFQ;
        C53512QKx c53512QKx = new C53512QKx();
        c53512QKx.A05 = interfaceC56102RvsDFQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c53512QKx;
        this.A08.A00(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        AbstractC116205dI.A02(this.A02);
        if (z) {
            QZi.A00(this.A08.A00, 0);
            A00(this.A0B, 0, 0, this.A00);
            A01(this.A0B, 0, 48, this.A00);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A00 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A0B = 0L;
        this.A00 = -9223372036854775807L;
        boolean[] zArr = this.A0A;
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        C53601QQz c53601QQz = this.A07;
        c53601QQz.A02 = false;
        c53601QQz.A01 = false;
        C53601QQz c53601QQz2 = this.A05;
        c53601QQz2.A02 = false;
        c53601QQz2.A01 = false;
        C53601QQz c53601QQz3 = this.A03;
        c53601QQz3.A02 = false;
        c53601QQz3.A01 = false;
        C53601QQz c53601QQz4 = this.A04;
        c53601QQz4.A02 = false;
        c53601QQz4.A01 = false;
        C53601QQz c53601QQz5 = this.A06;
        c53601QQz5.A02 = false;
        c53601QQz5.A01 = false;
        QZi.A00(this.A08.A00, 0);
        C53512QKx c53512QKx = this.A0C;
        if (c53512QKx != null) {
            c53512QKx.A08 = false;
            c53512QKx.A07 = false;
            c53512QKx.A06 = false;
            c53512QKx.A0B = false;
            c53512QKx.A0A = false;
        }
    }
}
