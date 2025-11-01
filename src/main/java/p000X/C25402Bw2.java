package p000X;

import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.Html;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Bw2, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25402Bw2 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Uri A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Boolean A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;
    public static final CallerContext A0A = CallerContext.A0B("PreviewBubbleComponentSpec");
    public static final MigColorScheme A0B = LightColorScheme.A00();
    public static final Integer A0E = 100;
    public static final Boolean A0D = C18N.A0g();
    public static final ImmutableList A0C = ImmutableList.m410of();

    public C25402Bw2() {
        super("PreviewBubbleComponent");
        this.A02 = A0B;
        this.A06 = A0E;
        this.A04 = A0D;
        this.A03 = A0C;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        String string;
        AnonymousClass277 anonymousClass277;
        EnumC45451zD enumC45451zD;
        C2H9 c2h9A2N;
        C1GB c1gb;
        C2HE c2heA0o;
        Uri uri = this.A00;
        FbUserSession fbUserSession = this.A01;
        Boolean bool = this.A04;
        String str = this.A08;
        ImmutableList immutableList = this.A03;
        String str2 = this.A07;
        Integer num = this.A06;
        MigColorScheme migColorScheme = this.A02;
        boolean z = this.A09;
        Integer num2 = this.A05;
        C40611px c40611px = (C40611px) C1C7.A04(fbUserSession, 66479);
        GradientDrawable gradientDrawable = (GradientDrawable) c41681s6.A0C.getDrawable(C01903.preview_bubble_background);
        gradientDrawable.setColor(z ? num2.intValue() : migColorScheme.Az7());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0J();
        anonymousClass273A01.A0g(80.0f);
        C53E c53eA06 = C53C.A06(c41681s6);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A02(C01892.external_share_image_placeholder);
        AbstractC22358AkJ.A19(c53eA06, c53gA0E, C53U.A01(AbstractC81593qX.A02(18.0f), 0.0f, 0.0f, AbstractC81593qX.A02(18.0f)));
        AbstractC22361AkM.A12(uri, c53eA06);
        c53eA06.A2T(A0A);
        c53eA06.A0p(num.intValue());
        anonymousClass273A01.A2P(AbstractC22352AkD.A0F(c53eA06));
        if (bool.booleanValue()) {
            AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A012.A0J();
            anonymousClass273A012.A2U();
            anonymousClass277 = AnonymousClass277.HORIZONTAL;
            enumC45451zD = EnumC45451zD.A04;
            C18O.A13(anonymousClass273A012, enumC45451zD, anonymousClass277);
            if (str2 != null) {
                c2heA0o = AbstractC165607oQ.A0o(c41681s6, false);
                c2heA0o.A0J();
                c2heA0o.A2q(str2);
                c2heA0o.A2c();
                c2heA0o.A2U();
                c2heA0o.A2p(migColorScheme);
                c2heA0o.A2g(1);
                c2heA0o.A2R();
            } else {
                c2heA0o = null;
            }
            anonymousClass273A012.A2O(c2heA0o);
            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
            C22876At8 c22876At8A05 = C22877At9.A05(c41681s6);
            c22876At8A05.A2Q(migColorScheme);
            c22876At8A05.A2P(24.0f);
            c26uA01.A2O(c22876At8A05);
            anonymousClass273A012.A2O(c26uA01);
            c1gb = anonymousClass273A012.A00;
        } else {
            if (c40611px.A0G()) {
                string = Html.fromHtml(str == null ? "" : str).toString();
            } else {
                string = str;
            }
            C26u c26uA012 = C26D.A01(c41681s6, null, 0);
            anonymousClass277 = AnonymousClass277.HORIZONTAL;
            enumC45451zD = EnumC45451zD.A04;
            C18O.A13(c26uA012, enumC45451zD, anonymousClass277);
            c26uA012.A2V();
            if (str != null) {
                C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, string, false);
                c2heA0i.A2X();
                c2heA0i.A2U();
                c2heA0i.A2p(migColorScheme);
                c2heA0i.A2g(1);
                c2heA0i.A2R();
                c2h9A2N = c2heA0i.A2N();
            } else {
                c2h9A2N = null;
            }
            c26uA012.A2P(c2h9A2N);
            C4GG it = immutableList.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C2HE c2heA0o2 = AbstractC165607oQ.A0o(c41681s6, false);
                AbstractC165627oS.A1O(c2heA0o2, strA0h);
                c2heA0o2.A2p(migColorScheme);
                c2heA0o2.A2g(1);
                c2heA0o2.A2R();
                AbstractC165607oQ.A1L(c26uA012, c2heA0o2);
            }
            c1gb = c26uA012.A00;
        }
        anonymousClass273A01.A2P(c1gb);
        anonymousClass273A01.A1Q(gradientDrawable);
        AbstractC93744aC.A1E(anonymousClass273A01, enumC45451zD);
        AbstractC165617oR.A1J(anonymousClass273A01, EnumC45451zD.A03, anonymousClass277);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A02, this.A00, this.A06, this.A04, this.A07, this.A03, this.A08, Boolean.valueOf(this.A09), this.A01};
    }
}
