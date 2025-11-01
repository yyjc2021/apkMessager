package p000X;

import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AsP */
/* loaded from: classes6.dex */
public final class C22831AsP extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC22771ArO A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A0C;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;
    public static final U9Q A0I = EnumC44601xd.A03;
    public static final U9Q A0H = C29V.A05;
    public static final EnumC94054aj A0K = EnumC94054aj.A02;
    public static final EnumC22771ArO A0J = EnumC22771ArO.A02;

    public C22831AsP() {
        super("MigFilledLargeTintableButton");
        this.A0B = A0J;
        this.A06 = A0I;
        this.A07 = A0H;
        this.A0G = true;
        this.A01 = 28;
        this.A0C = A0K;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iA00;
        FbUserSession fbUserSession = this.A04;
        CharSequence charSequence = this.A0F;
        U9Q u9q = this.A08;
        U9Q u9q2 = this.A09;
        MigColorScheme migColorScheme = this.A0D;
        U9Q u9q3 = this.A06;
        U9Q u9q4 = this.A07;
        U9Q u9q5 = this.A0A;
        Drawable drawable = this.A02;
        C1GB c1gb = this.A05;
        EnumC94054aj enumC94054aj = this.A0C;
        int i = this.A01;
        int i2 = this.A00;
        boolean z = this.A0G;
        CharSequence charSequence2 = this.A0E;
        View.OnClickListener onClickListener = this.A03;
        EnumC22771ArO enumC22771ArO = this.A0B;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC22363AkO.A1V(charSequence, u9q, u9q2, migColorScheme, u9q3);
        AbstractC165617oR.A1W(u9q4, 7, enumC94054aj);
        C24750yX.A0G(enumC22771ArO, 18);
        C29T c29t = C29T.A03;
        C29T c29t2 = C29T.A04;
        int iA002 = C0CS.A00(C41681s6.A00(c41681s6), 16.0f);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA002;
        c94074alA05.A0i(100.0f);
        c94074alA05.A2R(48.0f);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
        c94074alA05.A2b(charSequence);
        c94064ak.A0D = Layout.Alignment.ALIGN_CENTER;
        c94064ak.A01 = i2;
        c94064ak.A0C = drawable;
        c94064ak.A0G = AbstractC165627oS.A0U(c1gb);
        c94064ak.A0H = enumC94054aj;
        c94074alA05.A2T(i);
        c94074alA05.A2Z(AbstractC49822Hj.A03(c29t));
        c94074alA05.A2a(AbstractC49822Hj.A04(c29t));
        c94064ak.A0M = null;
        c94064ak.A0I = AbstractC49822Hj.A03(c29t2);
        c94064ak.A0K = AbstractC49822Hj.A04(c29t2);
        c94074alA05.A2d(false);
        c94074alA05.A2M(z);
        c94064ak.A0E = onClickListener;
        if (!z || enumC94054aj == EnumC94054aj.A03) {
            if (enumC22771ArO.ordinal() != 0) {
                throw C18N.A16();
            }
            float f = iA002;
            if (enumC94054aj == EnumC94054aj.A02) {
                iA00 = migColorScheme.CsG(u9q3);
            } else {
                int iCsG = migColorScheme.CsG(u9q);
                int[] iArr = AbstractC50172Iv.A00;
                iA00 = C0DG.A00(iCsG, 0.4f);
            }
            c94074alA05.A2X(AbstractC50172Iv.A05(f, iA00));
            c94074alA05.A2W(migColorScheme.CsG(u9q4));
            c94064ak.A07 = u9q5 != null ? migColorScheme.CsG(u9q5) : migColorScheme.CsG(u9q2);
        } else {
            if (enumC22771ArO.ordinal() != 0) {
                throw C18N.A16();
            }
            c94074alA05.A2X(AbstractC50172Iv.A01(u9q, migColorScheme, iA002));
            c94074alA05.A2W(migColorScheme.CsG(u9q2));
        }
        if (charSequence2 != null && !AbstractC18130li.A0Q(charSequence2)) {
            charSequence = charSequence2;
        }
        c94074alA05.A2L(charSequence);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0B, this.A0D, this.A0E, this.A06, this.A07, Boolean.valueOf(this.A0G), this.A04, this.A02, Integer.valueOf(this.A00), Integer.valueOf(this.A01), this.A05, this.A03, this.A08, this.A09, this.A0A, this.A0C, null, this.A0F};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C22831AsP c22831AsP = (C22831AsP) super.makeShallowCopy();
        c22831AsP.A05 = AbstractC93754aD.A0R(c22831AsP.A05);
        return c22831AsP;
    }
}
