package p000X;

import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.mig.scheme.schemes.BaseMigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import java.util.List;

/* renamed from: X.Exk */
/* loaded from: classes7.dex */
public final class C32024Exk extends AbstractC63432tz {
    public static final C53F A06;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MontageViewerFragment A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A05;

    static {
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(InterfaceC84623wX.A01);
        c53gA0E.A02 = C01903.auto_play_overlay;
        c53gA0E.A0A = null;
        A06 = new C53F(c53gA0E);
    }

    public C32024Exk() {
        super("ViewMoreComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1262713010) {
            MontageViewerFragment montageViewerFragment = ((C32024Exk) c89744Gn.A00.A01).A03;
            if (montageViewerFragment != null) {
                AbstractC39246IkN abstractC39246IkN = montageViewerFragment.A0O;
                abstractC39246IkN.A0S(abstractC39246IkN.A0I() + 1, true);
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String quantityString;
        Resources resourcesA09;
        int i;
        Object[] objArr;
        FbUserSession fbUserSession = this.A02;
        Uri uri = this.A01;
        int i2 = this.A00;
        List list = this.A04;
        List list2 = this.A05;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        AbstractC22361AkM.A0y(2, uri, list, list2);
        BaseMigColorScheme baseMigColorScheme = (BaseMigColorScheme) C272118f.A01(16650);
        if (list2.size() == zA0Q) {
            resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            i = 2132035271;
            objArr = new Object[]{list2.get(0)};
        } else {
            if (list2.size() != 2) {
                if (list2.size() >= 3) {
                    int i3 = i2 - 2;
                    quantityString = AbstractC165607oQ.A09(c41681s6).getQuantityString(R.plurals._name_removed__res_0x7f120148, i3, C18O.A1a(list2.get(0), list2.get(zA0Q ? 1 : 0), i3));
                } else {
                    quantityString = "";
                }
                C24750yX.A0F(quantityString);
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A0R();
                c53eA06.A0q(100.0f);
                c53eA06.A0b(100.0f);
                c53eA06.A2P(uri);
                c53eA06.A2R(A06);
                c53eA06.A2T(CallerContext.A0B("AutoPlayComponentSpec"));
                anonymousClass273A01.A2O(c53eA06);
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A0q(100.0f);
                c26uA01.A0R();
                C28u c28u = C28u.CENTER;
                c26uA01.A2R(c28u);
                c26uA01.A2V();
                c26uA01.A1o(c28u);
                c26uA01.A0K();
                c26uA01.A2P(new C56822gc(fbUserSession, null, baseMigColorScheme, new C56812gb(null, list), Float.valueOf(56.0f), null, null, null, 3, 0, false, false));
                C2HE c2heA05 = C2H9.A05(c41681s6, 0);
                c2heA05.A2h(2132027357);
                c2heA05.A2U();
                c2heA05.A0s(12.0f);
                c2heA05.A2p(baseMigColorScheme);
                c2heA05.A2a();
                c26uA01.A2O(c2heA05);
                C2HE c2heA0f = AbstractC22353AkE.A0f(c41681s6, quantityString, 0);
                c2heA0f.A2Q();
                c2heA0f.A0u(20.0f);
                C29V c29v = C29V.A0A;
                c2heA0f.A2n(c29v);
                c2heA0f.A2p(baseMigColorScheme);
                c2heA0f.A2c();
                c26uA01.A2O(c2heA0f);
                C24067BZo c24067BZoA05 = C25457Bwv.A05(c41681s6);
                c24067BZoA05.A0h(176.0f);
                c24067BZoA05.A0a(48.0f);
                AbstractC93744aC.A1E(c24067BZoA05, EnumC45451zD.A06);
                c24067BZoA05.A2P(2132027349);
                c24067BZoA05.A2R(baseMigColorScheme);
                AbstractC22354AkF.A1H(c24067BZoA05, c41681s6, C32024Exk.class, "ViewMoreComponent", -1262713010);
                c26uA01.A2O(c24067BZoA05);
                anonymousClass273A01.A2O(c26uA01);
                C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                c26uA012.A0q(100.0f);
                c26uA012.A0R();
                c26uA012.A0H();
                c26uA012.A2S(EnumC49622Gn.FLEX_END);
                c26uA012.A0K();
                c26uA012.A0x(14.0f);
                C2HE c2heA052 = C2H9.A05(c41681s6, 0);
                c2heA052.A2q(AbstractC165607oQ.A09(c41681s6).getString(2132027350));
                c2heA052.A2Q();
                c2heA052.A0u(20.0f);
                c2heA052.A2n(c29v);
                c2heA052.A2p(baseMigColorScheme);
                c2heA052.A2Z();
                c2heA052.A0H();
                c26uA012.A2O(c2heA052);
                anonymousClass273A01.A2O(c26uA012);
                return anonymousClass273A01.A00;
            }
            resourcesA09 = AbstractC165607oQ.A09(c41681s6);
            i = 2132035272;
            objArr = new Object[]{list2.get(0), list2.get(zA0Q ? 1 : 0)};
        }
        quantityString = resourcesA09.getString(i, objArr);
        C24750yX.A0F(quantityString);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        C53E c53eA062 = C53C.A06(c41681s6);
        c53eA062.A0R();
        c53eA062.A0q(100.0f);
        c53eA062.A0b(100.0f);
        c53eA062.A2P(uri);
        c53eA062.A2R(A06);
        c53eA062.A2T(CallerContext.A0B("AutoPlayComponentSpec"));
        anonymousClass273A012.A2O(c53eA062);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0q(100.0f);
        c26uA013.A0R();
        C28u c28u2 = C28u.CENTER;
        c26uA013.A2R(c28u2);
        c26uA013.A2V();
        c26uA013.A1o(c28u2);
        c26uA013.A0K();
        c26uA013.A2P(new C56822gc(fbUserSession, null, baseMigColorScheme, new C56812gb(null, list), Float.valueOf(56.0f), null, null, null, 3, 0, false, false));
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        c2heA053.A2h(2132027357);
        c2heA053.A2U();
        c2heA053.A0s(12.0f);
        c2heA053.A2p(baseMigColorScheme);
        c2heA053.A2a();
        c26uA013.A2O(c2heA053);
        C2HE c2heA0f2 = AbstractC22353AkE.A0f(c41681s6, quantityString, 0);
        c2heA0f2.A2Q();
        c2heA0f2.A0u(20.0f);
        C29V c29v2 = C29V.A0A;
        c2heA0f2.A2n(c29v2);
        c2heA0f2.A2p(baseMigColorScheme);
        c2heA0f2.A2c();
        c26uA013.A2O(c2heA0f2);
        C24067BZo c24067BZoA052 = C25457Bwv.A05(c41681s6);
        c24067BZoA052.A0h(176.0f);
        c24067BZoA052.A0a(48.0f);
        AbstractC93744aC.A1E(c24067BZoA052, EnumC45451zD.A06);
        c24067BZoA052.A2P(2132027349);
        c24067BZoA052.A2R(baseMigColorScheme);
        AbstractC22354AkF.A1H(c24067BZoA052, c41681s6, C32024Exk.class, "ViewMoreComponent", -1262713010);
        c26uA013.A2O(c24067BZoA052);
        anonymousClass273A012.A2O(c26uA013);
        C26u c26uA0122 = C26D.A01(c41681s6, null, 0);
        c26uA0122.A0q(100.0f);
        c26uA0122.A0R();
        c26uA0122.A0H();
        c26uA0122.A2S(EnumC49622Gn.FLEX_END);
        c26uA0122.A0K();
        c26uA0122.A0x(14.0f);
        C2HE c2heA0522 = C2H9.A05(c41681s6, 0);
        c2heA0522.A2q(AbstractC165607oQ.A09(c41681s6).getString(2132027350));
        c2heA0522.A2Q();
        c2heA0522.A0u(20.0f);
        c2heA0522.A2n(c29v2);
        c2heA0522.A2p(baseMigColorScheme);
        c2heA0522.A2Z();
        c2heA0522.A0H();
        c26uA0122.A2O(c2heA0522);
        anonymousClass273A012.A2O(c26uA0122);
        return anonymousClass273A012.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{Integer.valueOf(this.A00), this.A03, this.A02, this.A01, this.A04, this.A05};
    }
}
