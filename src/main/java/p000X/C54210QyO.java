package p000X;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.QyO, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54210QyO implements InterfaceC164057lV {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public String A05;
    public String A06;
    public byte[] A07;

    public static C54210QyO A00(C6OJ c6oj) {
        int iA06 = c6oj.A06();
        String strA03 = AbstractC116985ea.A03(c6oj.A0Q(StandardCharsets.US_ASCII, c6oj.A06()));
        String strA0Q = c6oj.A0Q(StandardCharsets.UTF_8, c6oj.A06());
        int iA062 = c6oj.A06();
        int iA063 = c6oj.A06();
        int iA064 = c6oj.A06();
        int iA065 = c6oj.A06();
        byte[] bArrA1Z = AbstractC50866Og1.A1Z(c6oj, c6oj.A06());
        C54210QyO c54210QyO = new C54210QyO();
        c54210QyO.A03 = iA06;
        c54210QyO.A06 = strA03;
        c54210QyO.A05 = strA0Q;
        c54210QyO.A04 = iA062;
        c54210QyO.A02 = iA063;
        c54210QyO.A01 = iA064;
        c54210QyO.A00 = iA065;
        c54210QyO.A07 = bArrA1Z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54210QyO;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public void Chk(C132536Lg c132536Lg) {
        c132536Lg.A01(this.A07, this.A03);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54210QyO c54210QyO = (C54210QyO) obj;
                if (this.A03 != c54210QyO.A03 || !this.A06.equals(c54210QyO.A06) || !this.A05.equals(c54210QyO.A05) || this.A04 != c54210QyO.A04 || this.A02 != c54210QyO.A02 || this.A01 != c54210QyO.A01 || this.A00 != c54210QyO.A00 || !Arrays.equals(this.A07, c54210QyO.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC50865Og0.A0F(this.A07, (((((((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, (527 + this.A03) * 31)) + this.A04) * 31) + this.A02) * 31) + this.A01) * 31) + this.A00) * 31);
    }

    public String toString() {
        return AbstractC10760Rg.A0x("Picture: mimeType=", this.A06, ", description=", this.A05);
    }
}
