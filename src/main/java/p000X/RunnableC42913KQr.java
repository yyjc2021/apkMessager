package p000X;

import com.facebook.dialtone.switcher.DialtoneManualSwitcher;

/* renamed from: X.KQr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42913KQr implements Runnable {
    public static final String __redex_internal_original_name = "DialtoneManualSwitcher$14";
    public final /* synthetic */ DialtoneManualSwitcher A00;

    public RunnableC42913KQr(DialtoneManualSwitcher dialtoneManualSwitcher) {
        this.A00 = dialtoneManualSwitcher;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A0J.setClickable(true);
    }
}
