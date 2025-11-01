package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bvd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25377Bvd extends AbstractC63432tz {
    public static final CallerContext A02 = CallerContext.A0B("SavedRepliesListItemLayoutSpec");

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C59V A01;

    public C25377Bvd() {
        super("SavedRepliesListItemLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C59V c59v = this.A01;
        C24750yX.A0H(c41681s6, 0, c59v);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.RIGHT;
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        C18O.A13(c26uA01, enumC45451zD, anonymousClass277);
        c26uA01.A0K();
        String str = c59v.A04;
        if (str != null && str.length() != 0) {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A2p(c59v.A01);
            c2heA05.A2b();
            c2heA05.A2V();
            c2heA05.A2q(str);
            AbstractC165607oQ.A1L(c26uA01, c2heA05);
            c26uA01.A20(AnonymousClass277.TOP, AbstractC22353AkE.A00());
        }
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2p(c59v.A01);
        c2heA052.A2c();
        c2heA052.A2U();
        c2heA052.A2q(c59v.A03);
        c2heA052.A2g(4);
        AbstractC165607oQ.A1L(c26uA01, c2heA052);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A2U();
        AbstractC93744aC.A1D(anonymousClass273A01, EnumC45451zD.A06);
        AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
        AbstractC165617oR.A1G(anonymousClass273A01, enumC45451zD);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        String str2 = c59v.A02;
        if (str2 != null && str2.length() != 0) {
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            AbstractC165617oR.A1F(c26uA012, EnumC45451zD.A04);
            C53E c53eA06 = C53C.A06(c41681s6);
            C53G c53gA0E = AbstractC165607oQ.A0E();
            c53gA0E.A01(InterfaceC84623wX.A04);
            AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A00(10.0f));
            AbstractC22354AkF.A1G(c53eA06, str2);
            c53eA06.A2T(A02);
            c53eA06.A0p(62.0f);
            c53eA06.A0a(62.0f);
            c26uA012.A2O(c53eA06);
            anonymousClass273A01.A2O(c26uA012);
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
