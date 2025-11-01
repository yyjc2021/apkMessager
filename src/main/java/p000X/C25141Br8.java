package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;
import java.util.List;

/* renamed from: X.Br8 */
/* loaded from: classes6.dex */
public final class C25141Br8 extends C1H4 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final C1GB A03;
    public final C89744Gn A04;
    public final C89744Gn A05;
    public final C89744Gn A06;
    public final C89744Gn A07;
    public final C4If A08;
    public final InterfaceC118555i8 A09;
    public final InterfaceC30112E8y A0A;
    public final Object A0B;
    public final String A0C;
    public final String A0D;
    public final List A0E;
    public final boolean A0F;
    public final boolean A0G;

    public C25141Br8(C1GB c1gb, C89744Gn c89744Gn, C89744Gn c89744Gn2, C89744Gn c89744Gn3, C89744Gn c89744Gn4, C4If c4If, InterfaceC118555i8 interfaceC118555i8, InterfaceC30112E8y interfaceC30112E8y, Object obj, String str, String str2, List list, int i, int i2, boolean z, boolean z2) {
        C24750yX.A0G(interfaceC30112E8y, 1);
        this.A0A = interfaceC30112E8y;
        this.A0B = obj;
        this.A01 = 2132020796;
        this.A0C = str;
        this.A0D = str2;
        this.A00 = i;
        this.A06 = c89744Gn;
        this.A05 = c89744Gn2;
        this.A04 = c89744Gn3;
        this.A07 = c89744Gn4;
        this.A09 = interfaceC118555i8;
        this.A0F = z;
        this.A03 = c1gb;
        this.A0G = z2;
        this.A0E = list;
        this.A08 = c4If;
        this.A02 = i2;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        BZ0 bz0A05 = C25485BxN.A05(c2h4A0V.A00);
        C25485BxN c25485BxN = bz0A05.A01;
        c25485BxN.A05 = fbUserSessionA0G;
        BitSet bitSet = bz0A05.A02;
        bitSet.set(1);
        c25485BxN.A0H = this.A0A;
        bitSet.set(0);
        bz0A05.A29(this.A0C);
        C25485BxN c25485BxN2 = bz0A05.A01;
        c25485BxN2.A03 = null;
        c25485BxN2.A00 = this.A01;
        c25485BxN2.A0I = this.A0B;
        BitSet bitSet2 = bz0A05.A02;
        bitSet2.set(2);
        c25485BxN2.A0J = this.A0D;
        bitSet2.set(3);
        c25485BxN2.A08 = AbstractC165627oS.A0U(this.A03);
        bz0A05.A2O(this.A02);
        int i = this.A00;
        C25485BxN c25485BxN3 = bz0A05.A01;
        c25485BxN3.A01 = i;
        c25485BxN3.A0A = this.A05;
        c25485BxN3.A09 = this.A04;
        c25485BxN3.A0C = null;
        c25485BxN3.A0B = this.A06;
        c25485BxN3.A0D = this.A07;
        BitSet bitSet3 = bz0A05.A02;
        bitSet3.set(5);
        c25485BxN3.A0G = this.A09;
        c25485BxN3.A0N = this.A0F;
        c25485BxN3.A0O = this.A0G;
        c25485BxN3.A0K = this.A0E;
        c25485BxN3.A0E = this.A08;
        AbstractC165617oR.A1K(bz0A05, bitSet3, bz0A05.A03);
        return AbstractC165617oR.A0H(bz0A05.A01, c41681s6, c2h4A0V);
    }
}
