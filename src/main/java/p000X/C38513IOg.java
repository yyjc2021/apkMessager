package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01914;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.IOg */
/* loaded from: classes8.dex */
public final class C38513IOg extends C1H4 {
    public static final List A02;
    public static final String[] A03;
    public int A00;
    public int A01;

    static {
        List listA1H = AbstractC16250gj.A1H(Integer.valueOf(C01914.airbender_nux_assets_instant_avatar_nux_1), Integer.valueOf(C01914.airbender_nux_assets_instant_avatar_nux_2), Integer.valueOf(C01914.airbender_nux_assets_instant_avatar_nux_3), Integer.valueOf(C01914.airbender_nux_assets_instant_avatar_nux_4));
        A02 = listA1H;
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1H);
        int i = 0;
        for (Object obj : listA1H) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            AbstractC22352AkD.A1P(obj);
            arrayListA1R.add(AbstractC10760Rg.A0V("image_transition_key_", i));
            i = i2;
        }
        A03 = (String[]) arrayListA1R.toArray(new String[0]);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C43475Kg4.A00);
        C2S0 c2s0 = new C2S0(new AccelerateDecelerateInterpolator(), MapboxConstants.ANIMATION_DURATION);
        String[] strArr = A03;
        C51932Rw c51932RwA01 = AbstractC51872Rq.A01(AbstractC51872Rq.A04, (String[]) Arrays.copyOf(strArr, strArr.length));
        c51932RwA01.A03(C2IU.A03);
        c51932RwA01.A01(0.4f);
        c51932RwA01.A02(0.4f);
        c51932RwA01.A02 = c2s0;
        AbstractC22352AkD.A1L(c51932RwA01);
        c51932RwA01.A01(0.0f);
        c51932RwA01.A02(0.0f);
        c51932RwA01.A02 = c2s0;
        C2S1.A00(c479229a, c51932RwA01);
        C2JI.A00(c479229a, new C50888OgQ(c2jgA00, 22), new Object[]{c2jgA00.A00()});
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        Context context = c41681s62.A0C;
        int[] iArr = {AbstractC22353AkE.A03(context, EnumC41571rt.A0A), c2h4A0V.BAl().A03(C01872._name_removed__res_0x7f18027b)};
        GradientDrawable gradientDrawableA09 = AbstractC22355AkG.A09(1);
        gradientDrawableA09.setGradientType(0);
        gradientDrawableA09.setOrientation(GradientDrawable.Orientation.BR_TL);
        gradientDrawableA09.setColors(iArr);
        int iA05 = (int) (this.A01 * AbstractC36438HSt.A05(context));
        gradientDrawableA09.setSize(iA05, iA05);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(gradientDrawableA09, c41681s62, 0);
        c49312FhA0g.A0R();
        c49312FhA0g.A0w(this.A00);
        c49312FhA0g.A0G();
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA0g);
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s62, 0);
        c49312FhA05.A0Y(0.0f);
        c49312FhA05.A0Z(0.0f);
        float f = this.A01;
        c49312FhA05.A0p(f);
        c49312FhA05.A0a(f);
        c49312FhA05.A2R(AbstractC93754aD.A06(A02, AbstractC165627oS.A08(c2jgA00)));
        c49312FhA05.A0w(this.A00);
        c49312FhA05.A2C(AbstractC10760Rg.A0V("image_transition_key_", AbstractC165627oS.A08(c2jgA00)));
        AbstractC165607oQ.A1Q(c2h4A0V, c49312FhA05);
        return C2H5.A0T(c41681s6, c2h4A0V);
    }
}
