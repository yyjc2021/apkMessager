package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BxV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25493BxV extends AbstractC63432tz {
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0A;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0F;

    static {
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        A0J = enumC45451zD.A00();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A04;
        A0G = enumC45451zD2.A00();
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A06;
        A0L = enumC45451zD3.A00();
        A0I = enumC45451zD.A00();
        A0H = enumC45451zD2.A00() * 2;
        A0K = enumC45451zD3.A00();
    }

    public C25493BxV() {
        super("BusinessInboxNuxComponent");
    }

    public static AnonymousClass271 A05(Drawable drawable, C41681s6 c41681s6, MigColorScheme migColorScheme, CharSequence charSequence, CharSequence charSequence2) {
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        float f = A0H;
        anonymousClass273A01.A0u(f);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
        c49312FhA05.A2Q();
        c49312FhA05.A2S(C45801zo.A00(AbstractC165607oQ.A09(c41681s6), drawable, migColorScheme.B2r()));
        AbstractC22354AkF.A1O(anonymousClass273A01, c49312FhA05);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, charSequence, false);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2X();
        c2heA0i.A2U();
        AbstractC165607oQ.A1L(c26uA01, c2heA0i);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(true);
        c2heA05.A2q(charSequence2);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2c();
        c2heA05.A2V();
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        c26uA01.A0v(A0I);
        c26uA01.A1s(AnonymousClass277.LEFT, f);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        return anonymousClass273A01.A00;
    }

    public static C24062BZj A06(C41681s6 c41681s6) {
        C25493BxV c25493BxV = new C25493BxV();
        C24062BZj c24062BZj = new C24062BZj(c25493BxV, c41681s6, 0, 0);
        c24062BZj.A03 = new String[]{"colorScheme", "description1", "description2", "description3", "descriptionIcon1", "descriptionIcon2", "descriptionIcon3", "descriptionTitle1", "descriptionTitle2", "descriptionTitle3", "fbUserSession", "logoRes", "onPrimaryButtonClickListener", "primaryButtonText", "title"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(15);
        c24062BZj.A02 = bitSetA1D;
        c24062BZj.A01 = c25493BxV;
        c24062BZj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24062BZj;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        } else {
            if (i == 1446261331) {
                C4AQ c4aq = c89744Gn.A00.A01;
                ((C25493BxV) c4aq).A04.onClick(((C4b5) obj).A00);
                return null;
            }
            if (i == 1731297249) {
                throw AnonymousClass001.A0R("onClick");
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        C2H9 c2h9A2N;
        String str = this.A0F;
        CharSequence charSequence = this.A0A;
        CharSequence charSequence2 = this.A0B;
        CharSequence charSequence3 = this.A0C;
        CharSequence charSequence4 = this.A07;
        CharSequence charSequence5 = this.A08;
        CharSequence charSequence6 = this.A09;
        Drawable drawable = this.A01;
        Drawable drawable2 = this.A02;
        Drawable drawable3 = this.A03;
        CharSequence charSequence7 = this.A0E;
        int i = this.A00;
        MigColorScheme migColorScheme = this.A06;
        CharSequence charSequence8 = this.A0D;
        C272118f.A01(67756);
        boolean zA1S = AnonymousClass001.A1S(charSequence8);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A0K();
        boolean z = AbstractC165607oQ.A09(c41681s6).getBoolean(R.bool._name_removed__res_0x7f050002);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        C28u c28u = C28u.CENTER;
        c26uA012.A2R(c28u);
        if (z) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, 0);
            c49312FhA05.A2R(i);
            c49312FhA05.A0s(A0K);
            c49312FhA05.A0p(360.0f);
            c49312FhA05.A0a(192.0f);
            c26uA012.A2P(c49312FhA05.A2N());
        }
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, str, false);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A2o(C29T.A06);
        c2heA0i.A2D(true);
        c2heA0i.A2U();
        c2heA0i.A0s(A0J);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.HORIZONTAL;
        c2heA0i.A1s(anonymousClass277, A0H);
        c2heA0i.A2Q();
        AbstractC165607oQ.A1L(c26uA012, c2heA0i);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        c26uA013.A0L();
        c26uA013.A0s(A0G);
        float f = A0L;
        c26uA013.A1t(anonymousClass277, f);
        c26uA013.A2P(A05(drawable, c41681s6, migColorScheme, charSequence, charSequence4));
        c26uA013.A2P(A05(drawable2, c41681s6, migColorScheme, charSequence2, charSequence5));
        AbstractC22355AkG.A1C(c26uA013, c26uA012, A05(drawable3, c41681s6, migColorScheme, charSequence3, charSequence6));
        C26u c26uA06 = C22826AsK.A06(c26uA012, c41681s6, c28u);
        c26uA06.A2S(z ? EnumC49622Gn.FLEX_START : EnumC49622Gn.CENTER);
        c26uA06.A0K();
        AbstractC22352AkD.A1G(c26uA06, c26uA01);
        if (zA1S) {
            C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorScheme, charSequence8, 0);
            c2heA0h.A2V();
            c2heA0h.A2W();
            c2heA0h.A2g(1);
            c2heA0h.A2Q();
            EnumC45451zD enumC45451zD = EnumC45451zD.A05;
            AbstractC93744aC.A1E(c2heA0h, enumC45451zD);
            AbstractC165617oR.A1J(c2heA0h, enumC45451zD, anonymousClass277);
            c2h9A2N = c2heA0h.A2N();
        } else {
            c2h9A2N = null;
        }
        c26uA01.A2P(c2h9A2N);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0L();
        c26uA014.A1t(anonymousClass277, f);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A0L();
        c22824AsIA05.A2T(charSequence7);
        c22824AsIA05.A2R(migColorScheme);
        AbstractC22354AkF.A1H(c22824AsIA05, c41681s6, C25493BxV.class, "BusinessInboxNuxComponent", 1446261331);
        c26uA014.A2P(c22824AsIA05.A2N());
        AbstractC93744aC.A1E(c26uA014, zA1S ? EnumC45451zD.A05 : EnumC45451zD.A06);
        AbstractC165617oR.A1G(c26uA014, EnumC45451zD.A06);
        AbstractC22352AkD.A1G(c26uA014, c26uA01);
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A06, this.A07, this.A08, this.A09, this.A01, this.A02, this.A03, this.A0A, this.A0B, this.A0C, this.A05, this.A0D, Integer.valueOf(this.A00), this.A04, null, this.A0E, null, this.A0F};
    }
}
