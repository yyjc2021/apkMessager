package p000X;

import android.content.Context;
import com.facebook.orca.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.IRm */
/* loaded from: classes8.dex */
public final class C38595IRm extends C4DG {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final InterfaceC44603KzN A04;
    public final C120855mo A05;
    public final C27096Con A06;
    public final Function0 A07;
    public final Function0 A08;
    public final Function2 A09;
    public final Function2 A0A;
    public final Function2 A0B;
    public final C08R A0C;
    public final C08R A0D;
    public final int A0E;
    public final int A0F;
    public final int A0G;
    public final C4FK A0H;
    public final C4CK A0I;
    public final InterfaceC88834Ce A0J;
    public final AbstractC52182Sx A0K;
    public final C29X A0L;
    public final InterfaceC118555i8 A0M;
    public final List A0N;
    public final List A0O;
    public final boolean A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final boolean A0T;
    public final boolean A0U;
    public final boolean A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;
    public final boolean A0Z;

    public C38595IRm(C4FK c4fk, C4CK c4ck, InterfaceC88834Ce interfaceC88834Ce, AbstractC52182Sx abstractC52182Sx, C29X c29x, InterfaceC44603KzN interfaceC44603KzN, InterfaceC118555i8 interfaceC118555i8, C120855mo c120855mo, C27096Con c27096Con, List list, List list2, Function0 function0, Function0 function02, Function2 function2, Function2 function22, Function2 function23, C08R c08r, C08R c08r2, int i, int i2, int i3, int i4, int i5, int i6, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        AbstractC22361AkM.A0y(2, function2, function23, interfaceC44603KzN);
        this.A0N = list;
        this.A09 = function2;
        this.A0A = function22;
        this.A0B = function23;
        this.A04 = interfaceC44603KzN;
        this.A0P = z;
        this.A0Q = z2;
        this.A00 = i;
        this.A01 = i2;
        this.A0R = z3;
        this.A0S = z4;
        this.A0T = z5;
        this.A0U = z6;
        this.A0V = z7;
        this.A0H = c4fk;
        this.A0I = c4ck;
        this.A0J = interfaceC88834Ce;
        this.A05 = c120855mo;
        this.A0W = z8;
        this.A07 = function0;
        this.A0C = c08r;
        this.A06 = c27096Con;
        this.A08 = function02;
        this.A0O = list2;
        this.A0D = c08r2;
        this.A0E = i3;
        this.A0X = z9;
        this.A0F = -1;
        this.A0G = i4;
        this.A0Y = z10;
        this.A02 = i5;
        this.A0K = abstractC52182Sx;
        this.A0L = c29x;
        this.A03 = i6;
        this.A0M = interfaceC118555i8;
        this.A0Z = z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x023f  */
    @Override // p000X.C4DG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2G1 A0A(C49352Fl c49352Fl) {
        int i;
        boolean z;
        C24750yX.A0G(c49352Fl, 0);
        InterfaceC44603KzN interfaceC44603KzN = this.A04;
        C44241wy c44241wy = interfaceC44603KzN.B95().A02;
        boolean z2 = c44241wy.A0E;
        EnumC44251wz enumC44251wz = c44241wy.A07;
        boolean z3 = c44241wy.A0B;
        AbstractC36968HgI abstractC36968HgIBES = interfaceC44603KzN.BES();
        int iBET = interfaceC44603KzN.BET();
        float f = c44241wy.A00;
        int iB3a = interfaceC44603KzN.B3a();
        if (iB3a == 0) {
            i = 0;
        } else {
            if (iB3a != 1) {
                throw AbstractC10760Rg.A03("Invalid orientation value: ", iB3a);
            }
            i = 1;
        }
        boolean zBB0 = interfaceC44603KzN.BB0();
        boolean zBF7 = interfaceC44603KzN.BF7();
        int i2 = interfaceC44603KzN instanceof C59H ? ((C59H) interfaceC44603KzN).A00 : interfaceC44603KzN instanceof DJR ? ((DJR) interfaceC44603KzN).A01 : -1;
        int i3 = interfaceC44603KzN instanceof DJR ? ((DJR) interfaceC44603KzN).A00 : 0;
        boolean z4 = c44241wy.A0C;
        int i4 = c44241wy.A01;
        Boolean boolValueOf = Boolean.valueOf(z2);
        Integer numValueOf = Integer.valueOf(iBET);
        Float fValueOf = Float.valueOf(f);
        C40298J8t c40298J8t = new C40298J8t();
        c40298J8t.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        IEx iEx = (IEx) C2JB.A01(c49352Fl, new C43405Ker(abstractC36968HgIBES, enumC44251wz, f, iBET, i4, i, i2, i3, z2, z4, zBB0, zBF7, z3), new Object[]{boolValueOf, enumC44251wz, abstractC36968HgIBES, numValueOf, fValueOf, c40298J8t, Boolean.valueOf(zBB0), Boolean.valueOf(zBF7), Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z4), Integer.valueOf(i4), Boolean.valueOf(z3)}).A00();
        C2JG c2jgA00 = C2JB.A00(c49352Fl, C43448Kfd.A00);
        Object objA00 = C2JB.A00(c49352Fl, C43450Kff.A00).A00();
        int i5 = iEx.A03;
        C40298J8t c40298J8t2 = new C40298J8t();
        c40298J8t2.A00 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AnonymousClass476 anonymousClass476 = (AnonymousClass476) C2JB.A01(c49352Fl, new C22532AnB(8, c49352Fl, this), new Object[]{c40298J8t2, Boolean.valueOf(iEx.A0B), Boolean.valueOf(iEx.A0C), Integer.valueOf(iEx.A05), Integer.valueOf(iEx.A01)}).A00();
        JXF jxf = (JXF) C2JB.A00(c49352Fl, new C22532AnB(7, iEx, anonymousClass476)).A00();
        C37521HsG c37521HsG = (C37521HsG) C2JB.A00(c49352Fl, C43447Kfc.A00).A00();
        C27557CxW c27557CxW = (C27557CxW) C2JB.A01(c49352Fl, new C22532AnB(6, c37521HsG, anonymousClass476), new Object[]{anonymousClass476, c37521HsG}).A00();
        C37560Hst c37560Hst = (C37560Hst) C2JB.A01(c49352Fl, new C22532AnB(9, c37521HsG, anonymousClass476), new Object[]{anonymousClass476}).A00();
        Function2 function2A02 = AbstractC76923hg.A02(c49352Fl, new C22608AoS(3, iEx, c2jgA00, jxf));
        C1075453g c1075453gA00 = C5EN.A00(c49352Fl, C43449Kfe.A00);
        Function2 function2A022 = AbstractC76923hg.A02(c49352Fl, new C22476AmG(13, this, c1075453gA00));
        InterfaceC44258Ktf interfaceC44258Ktf = (InterfaceC44258Ktf) C2J4.A00(c49352Fl, C43452Kfh.A00, new Object[0]);
        C41681s6 c41681s6 = c49352Fl.A06;
        List list = this.A0N;
        BTS btsA00 = JDD.A00(c41681s6, interfaceC44258Ktf, jxf, list, this.A0A, this.A0B, this.A09, function2A02);
        C873844v c873844v = (C873844v) C2JB.A00(c49352Fl, C43451Kfg.A00).A00();
        D53 d53 = (D53) C2JB.A00(c49352Fl, new C36442HSy(c49352Fl, 47)).A00();
        C2JI.A00(c49352Fl, new L8D(18, d53, c873844v, this), new Object[]{this.A05});
        C2JI.A00(c49352Fl, new C22534AnD(3, c27557CxW, jxf, interfaceC44258Ktf, AbstractC76923hg.A04(c49352Fl, new E55(0, jxf, this)), function2A022), new Object[]{c37521HsG, c27557CxW});
        C2JI.A00(c49352Fl, new C36442HSy(objA00, 46), AbstractC22352AkD.A1a());
        Function2 function2A023 = AbstractC76923hg.A02(c49352Fl, new HTW(this, 45));
        Function2 function2A024 = AbstractC76923hg.A02(c49352Fl, new HTW(this, 46));
        Function2 function2A025 = AbstractC76923hg.A02(c49352Fl, new HTW(this, 47));
        Function0 function0A00 = AbstractC76923hg.A00(c49352Fl, new C36442HSy(this, 48));
        C08R c08rA04 = AbstractC76923hg.A04(c49352Fl, new E54(this, 0));
        Function0 function0A002 = AbstractC76923hg.A00(c49352Fl, new C22450Alq(c2jgA00, 1));
        Function0 function0A003 = AbstractC76923hg.A00(c49352Fl, new C22450Alq(this, 0));
        if (i5 == 1) {
            z = this.A0X;
        }
        C4FK c4fk = this.A0H;
        C4FK c51992Sc = c4fk;
        if (C24750yX.areEqual(c4fk, C120885mr.A0S)) {
            AnonymousClass050 anonymousClass050 = c41681s6.A03.A01;
            c51992Sc = (anonymousClass050.A0V && anonymousClass050.A07 == C0RG.A00) ? new C51992Sc() : null;
        }
        C23930BRh c23930BRh = (C23930BRh) C2JB.A01(c49352Fl, new C36442HSy(this, 49), new Object[]{Integer.valueOf(this.A02), Integer.valueOf(this.A03), Integer.valueOf(this.A01), Integer.valueOf(this.A00)}).A00();
        int iA08 = AbstractC165627oS.A08(c2jgA00);
        C24750yX.A0F(anonymousClass476);
        C24750yX.A0G(c37521HsG, 1);
        C24750yX.A0G(anonymousClass476, 3);
        C24750yX.A0G(interfaceC44258Ktf, 4);
        C24750yX.A0G(list, 6);
        AbstractC165617oR.A1U(function2A023, 7, function2A024);
        AbstractC93744aC.A1L(function2A025, 9, jxf);
        C24750yX.A0G(c1075453gA00, 13);
        C24750yX.A0G(c27557CxW, 14);
        AbstractC93764aE.A0l(15, c37560Hst, c873844v, function2A02);
        AbstractC36437HSs.A1V(c23930BRh, 19, function0A002);
        KGN kgn = new KGN();
        kgn.A09 = c37521HsG;
        kgn.A07 = iEx;
        kgn.A05 = anonymousClass476;
        kgn.A04 = interfaceC44258Ktf;
        kgn.A02 = btsA00;
        kgn.A0C = list;
        kgn.A0F = function2A023;
        kgn.A0G = function2A024;
        kgn.A0H = function2A025;
        kgn.A0A = jxf;
        kgn.A0D = function0A00;
        kgn.A0J = c08rA04;
        kgn.A03 = c1075453gA00;
        kgn.A08 = c27557CxW;
        kgn.A0B = c37560Hst;
        kgn.A06 = c873844v;
        kgn.A0I = function2A02;
        kgn.A00 = iA08;
        kgn.A01 = c23930BRh;
        kgn.A0E = function0A002;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iA082 = AbstractC165627oS.A08(c2jgA00);
        boolean z5 = this.A0P;
        boolean z6 = this.A0Q;
        Function0 function0 = null;
        if (z) {
            function0 = function0A003;
        }
        AbstractC36968HgI abstractC36968HgI = iEx.A06;
        boolean z7 = this.A0Y;
        boolean z8 = this.A0R;
        boolean z9 = this.A0S;
        boolean z10 = this.A0T;
        boolean z11 = this.A0U;
        boolean z12 = this.A0V;
        C4CK c4ck = this.A0I;
        List listA07 = c4ck != null ? C24750yX.A07(c4ck) : null;
        InterfaceC88834Ce interfaceC88834Ce = this.A0J;
        boolean z13 = this.A0W;
        List list2 = this.A0O;
        return new C2G1(this.A0L, kgn, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22353AkE.A0o(new InterfaceC90334Jk() { // from class: X.3Ta
            @Override // p000X.InterfaceC90334Jk
            public /* bridge */ /* synthetic */ Object A8C(Context context) {
                C24750yX.A0G(context, 0);
                C45251ym c45251ym = new C45251ym(context, new C2TT(context));
                c45251ym.setId(R.id._name_removed__res_0x7f0b12c8);
                return c45251ym;
            }
        }, 3, false), new C29750Dxj(c51992Sc, interfaceC88834Ce, abstractC36968HgI, c23930BRh, c49352Fl, anonymousClass476, this.A0M, c873844v, iEx, c27557CxW, c37521HsG, d53, c37560Hst, listA07, list2 != null ? AbstractC12100Xa.A0j(list2) : null, function0, iA082, this.A0G, this.A0F, this.A0E, z7, z6, z5, z8, this.A0Z, z13, z10, z11, z12, z9, this.A0X)));
    }
}
