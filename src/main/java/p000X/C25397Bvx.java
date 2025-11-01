package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.Bvx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25397Bvx extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public View.OnClickListener A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public CharSequence A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25397Bvx() {
        super("MigAccelerator");
        this.A06 = true;
    }

    public static C24054BZb A05(C41681s6 c41681s6) {
        C25397Bvx c25397Bvx = new C25397Bvx();
        C24054BZb c24054BZb = new C24054BZb(c25397Bvx, c41681s6, 0, 0);
        c24054BZb.A03 = new String[]{"colorScheme", "fbUserSession", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c24054BZb.A02 = bitSetA1D;
        c24054BZb.A01 = c25397Bvx;
        c24054BZb.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24054BZb;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int iAk8;
        FbUserSession fbUserSession = this.A02;
        CharSequence charSequence = this.A05;
        MigColorScheme migColorScheme = this.A03;
        boolean z = this.A06;
        Drawable drawable = this.A00;
        CharSequence charSequence2 = this.A04;
        View.OnClickListener onClickListener = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18Q.A0W(fbUserSession, charSequence, migColorScheme);
        int iA00 = C0CS.A00(C41681s6.A00(c41681s6), 18.0f);
        C94074al c94074alA05 = C94064ak.A05(c41681s6);
        c94074alA05.A2Y(fbUserSession);
        if (charSequence2 == null || charSequence2.length() == 0) {
            charSequence2 = charSequence;
        }
        c94074alA05.A2L(charSequence2);
        C94064ak c94064ak = c94074alA05.A01;
        c94064ak.A00 = iA00;
        c94074alA05.A2R(36.0f);
        AbstractC22355AkG.A1R(c94074alA05, EnumC45451zD.A03);
        c94074alA05.A2b(charSequence);
        AbstractC22356AkH.A1G(c94074alA05, C2IH.A07);
        c94074alA05.A2d(false);
        c94064ak.A0C = drawable;
        c94074alA05.A2T(24.0f);
        c94064ak.A01 = C01882._name_removed__res_0x7f190008;
        c94074alA05.A2M(z);
        c94064ak.A0E = onClickListener;
        float f = iA00;
        if (z) {
            iAk8 = AbstractC22362AkN.A02(c94074alA05, migColorScheme, f);
        } else {
            c94074alA05.A2X(AbstractC50172Iv.A05(f, migColorScheme.Ak6()));
            iAk8 = migColorScheme.Ak8();
        }
        c94074alA05.A2W(iAk8);
        return c94074alA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A03, this.A04, Boolean.valueOf(this.A06), this.A02, this.A00, this.A05};
    }
}
