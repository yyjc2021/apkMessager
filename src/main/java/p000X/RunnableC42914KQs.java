package p000X;

import com.facebook.dialtone.switcher.DialtoneManualSwitcher;

/* renamed from: X.KQs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC42914KQs implements Runnable {
    public static final String __redex_internal_original_name = "DialtoneManualSwitcher$15";
    public final /* synthetic */ DialtoneManualSwitcher A00;

    public RunnableC42914KQs(DialtoneManualSwitcher dialtoneManualSwitcher) {
        this.A00 = dialtoneManualSwitcher;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A0E.setClickable(true);
    }
}
