package p000X;

import android.view.View;

/* loaded from: classes8.dex */
public final class KU0 implements Runnable {
    public static final String __redex_internal_original_name = "ActionMenuPresenter$OpenOverflowRunnable";
    public C37372Hov A00;
    public final /* synthetic */ K23 A01;

    public KU0(C37372Hov c37372Hov, K23 k23) {
        this.A01 = k23;
        this.A00 = c37372Hov;
    }

    @Override // java.lang.Runnable
    public void run() {
        InterfaceC44405Kw9 interfaceC44405Kw9;
        K23 k23 = this.A01;
        K2O k2o = k23.A05;
        if (k2o != null && (interfaceC44405Kw9 = k2o.A03) != null) {
            interfaceC44405Kw9.CEs(k2o);
        }
        View view = (View) k23.A07;
        if (view != null && view.getWindowToken() != null) {
            C37372Hov c37372Hov = this.A00;
            if (c37372Hov.A03()) {
                k23.A0C = c37372Hov;
            }
        }
        k23.A0A = null;
    }
}
