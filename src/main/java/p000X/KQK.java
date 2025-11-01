package p000X;

import android.view.Window;

/* loaded from: classes8.dex */
public final class KQK implements Runnable {
    public static final String __redex_internal_original_name = "ToolbarActionBar$1";
    public final /* synthetic */ C37354Hoc A00;

    public KQK(C37354Hoc c37354Hoc) {
        this.A00 = c37354Hoc;
    }

    @Override // java.lang.Runnable
    public void run() {
        C37354Hoc c37354Hoc = this.A00;
        K2O k2oA00 = C37354Hoc.A00(c37354Hoc);
        K2O k2o = null;
        if (k2oA00 != null) {
            k2o = k2oA00;
            k2oA00.A07();
        }
        try {
            k2oA00.clear();
            Window.Callback callback = c37354Hoc.A00;
            if (!callback.onCreatePanelMenu(0, k2oA00) || !callback.onPreparePanel(0, null, k2oA00)) {
                k2oA00.clear();
            }
        } finally {
            if (k2o != null) {
                k2o.A06();
            }
        }
    }
}
