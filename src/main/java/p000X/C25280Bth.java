package p000X;

import android.content.res.ColorStateList;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Bth, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25280Bth extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C5BW A00;

    public C25280Bth() {
        super("TextInputAccessoryLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C5BW c5bw = this.A00;
        C18O.A1K(c41681s6, 0, c5bw);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A2Q(c5bw.A00);
        MigColorScheme migColorScheme = c5bw.A04;
        c169057vIA05.A2S(ColorStateList.valueOf(migColorScheme.BCT()));
        c169057vIA05.A2W(c5bw.A02);
        c169057vIA05.A01.A04 = 4096;
        c169057vIA05.A15(0);
        C29T c29t = c5bw.A03;
        c169057vIA05.A2P(AbstractC165607oQ.A03(c29t));
        c169057vIA05.A01.A0C = AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c41681s6));
        c169057vIA05.A2T(ColorStateList.valueOf(migColorScheme.BCT()));
        c169057vIA05.A01.A01 = 8388613;
        c169057vIA05.A1K(c5bw.A01);
        C169037vG c169037vGA2O = c169057vIA05.A2O();
        C24750yX.A0C(c169037vGA2O);
        return c169037vGA2O;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00};
    }
}
