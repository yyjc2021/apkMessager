package p000X;

import android.os.Bundle;
import com.facebook.quicksilver.webviewservice.QuicksilverWebviewService;

/* renamed from: X.O8v, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50027O8v implements Runnable {
    public static final String __redex_internal_original_name = "QuicksilverServiceMessageHandler$onQuitGame$1";
    public final /* synthetic */ LID A00;

    public RunnableC50027O8v(LID lid) {
        this.A00 = lid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LID lid = this.A00;
        if (lid.A0M != null) {
            Bundle bundleA0G = C18N.A0G();
            QuicksilverWebviewService quicksilverWebviewService = lid.A0M;
            if (quicksilverWebviewService != null) {
                quicksilverWebviewService.A0B(bundleA0G, MJD.A0G);
            }
        }
    }
}
