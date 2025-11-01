package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function1;

/* renamed from: X.BrW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25165BrW extends C1H4 {
    public static final CallerContext A05 = CallerContext.A0B("MemoriesListItemComponent");
    public final MemoryListItemModel A00;
    public final MigColorScheme A01;
    public final Function1 A02;
    public final FbUserSession A03;
    public final Function1 A04;

    public C25165BrW(FbUserSession fbUserSession, MemoryListItemModel memoryListItemModel, MigColorScheme migColorScheme, Function1 function1, Function1 function12) {
        AbstractC93764aE.A0k(1, fbUserSession, function1, function12);
        C24750yX.A0G(migColorScheme, 5);
        this.A03 = fbUserSession;
        this.A00 = memoryListItemModel;
        this.A02 = function1;
        this.A04 = function12;
        this.A01 = migColorScheme;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Function1 function1 = this.A04;
        C29Y c29y = C29X.A02;
        long jA05 = C18O.A05(EnumC45451zD.A06);
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        long jA052 = C18O.A05(enumC45451zD);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A07, 0, C18O.A05(enumC45451zD));
        Integer num = C0RG.A1G;
        C29X c29xA0U = AbstractC22362AkN.A0U(c29xA00, AbstractC165607oQ.A0s(num, 0, jA05), 0, jA052);
        MigColorScheme migColorScheme = this.A01;
        int iBHB = migColorScheme.BHB();
        Integer num2 = C0RG.A00;
        C29X c29xA0a = AbstractC22362AkN.A0a(c29xA0U, AbstractC165607oQ.A0t(num2, AbstractC165607oQ.A0f(iBHB), 2), num2, 0);
        Integer num3 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA0a, num3, 1.0f, 1);
        Integer num4 = C0RG.A0C;
        C29X c29xA003 = C61672qw.A00(c29xA002, num4, 0.0f, 1);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.SPACE_BETWEEN;
        C28u c28u = C28u.CENTER;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA004 = C61672qw.A00(null, num4, 0.0f, 1);
        Integer num5 = C0RG.A0u;
        C29X c29xA01 = C61692qy.A01(c29xA004, num5, true, 2);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s63);
        c22594AoDA05.A2P();
        C22594AoD.A07(c22594AoDA05, migColorScheme);
        c22594AoDA05.A2R(6.0f);
        C53E c53eA06 = C53C.A06(c41681s63);
        MemoryListItemModel memoryListItemModel = this.A00;
        c53eA06.A2P(memoryListItemModel.A03);
        c53eA06.A0Z(0.0f);
        c53eA06.A0a(70.0f);
        c53eA06.A0p(70.0f);
        AbstractC165627oS.A1H(C22594AoD.A06(c22594AoDA05, AbstractC22355AkG.A0G(c53eA06, A05)), c41681s62, c2h4A0V2, c2h4A0V, c29xA01);
        C29X c29xA0O = AbstractC22361AkM.A0O(null, num3, 1);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A03;
        long jA053 = C18O.A05(enumC45451zD2);
        Integer num6 = C0RG.A06;
        C29X c29xA0N = AbstractC165637oT.A0N(c29xA0O, AbstractC165607oQ.A0s(num6, 0, jA053), num5, true, 2);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        C28u c28u2 = C28u.STRETCH;
        EnumC49622Gn enumC49622Gn2 = EnumC49622Gn.CENTER;
        C41681s6 c41681s64 = c2h4A0V3.A00;
        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s64);
        String strA0y = AbstractC22354AkF.A0y(AbstractC22358AkJ.A0O(), num6, memoryListItemModel.A02);
        C41681s6 c41681s65 = c2h4A0V4.A00;
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s65, migColorScheme, strA0y, 0);
        c2heA0h.A2d();
        c2heA0h.A2g(1);
        c2heA0h.A2R();
        c2heA0h.A2U();
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A09;
        AbstractC165617oR.A1G(c2heA0h, enumC45451zD3);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s65, c2h4A0V4, migColorScheme, c2heA0h, 0);
        String str = memoryListItemModel.A07;
        if (str == null && (str = memoryListItemModel.A08) == null) {
            str = "";
        }
        AbstractC165627oS.A1O(c2heA0Y, str);
        c2heA0Y.A2g(1);
        c2heA0Y.A2R();
        AbstractC165617oR.A1G(c2heA0Y, enumC45451zD3);
        C2HE c2heA0Y2 = AbstractC22361AkM.A0Y(c41681s65, c2h4A0V4, migColorScheme, c2heA0Y, 0);
        AbstractC165627oS.A1O(c2heA0Y2, AbstractC480029j.A08(c2h4A0V4, memoryListItemModel.A01 != 0 ? 2132025523 : 2132025520));
        c2heA0Y2.A2g(1);
        c2heA0Y2.A2R();
        AbstractC165617oR.A1G(c2heA0Y2, enumC45451zD3);
        AbstractC93744aC.A1H(c2h4A0V4, c2heA0Y2);
        AbstractC165627oS.A1H(C2H5.A0L(c41681s64, c2h4A0V4, null, c28u2, enumC49622Gn2), c41681s62, c2h4A0V3, c2h4A0V, c29xA0N);
        if (memoryListItemModel.A05 != null) {
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C29X c29xA012 = C61692qy.A01(AbstractC22362AkN.A0O(null, AbstractC22352AkD.A00(enumC45451zD2), 0), num, C22383Akj.A0B(function1, this, 42), 2);
            C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
            C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V5, 0);
            AbstractC22353AkE.A1D(EnumC34131dQ.A4U, c45761zkA0O, c49312FhA0V, migColorScheme.B7P());
            AbstractC22359AkK.A1K(c49312FhA0V.A2N(), c41681s62, c2h4A0V5, c2h4A0V, c29xA012);
        }
        return AbstractC41981JtC.A02(new C41605JkL(EnumC39816IvN.A05, num2, null), new JWS(AbstractC480029j.A08(c479229a, 2132025521), C29965E3g.A00(this, 5)), new K7J(AbstractC165617oR.A04()), new C41590Jk6(EnumC39763IuW.A03, K7M.A00), C2H5.A0k(c41681s6, c2h4A0V, c29xA003, c28u, c28u, enumC49622Gn), c479229a, null, null, false);
    }
}
