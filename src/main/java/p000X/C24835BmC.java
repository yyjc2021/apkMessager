package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;

/* renamed from: X.BmC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24835BmC extends C1H4 {
    public int A00;
    public int A01;
    public C0X0 A02;
    public FbUserSession A03;
    public C57162hE A04;
    public C137236bs A05;
    public InterfaceC30156EAq A06;
    public InterfaceC30106E8s A07;
    public C142446lT A08;
    public C142486lX A09;
    public C142456lU A0A;
    public C142476lW A0B;
    public boolean A0C;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        FbUserSession fbUserSession = this.A03;
        C89744Gn c89744Gn = (C89744Gn) C2J4.A00(c479229a, new C21742AZd(this, 43), new Object[]{fbUserSession, this.A05});
        MigColorScheme migColorScheme = (MigColorScheme) C2J4.A00(c479229a, new C21742AZd(c479229a, 45), new Object[0]);
        C71K c71k = (C71K) C2J4.A00(c479229a, new C21742AZd(c479229a, 44), new Object[0]);
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        c33291beA0Z.A01 = false;
        boolean zA1Z = AbstractC22362AkN.A1Z(c33291beA0Z, migColorScheme);
        int i = C01872._name_removed__res_0x7f180070;
        if (zA1Z) {
            i = C01872._name_removed__res_0x7f180261;
        }
        int iA03 = c479229a.BAl().A03(i);
        BZH bzhA05 = C22506Amk.A05(c479229a.A06);
        bzhA05.A1m(this.A04);
        DZR dzr = DZR.A00;
        C22506Amk c22506Amk = bzhA05.A01;
        c22506Amk.A0G = dzr;
        BitSet bitSet = bzhA05.A02;
        bitSet.set(0);
        c22506Amk.A04 = fbUserSession;
        bitSet.set(2);
        bzhA05.A15(iA03);
        C22506Amk c22506Amk2 = bzhA05.A01;
        c22506Amk2.A05 = c89744Gn;
        c22506Amk2.A0C = this.A07;
        bzhA05.A02.set(1);
        boolean zA01 = AbstractC131636Hp.A01();
        C22506Amk c22506Amk3 = bzhA05.A01;
        c22506Amk3.A0N = zA01;
        BitSet bitSet2 = bzhA05.A02;
        bitSet2.set(3);
        c22506Amk3.A0F = this.A0B;
        bitSet2.set(4);
        bzhA05.A1A(C01882._name_removed__res_0x7f190039);
        C142456lU c142456lU = this.A0A;
        C22506Amk c22506Amk4 = bzhA05.A01;
        c22506Amk4.A0D = c142456lU;
        BitSet bitSet3 = bzhA05.A02;
        bitSet3.set(5);
        c22506Amk4.A0B = migColorScheme;
        bitSet3.set(6);
        c22506Amk4.A06 = this.A08.A00;
        c22506Amk4.A09 = this.A09.A00;
        c22506Amk4.A07 = c71k.A00;
        c22506Amk4.A0I = new C22554AnZ(this, 22);
        bitSet3.set(7);
        c22506Amk4.A0J = new C29996E4l(this, 24);
        bitSet3.set(8);
        c22506Amk4.A0E = c142456lU;
        bitSet3.set(9);
        bzhA05.A2P(this.A01);
        c22506Amk4.A00 = this.A00;
        boolean z = this.A0C;
        c22506Amk4.A0O = z;
        bitSet3.set(10);
        InterfaceC30156EAq interfaceC30156EAq = this.A06;
        int iBCT = interfaceC30156EAq.BCT();
        C22506Amk c22506Amk5 = bzhA05.A01;
        c22506Amk5.A01 = iBCT;
        c22506Amk5.A0P = z;
        bzhA05.A02.set(11);
        bzhA05.A2Q(true);
        bzhA05.A2P(interfaceC30156EAq.BJu());
        int iB7S = interfaceC30156EAq.B7S();
        C22506Amk c22506Amk6 = bzhA05.A01;
        c22506Amk6.A03 = iB7S;
        bzhA05.A2Q(z);
        c22506Amk6.A0M = true;
        bzhA05.A0T();
        bzhA05.A0r(C8t6.A00(C0RG.A0Y));
        C22506Amk c22506AmkA2N = bzhA05.A2N();
        C24750yX.A0C(c22506AmkA2N);
        return c22506AmkA2N;
    }
}
