package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;

@Deprecated
/* renamed from: X.6GE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6GE extends AbstractC63432tz {
    public static final C29T A08 = C29T.A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC34131dQ A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C6GG A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public U9Q A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    public C6GE() {
        super("MigXmaButton");
        this.A06 = false;
        this.A07 = true;
    }

    public static C6GF A05(C41681s6 c41681s6) {
        return new C6GF(c41681s6, new C6GE());
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        Drawable drawableA05;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A04;
        CharSequence charSequence = this.A05;
        EnumC34131dQ enumC34131dQ = this.A01;
        U9Q u9q = this.A03;
        boolean z = this.A07;
        C6GG c6gg = this.A02;
        boolean z2 = this.A06;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(migColorScheme, 2);
        C24750yX.A0G(charSequence, 3);
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        int iA00 = C0CS.A00(context, 10.0f);
        Drawable drawableA0A = (enumC34131dQ == null || u9q == null) ? null : ((C45761zk) C272118f.A01(16710)).A0A(enumC34131dQ, migColorScheme.CsG(u9q));
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA00;
        c94074alA05.A2V(C01882._name_removed__res_0x7f190015);
        c94074alA05.A2b(charSequence);
        C29T c29t = A08;
        c94074alA05.A2a(AbstractC49822Hj.A04(c29t));
        c94074alA05.A2d(false);
        c94074alA05.A2M(z);
        c94074alA05.A2W(!z ? migColorScheme.Ak8() : c6gg == C6GG.A03 ? migColorScheme.BOd() : migColorScheme.B7S());
        c94064ak.A0C = drawableA0A;
        c94074alA05.A2T(C5CC.A00(C0RG.A0N));
        c94064ak.A0O = u9q != null ? Integer.valueOf(migColorScheme.CsG(u9q)) : null;
        if (z) {
            drawableA05 = AbstractC50172Iv.A01((c6gg == null || c6gg.ordinal() != 1) ? EnumC44601xd.A0D : EnumC44601xd.A06, migColorScheme, iA00);
        } else {
            drawableA05 = AbstractC50172Iv.A05(iA00, migColorScheme.Ak6());
        }
        c94074alA05.A2X(drawableA05);
        c94074alA05.A2Z(AbstractC49822Hj.A03(c29t));
        if (z2) {
            c94064ak.A06 = ((AbstractC88894Cm) c94074alA05).A02.A01(36.0f);
            c94074alA05.A0M();
        }
        c94074alA05.A2P();
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A04, Boolean.valueOf(this.A06), this.A00, this.A03, this.A01, Boolean.valueOf(this.A07), this.A05};
    }
}
