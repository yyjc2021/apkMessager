package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;

/* renamed from: X.8uF */
/* loaded from: classes5.dex */
public final class C188288uF extends C1H4 {
    public final View.OnClickListener A00;
    public final C6J9 A01;
    public final C6IC A02;

    public C188288uF(View.OnClickListener onClickListener, C6J9 c6j9, C6IC c6ic) {
        this.A02 = c6ic;
        this.A01 = c6j9;
        this.A00 = onClickListener;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0F;
        C24750yX.A0G(c479229a, 0);
        Drawable drawable = (Drawable) C187658sI.A01(c479229a, this, new Object[0], 30);
        C2JG c2jgA00 = C2JB.A00(c479229a, C188418uS.A00);
        C24750yX.A0B(this.A01.A01);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        C2JI.A00(c479229a, new HU8(19, interfaceC90164IoA08, c2jgA00, this), new Object[]{C0Es.A00});
        C03R[] c03rArrA1R = AbstractC165647oU.A1R();
        C29Y c29y = C29X.A02;
        C49302Fg c49302FgA2N = null;
        C29X c29xA01 = C61692qy.A01(AbstractC165637oT.A0U(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A01, "android.widget.Button", 0)), AbstractC480029j.A08(c479229a, 2132035213), 0), C0RG.A1G, C187128rE.A00(this, c2jgA00, 43), 2);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C29X c29xA00 = C61682qx.A00(null, C0RG.A08, 0, AbstractC165627oS.A0B());
            boolean zA1X = C18N.A1X(interfaceC90164IoA08, 36320455363805571L);
            int i = C01903.video_item_background;
            if (zA1X) {
                i = C01903.video_item_with_circle_background;
            }
            Drawable drawableA07 = AbstractC480029j.A07(c2h4A0V, i);
            Integer num = C0RG.A00;
            C29X c29xA002 = C61682qx.A00(C61682qx.A00(C61692qy.A01(c29xA00, num, drawableA07, 2), num, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190027)), C0RG.A0C, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190027));
            C41681s6 c41681s62 = c2h4A0V.A00;
            c26tA0F = C2H5.A0F(c41681s62, AbstractC165627oS.A0V(c41681s62), c29xA002);
        } else {
            c26tA0F = null;
        }
        c2h4A0V.A00(c26tA0F);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
            C49312Fh c49312FhA05 = C49302Fg.A05(c2h4A0V.A00, 0);
            c49312FhA05.A0R();
            c49312FhA05.A2S(drawable);
            c49302FgA2N = c49312FhA05.A2N();
        }
        c2h4A0V.A00(c49302FgA2N);
        return new C2YA(C2H5.A0B(c41681s6, c2h4A0V, c29xA01), null, c03rArrA1R);
    }
}
