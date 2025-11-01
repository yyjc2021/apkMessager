package p000X;

import android.app.Activity;
import com.facebook.dialtone.carrierinsights.CarrierInsightsDialog;

/* loaded from: classes8.dex */
public final class KXM implements Runnable {
    public static final String __redex_internal_original_name = "CarrierInsightsDialog$showCarrierInsightsDialog$1";
    public final /* synthetic */ Activity A00;
    public final /* synthetic */ CarrierInsightsDialog A01;
    public final /* synthetic */ L0J A02;
    public final /* synthetic */ Integer A03;

    public KXM(Activity activity, CarrierInsightsDialog carrierInsightsDialog, L0J l0j, Integer num) {
        this.A01 = carrierInsightsDialog;
        this.A00 = activity;
        this.A03 = num;
        this.A02 = l0j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ((C42024Ju1) C273418w.A0D(this.A01.A06)).A08(this.A00, this.A02, null, null, C3DH.A00(this.A03));
    }
}
