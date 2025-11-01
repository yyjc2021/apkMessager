package p000X;

import android.widget.PopupWindow;

/* renamed from: X.TvB */
/* loaded from: classes11.dex */
public final class RunnableC59675TvB implements Runnable {
    public static final String __redex_internal_original_name = "ClickableToastCoordinator$1";
    public final /* synthetic */ C57336Sla A00;
    public final /* synthetic */ C58374TCa A01;

    public RunnableC59675TvB(C57336Sla c57336Sla, C58374TCa c58374TCa) {
        this.A01 = c58374TCa;
        this.A00 = c57336Sla;
    }

    @Override // java.lang.Runnable
    public void run() {
        C57336Sla c57336Sla = this.A00;
        PopupWindow popupWindow = c57336Sla.A06;
        if (popupWindow != null) {
            try {
                popupWindow.dismiss();
            } catch (IllegalArgumentException e) {
                C18960nH.A0H("ClickableToast", "Exception while trying to dismiss the popup window.", e);
            }
        }
        c57336Sla.A04.getViewTreeObserver().removeOnGlobalLayoutListener(c57336Sla.A05);
        c57336Sla.A06 = null;
    }
}
