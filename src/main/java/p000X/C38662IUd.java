package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38662IUd extends AbstractC63432tz {
    public static final int A0C = EnumC45451zD.A03.A00() * 2;
    public static final int A0D = EnumC45451zD.A04.A00() * 2;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47742MnR A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C47743MnS A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0B;

    public C38662IUd() {
        super("RequestCodeComponent");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        View view;
        View.OnClickListener onClickListener;
        switch (c89744Gn.A01) {
            case -1975520952:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                String str = ((JLN) obj).A00;
                C47742MnR c47742MnR = ((C38662IUd) c4aq).A06;
                if (str != null) {
                    c47742MnR.A00 = str;
                }
                if (c41681s6.A02 != null) {
                    c41681s6.A0T(AbstractC22359AkK.A0N(), "updateState:RequestCodeComponent.increaseUiVersion");
                    return null;
                }
                return null;
            case -1760520986:
                C4AQ c4aq2 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C38662IUd) c4aq2).A04;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case -256462297:
                C4AQ c4aq3 = c89744Gn.A00.A01;
                view = ((C4b5) obj).A00;
                onClickListener = ((C38662IUd) c4aq3).A03;
                break;
            case 96515278:
                C4AQ c4aq4 = c89744Gn.A00.A01;
                int i = ((JRT) obj).A00;
                C38662IUd c38662IUd = (C38662IUd) c4aq4;
                C47743MnS c47743MnS = c38662IUd.A07;
                if (c38662IUd.A03 == null || i != 6 || TextUtils.isEmpty(c47743MnS.A00.trim())) {
                    return C18N.A0g();
                }
                Preconditions.checkNotNull(null);
                throw C0RU.createAndThrow();
            case 1931733614:
                C1GF c1gf2 = c89744Gn.A00;
                C4AQ c4aq5 = c1gf2.A01;
                C41681s6 c41681s62 = c1gf2.A00;
                String str2 = ((C40718JPl) obj).A01;
                C47743MnS c47743MnS2 = ((C38662IUd) c4aq5).A07;
                if (c41681s62.A02 != null) {
                    c41681s62.A0T(AbstractC22359AkK.A0N(), "updateState:RequestCodeComponent.increaseUiVersion");
                }
                if (str2 != null) {
                    c47743MnS2.A00 = str2;
                    return null;
                }
                return null;
            default:
                return null;
        }
        onClickListener.onClick(view);
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        c41681s6.A0I();
        Drawable drawable = this.A02;
        String str = this.A0B;
        CharSequence charSequence = this.A09;
        C47742MnR c47742MnR = this.A06;
        C47743MnS c47743MnS = this.A07;
        int i = this.A00;
        int i2 = this.A01;
        MigColorScheme migColorScheme = this.A08;
        String str2 = this.A0A;
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        boolean z = AbstractC165607oQ.A09(c41681s6).getBoolean(R.bool._name_removed__res_0x7f050002);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        if (z) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2Q();
            c49312FhA05.A0a(170.0f);
            c49312FhA05.A0s(52.0f);
            c49312FhA05.A2S(drawable);
            c26uA012.A2P(c49312FhA05.A2N());
        }
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2o((AbstractC44809L6o.A00(134).equals(str2) || AbstractC44809L6o.A00(135).equals(str2)) ? C29T.A08 : C29T.A06);
        c2heA0i.A2U();
        c2heA0i.A0s(A0C);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        float f = A0D;
        c2heA0i.A1s(anonymousClass277, f);
        c2heA0i.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0i);
        C2HE c2heA0i2 = AbstractC22359AkK.A0i(c41681s6, charSequence, false);
        c2heA0i2.A2p(migColorScheme);
        c2heA0i2.A2c();
        c2heA0i2.A2V();
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        c2heA0i2.A0s(AbstractC165607oQ.A02(enumC45451zD));
        c2heA0i2.A1s(anonymousClass277, f);
        c2heA0i2.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0i2);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A1s(anonymousClass277, f);
        IJW ijwA05 = C38691IVg.A05(c41681s6);
        C38691IVg c38691IVg = ijwA05.A01;
        c38691IVg.A06 = migColorScheme;
        c38691IVg.A05 = c47743MnS;
        ijwA05.A02.set(0);
        c38691IVg.A07 = ((AbstractC88894Cm) ijwA05).A02.A0C(2132029728);
        ijwA05.A01.A0B = true;
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.VERTICAL;
        ijwA05.A1t(anonymousClass2772, 8.0f);
        ijwA05.A01.A03 = c41681s6.A0E(C38662IUd.class, "RequestCodeComponent", 1931733614);
        ijwA05.A01.A04 = c41681s6.A0E(C38662IUd.class, "RequestCodeComponent", 96515278);
        anonymousClass273A01.A2P(ijwA05.A2N());
        C38672IUn c38672IUn = new C38672IUn();
        C38320IGv c38320IGv = new C38320IGv(c38672IUn, c41681s6, 0, 0);
        c38320IGv.A03 = new String[]{"stateContainer"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c38320IGv.A02 = bitSetA1D;
        c38320IGv.A01 = c38672IUn;
        c38320IGv.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c38672IUn.A02 = migColorScheme;
        c38672IUn.A01 = c47742MnR;
        bitSetA1D.set(0);
        c38320IGv.A0p(70.0f);
        c38320IGv.A0R();
        c38320IGv.A1v(AnonymousClass277.START, 0.0f);
        c38320IGv.A1v(anonymousClass2772, 0.0f);
        c38320IGv.A1t(anonymousClass2772, 8.0f);
        c38320IGv.A01.A00 = c41681s6.A0E(C38662IUd.class, "RequestCodeComponent", -1975520952);
        AbstractC88894Cm.A05(c38320IGv.A02, c38320IGv.A03, 1);
        c38320IGv.A0D();
        anonymousClass273A01.A2P(c38320IGv.A01);
        anonymousClass273A01.A0Z(0.0f);
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A01);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C22826AsK c22826AsKA05 = C22827AsL.A05(c41681s6);
        c22826AsKA05.A1o(c28u);
        c22826AsKA05.A2R(c26uA012.A00);
        c26uA013.A2P(c22826AsKA05.A2N());
        c26uA013.A2S(z ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER);
        c26uA013.A0K();
        AbstractC22352AkD.A1G(c26uA013, c26uA01);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        C18O.A13(c26uA014, enumC45451zD2, anonymousClass277);
        c26uA014.A0Z(0.0f);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2L("");
        c22824AsIA05.A2Q(i);
        c22824AsIA05.A2R(migColorScheme);
        c22824AsIA05.A2M(!TextUtils.isEmpty(c47743MnS.A00));
        c22824AsIA05.A0s(AbstractC165607oQ.A02(enumC45451zD));
        AbstractC22354AkF.A1H(c22824AsIA05, c41681s6, C38662IUd.class, "RequestCodeComponent", -256462297);
        c26uA014.A2P(c22824AsIA05.A2N());
        C22978Aup c22978AupA05 = C22977Auo.A05(c41681s6);
        c22978AupA05.A2L("");
        c22978AupA05.A2P(i2);
        c22978AupA05.A2Q(migColorScheme);
        c22978AupA05.A0s(AbstractC165607oQ.A02(enumC45451zD));
        c22978AupA05.A0r(AbstractC165607oQ.A02(enumC45451zD2));
        AbstractC22354AkF.A1H(c22978AupA05, c41681s6, C38662IUd.class, "RequestCodeComponent", -1760520986);
        AbstractC22355AkG.A1C(c26uA014, c26uA01, c22978AupA05.A2N());
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IW1();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A08, Integer.valueOf(this.A00), this.A03, this.A06, this.A09, this.A07, this.A05, this.A02, Integer.valueOf(this.A01), this.A04, this.A0A, this.A0B};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
