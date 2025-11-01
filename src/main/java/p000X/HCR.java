package p000X;

import android.view.View;

/* loaded from: classes7.dex */
public final class HCR implements Runnable {
    public static final String __redex_internal_original_name = "IGCrossPostFromSelfPOGFragment$hideCustomToast$1";
    public final /* synthetic */ View A00;
    public final /* synthetic */ F1Z A01;

    public HCR(View view, F1Z f1z) {
        this.A00 = view;
        this.A01 = f1z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.setVisibility(8);
        FhG fhG = ((EW8) this.A01).A03;
        if (fhG != null) {
            fhG.A03();
        }
    }
}
