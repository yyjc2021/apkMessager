package p000X;

import android.app.PendingIntent;
import com.facebook.common.keyguard.KeyguardPendingIntentActivity;

/* renamed from: X.O7g, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC49986O7g implements Runnable {
    public static final String __redex_internal_original_name = "KeyguardPendingIntentActivity$3";
    public final /* synthetic */ KeyguardPendingIntentActivity A00;

    public RunnableC49986O7g(KeyguardPendingIntentActivity keyguardPendingIntentActivity) {
        this.A00 = keyguardPendingIntentActivity;
    }

    @Override // java.lang.Runnable
    public void run() throws PendingIntent.CanceledException {
        KeyguardPendingIntentActivity keyguardPendingIntentActivity = this.A00;
        PendingIntent pendingIntent = keyguardPendingIntentActivity.A00;
        if (pendingIntent != null) {
            try {
                keyguardPendingIntentActivity.A00 = null;
                pendingIntent.send();
            } catch (PendingIntent.CanceledException unused) {
                C35291fi c35291fiA09 = AbstractC44810L6p.A09(keyguardPendingIntentActivity.A04);
                if (LNQ.A00 == null) {
                    synchronized (LNQ.class) {
                        if (LNQ.A00 == null) {
                            LNQ.A00 = new LNQ(c35291fiA09);
                        }
                    }
                }
                AbstractC62122ri abstractC62122riA0G = ECF.A0G(LNQ.A00, "keyguard_pi_cancelled");
                if (abstractC62122riA0G.A0C()) {
                    abstractC62122riA0G.A03();
                }
            }
        }
        keyguardPendingIntentActivity.A01.postDelayed(new RunnableC49985O7f(this), 700L);
    }
}
