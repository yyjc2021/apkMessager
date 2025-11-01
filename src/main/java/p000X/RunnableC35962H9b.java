package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.H9b */
/* loaded from: classes7.dex */
public final class RunnableC35962H9b implements Runnable {
    public static final String __redex_internal_original_name = "MontageViewerAdsLongVideoOptInController$4";
    public final /* synthetic */ C35024GjH A00;

    public RunnableC35962H9b(C35024GjH c35024GjH) {
        this.A00 = c35024GjH;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        C35024GjH c35024GjH = this.A00;
        C34107G5o c34107G5o = c35024GjH.A07;
        c34107G5o.A0B = true;
        C34107G5o.A00(c34107G5o);
        JWD jwd = (JWD) c35024GjH.A04.get();
        Context context = c35024GjH.A00;
        I04 i04A01 = jwd.A01(context);
        i04A01.A0L(2132026977);
        C1C7.A02(context, c35024GjH.A02, 163997);
        i04A01.A03 = C18N.A08(C1CO.A08(), 36593306046760376L);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190015);
        ViewGroup.LayoutParams layoutParams = I04.A00(i04A01).getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        I04.A00(i04A01).setLayoutParams(marginLayoutParams);
        i04A01.A0L = new C34840GgH(c35024GjH, 2);
        i04A01.A0C(c35024GjH.A01);
        c35024GjH.A0A = true;
    }
}
