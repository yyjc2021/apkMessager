package p000X;

import android.content.ComponentName;

/* loaded from: classes11.dex */
public final class TvO implements Runnable {
    public static final String __redex_internal_original_name = "zzax";
    public final /* synthetic */ ComponentName A00;
    public final /* synthetic */ TWY A01;

    public TvO(ComponentName componentName, TWY twy) {
        this.A01 = twy;
        this.A00 = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56682SRl c56682SRl = this.A01.A02;
        ComponentName componentName = this.A00;
        C58400TDc.A00();
        if (c56682SRl.A02 != null) {
            c56682SRl.A02 = null;
            c56682SRl.A0H("Disconnected from device AnalyticsService", componentName);
            C56675SRe c56675SRe = ((TVA) c56682SRl).A00.A06;
            TRs.A01(c56675SRe);
            c56675SRe.A0N();
            C58400TDc.A00();
            C56685SRo c56685SRo = c56675SRe.A00;
            C58400TDc.A00();
            c56685SRo.A0N();
            TVA.A0F(c56685SRo, AbstractC44809L6o.A00(36), 2);
        }
    }
}
