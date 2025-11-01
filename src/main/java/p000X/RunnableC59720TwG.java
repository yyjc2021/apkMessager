package p000X;

import android.app.Activity;
import android.view.View;
import android.view.WindowManager;

/* renamed from: X.TwG */
/* loaded from: classes11.dex */
public final class RunnableC59720TwG implements Runnable {
    public static final String __redex_internal_original_name = "ClickableToast$4";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ View A02;
    public final /* synthetic */ C57336Sla A03;

    public RunnableC59720TwG(View view, C57336Sla c57336Sla, int i, int i2) {
        this.A03 = c57336Sla;
        this.A02 = view;
        this.A00 = i;
        this.A01 = i2;
    }

    @Override // java.lang.Runnable
    public void run() {
        Activity activity;
        C57336Sla c57336Sla = this.A03;
        if (c57336Sla.A06 == null || (activity = (Activity) AnonymousClass039.A00(c57336Sla.A04.getContext(), Activity.class)) == null || activity.isFinishing()) {
            return;
        }
        try {
            c57336Sla.A06.showAtLocation(this.A02, this.A00, 0, this.A01);
        } catch (WindowManager.BadTokenException e) {
            c57336Sla.A07.softReport("ClickableToast", "Can't show toast, bad token.", e);
        }
    }
}
