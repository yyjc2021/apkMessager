package p000X;

import android.telephony.SubscriptionManager;

/* renamed from: X.3ic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC77383ic implements Runnable {
    public static final String __redex_internal_original_name = "CellDiagnostics$3";
    public final /* synthetic */ C56982gs A00;

    public RunnableC77383ic(C56982gs c56982gs) {
        this.A00 = c56982gs;
    }

    @Override // java.lang.Runnable
    public void run() {
        C56982gs c56982gs = this.A00;
        SubscriptionManager subscriptionManager = c56982gs.A02;
        if (subscriptionManager != null) {
            SubscriptionManager.OnSubscriptionsChangedListener onSubscriptionsChangedListener = new SubscriptionManager.OnSubscriptionsChangedListener() { // from class: X.3id
                @Override // android.telephony.SubscriptionManager.OnSubscriptionsChangedListener
                public void onSubscriptionsChanged() {
                    C56982gs.A0M(this.A00.A00);
                }
            };
            c56982gs.A01 = onSubscriptionsChangedListener;
            subscriptionManager.addOnSubscriptionsChangedListener(onSubscriptionsChangedListener);
        }
    }
}
