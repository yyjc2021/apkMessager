package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.5Wn */
/* loaded from: classes4.dex */
public final class C114025Wn extends AbstractC63432tz {
    public static final C29T A0B = C29T.A03;
    public static final EnumC112645Ps A0C = EnumC112645Ps.A03;
    public static final EnumC94054aj A0D = EnumC94054aj.A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC112645Ps A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC94054aj A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C114025Wn() {
        super("MigFilledTertiaryButton");
        this.A04 = A0C;
        this.A09 = true;
        this.A00 = Integer.MIN_VALUE;
        this.A05 = A0D;
    }

    @NeverInline
    public static final Drawable A05(MigColorScheme migColorScheme, float f) {
        EnumC41021qm enumC41021qm = EnumC41021qm.A0C;
        EnumC44601xd enumC44601xd = EnumC44601xd.A09;
        ABH abh = new ABH();
        abh.A01 = enumC41021qm;
        abh.A00 = enumC44601xd;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC50172Iv.A01(abh, migColorScheme, f);
    }

    public static C114035Wo A06(C41681s6 c41681s6) {
        return new C114035Wo(c41681s6, new C114025Wn());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iA00;
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A08;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A09;
        EnumC34131dQ enumC34131dQ = this.A03;
        EnumC112645Ps enumC112645Ps = this.A04;
        EnumC94054aj enumC94054aj = this.A05;
        View.OnClickListener onClickListener = this.A01;
        boolean z2 = this.A0A;
        int i = this.A00;
        CharSequence charSequence2 = this.A07;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 3);
        C24750yX.A0G(enumC112645Ps, 6);
        C24750yX.A0G(enumC94054aj, 7);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA002 = C0CS.A00(context, 16.0f);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA002;
        c94074alA05.A2V(C01882._name_removed__res_0x7f19000b);
        c94074alA05.A2S(EnumC45451zD.A03.A00());
        c94074alA05.A2b(charSequence);
        C29T c29t = A0B;
        c94074alA05.A2Z(AbstractC49822Hj.A03(c29t));
        c94074alA05.A2a(AbstractC49822Hj.A04(c29t));
        c94074alA05.A2d(false);
        c94064ak.A0C = enumC34131dQ != null ? AbstractC93754aD.A0O().A0A(enumC34131dQ, migColorScheme.B7P()) : null;
        c94074alA05.A2T(12.0f);
        c94064ak.A0H = enumC94054aj;
        c94074alA05.A2M(z);
        c94064ak.A0E = onClickListener;
        if (i != Integer.MIN_VALUE) {
            c94064ak.A06 = ((AbstractC88894Cm) c94074alA05).A02.A01(i);
        }
        if (!z || enumC94054aj == EnumC94054aj.A03) {
            float f = iA002;
            if (enumC94054aj == EnumC94054aj.A02) {
                iA00 = migColorScheme.Ak6();
            } else {
                int iBCJ = migColorScheme.BCJ();
                int[] iArr = AbstractC50172Iv.A00;
                iA00 = C0DG.A00(iBCJ, 0.4f);
            }
            c94074alA05.A2X(AbstractC50172Iv.A05(f, iA00));
            c94074alA05.A2W(migColorScheme.Ak8());
            c94064ak.A07 = migColorScheme.B7P();
            c94074alA05.A2Q();
        } else {
            float f2 = iA002;
            c94074alA05.A2X(AbstractC50172Iv.A01(EnumC44601xd.A09, migColorScheme, f2));
            c94074alA05.A2W(enumC112645Ps == EnumC112645Ps.A03 ? migColorScheme.B7S() : migColorScheme.Amk());
            if (z2) {
                c94074alA05.A2X(A05(migColorScheme, f2));
                c94074alA05.A2W(migColorScheme.BOd());
            }
        }
        if (charSequence2 != null && charSequence2.length() != 0) {
            charSequence = charSequence2;
        }
        c94074alA05.A2L(charSequence);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A01, this.A06, this.A07, Boolean.valueOf(this.A09), this.A02, this.A03, Boolean.valueOf(this.A0A), Integer.valueOf(this.A00), this.A05, this.A08};
    }
}
