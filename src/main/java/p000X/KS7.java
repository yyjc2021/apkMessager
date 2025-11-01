package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;

/* loaded from: classes8.dex */
public final class KS7 implements Runnable {
    public static final String __redex_internal_original_name = "SwipeableSavedRepliesTrayCreationView$10$1";
    public final /* synthetic */ KDN A00;

    public KS7(KDN kdn) {
        this.A00 = kdn;
    }

    @Override // java.lang.Runnable
    public void run() {
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00.A00;
        C40852JVe c40852JVe = swipeableSavedRepliesTrayCreationView.A08;
        if (c40852JVe != null) {
            c40852JVe.A00(null, C0RG.A00);
        }
        swipeableSavedRepliesTrayCreationView.A0U();
    }
}
