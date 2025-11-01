package p000X;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.Ba5, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24084Ba5 extends C1H4 {
    public C0WF A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        MontageBackgroundColor montageBackgroundColor = (MontageBackgroundColor) AbstractC51082Nu.A00(c479229a, this.A00);
        C41681s6 c41681s6 = c479229a.A06;
        Resources resourcesA09 = AbstractC165607oQ.A09(c41681s6);
        resourcesA09.getDisplayMetrics();
        int i = resourcesA09.getDisplayMetrics().heightPixels;
        int i2 = resourcesA09.getDisplayMetrics().widthPixels;
        int i3 = (i2 * 16) / 9;
        if (i3 > i) {
            i2 = (i * 9) / 16;
        } else {
            i = i3;
        }
        C29Y c29y = C29X.A02;
        C29X c29xA00 = C61682qx.A00(AbstractC22361AkM.A0Q(C0RG.A00, 0, i2 | 9221401712017801216L), C0RG.A0C, 0, 9221401712017801216L | i);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s62);
        c22594AoDA05.A1J(i2);
        c22594AoDA05.A19(i);
        c22594AoDA05.A2P();
        c22594AoDA05.A2V(C01882._name_removed__res_0x7f19000a);
        c22594AoDA05.A2S(-16777216);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        C24750yX.A0G(montageBackgroundColor, 0);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TL_BR, montageBackgroundColor.A01);
        gradientDrawable.setShape(0);
        c49312FhA05.A2S(gradientDrawable);
        return AbstractC165607oQ.A0Z(C22594AoD.A06(c22594AoDA05, c49312FhA05.A2N()), c41681s6, c2h4A0V, c29xA00);
    }
}
