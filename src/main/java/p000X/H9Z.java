package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.acra.anr.processmonitor.detector.ProcessErrorMonitorANRDetector;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes7.dex */
public final class H9Z implements Runnable {
    public static final String __redex_internal_original_name = "MontageAdsCarouselOptInController$4";
    public final /* synthetic */ C35023GjG A00;

    public H9Z(C35023GjG c35023GjG) {
        this.A00 = c35023GjG;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        C35023GjG c35023GjG = this.A00;
        C34107G5o c34107G5o = c35023GjG.A08;
        c34107G5o.A0B = true;
        C34107G5o.A00(c34107G5o);
        JWD jwd = (JWD) c35023GjG.A05.get();
        Context context = c35023GjG.A00;
        I04 i04A01 = jwd.A01(context);
        i04A01.A0L(2132026974);
        i04A01.A03 = ProcessErrorMonitorANRDetector.START_DELAY_MS;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000f);
        ViewGroup.LayoutParams layoutParams = I04.A00(i04A01).getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        I04.A00(i04A01).setLayoutParams(marginLayoutParams);
        i04A01.A0L = new C34840GgH(c35023GjG, 1);
        i04A01.A0C(c35023GjG.A01);
    }
}
