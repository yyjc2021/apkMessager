package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.ArL */
/* loaded from: classes6.dex */
public final class C22769ArL extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public U9Q A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC22771ArO A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A0D;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0E;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2IH A0F;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2I4 A0G;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A0H;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0I;
    public static final U9Q A0J = EnumC44601xd.A03;
    public static final U9Q A0K = C29V.A05;
    public static final EnumC94054aj A0M = EnumC94054aj.A02;
    public static final EnumC22771ArO A0L = EnumC22771ArO.A02;

    public C22769ArL() {
        super("MigBaseTintableFilledButton");
        this.A0C = A0L;
        this.A06 = A0J;
        this.A07 = A0K;
        this.A0I = true;
        this.A02 = Integer.MIN_VALUE;
        this.A0D = A0M;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iA00;
        FbUserSession fbUserSession = this.A05;
        CharSequence charSequence = this.A0H;
        U9Q u9q = this.A09;
        U9Q u9q2 = this.A0A;
        MigColorScheme migColorScheme = this.A0E;
        C2IH c2ih = this.A0F;
        C2I4 c2i4 = this.A0G;
        int i = this.A00;
        int i2 = this.A01;
        U9Q u9q3 = this.A06;
        U9Q u9q4 = this.A07;
        U9Q u9q5 = this.A0B;
        Drawable drawable = this.A03;
        int i3 = this.A02;
        U9Q u9q6 = this.A08;
        boolean z = this.A0I;
        EnumC94054aj enumC94054aj = this.A0D;
        View.OnClickListener onClickListener = this.A04;
        EnumC22771ArO enumC22771ArO = this.A0C;
        C18O.A1K(c41681s6, 0, fbUserSession);
        AbstractC22363AkO.A0u(3, u9q, u9q2, migColorScheme, c2ih);
        C24750yX.A0G(c2i4, 7);
        AbstractC165617oR.A1V(u9q3, 10, u9q4);
        C24750yX.A0G(enumC94054aj, 17);
        C24750yX.A0G(enumC22771ArO, 19);
        float f = i;
        int iA002 = C0CS.A00(C41681s6.A00(c41681s6), f);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = AbstractC22352AkD.A01(c94074alA05, f);
        c94074alA05.A2R(i2);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
        c94074alA05.A2b(charSequence);
        c94064ak.A0C = drawable;
        c94074alA05.A2T(i3);
        c94064ak.A0O = u9q6 == null ? null : Integer.valueOf(migColorScheme.CsG(u9q6));
        c94074alA05.A2Z(c2ih);
        c94074alA05.A2a(c2i4);
        c94074alA05.A2d(false);
        c94074alA05.A2M(z);
        c94064ak.A0H = enumC94054aj;
        c94064ak.A0E = onClickListener;
        c94074alA05.A2L(charSequence);
        if (!z || enumC94054aj == EnumC94054aj.A03) {
            if (enumC22771ArO.ordinal() != 0) {
                throw C18N.A16();
            }
            float f2 = iA002;
            if (enumC94054aj == EnumC94054aj.A02) {
                iA00 = migColorScheme.CsG(u9q3);
            } else {
                int iCsG = migColorScheme.CsG(u9q);
                int[] iArr = AbstractC50172Iv.A00;
                iA00 = C0DG.A00(iCsG, 0.4f);
            }
            c94074alA05.A2X(AbstractC50172Iv.A05(f2, iA00));
            c94074alA05.A2W(migColorScheme.CsG(u9q4));
            if (u9q5 != null) {
                u9q2 = u9q5;
            }
            c94064ak.A07 = migColorScheme.CsG(u9q2);
            c94074alA05.A2Q();
        } else {
            if (enumC22771ArO.ordinal() != 0) {
                throw C18N.A16();
            }
            c94074alA05.A2X(AbstractC50172Iv.A01(u9q, migColorScheme, iA002));
            c94074alA05.A2W(migColorScheme.CsG(u9q2));
        }
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0C, this.A0E, Integer.valueOf(this.A00), this.A06, this.A07, Boolean.valueOf(this.A0I), this.A05, this.A03, Integer.valueOf(this.A01), this.A08, Integer.valueOf(this.A02), this.A04, this.A09, this.A0A, this.A0B, this.A0D, this.A0H, this.A0F, this.A0G};
    }
}
