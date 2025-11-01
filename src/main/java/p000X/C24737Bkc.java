package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24737Bkc extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C45761zk A02;
    public C120855mo A03;
    public InterfaceC187048r6 A04;
    public BOZ A05;
    public C194679Gh A06;
    public MigColorScheme A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C120855mo c120855mo = this.A03;
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61682qx.A00(null, C0RG.A06, 0, AbstractC22359AkK.A07()), C0RG.A0C, false, 2);
        long jA04 = AbstractC165617oR.A04();
        C4FK c4fk = C120885mr.A0S;
        C41681s6 c41681s6 = c479229a.A06;
        AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
        C77983jn c77983jn = anonymousClass050.A02;
        boolean z = anonymousClass050.A0Y;
        AnonymousClass655 anonymousClass655A0Y = AbstractC22352AkD.A0Y(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C194679Gh c194679Gh = this.A06;
        BOZ boz = this.A05;
        MigColorScheme migColorScheme = this.A07;
        C45761zk c45761zk = this.A02;
        C0X0 c0x0 = this.A00;
        Typeface typeface = C25038BpT.A08;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c194679Gh, 2);
        AbstractC22363AkO.A0u(3, boz, migColorScheme, c45761zk, c0x0);
        C25038BpT c25038BpT = new C25038BpT();
        c25038BpT.A01 = fbUserSession;
        c25038BpT.A04 = c194679Gh;
        c25038BpT.A03 = boz;
        c25038BpT.A05 = migColorScheme;
        c25038BpT.A02 = c45761zk;
        c25038BpT.A00 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c25038BpT, anonymousClass655A0Y, "header", false);
        C9O5 c9o5 = new C9O5();
        c9o5.A00 = fbUserSession;
        c9o5.A01 = c194679Gh;
        c9o5.A02 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c9o5, anonymousClass655A0Y, "detailed_view", false);
        InterfaceC187048r6 interfaceC187048r6 = this.A04;
        long j = C24972BoP.A04;
        C24750yX.A0G(interfaceC187048r6, 4);
        C24972BoP c24972BoP = new C24972BoP();
        c24972BoP.A00 = fbUserSession;
        c24972BoP.A02 = boz;
        c24972BoP.A03 = migColorScheme;
        c24972BoP.A01 = interfaceC187048r6;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass655.A00(c24972BoP, anonymousClass655A0Y, "comment", false);
        return new C120995n2(c4fk, null, null, null, null, c29xA01, null, AnonymousClass657.A06(c41681s6, c77983jn, AbstractC165617oR.A02(c479229a, jA04), z), anonymousClass655A0Y.A01, c120855mo, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, true, true, true, true, false, false);
    }
}
