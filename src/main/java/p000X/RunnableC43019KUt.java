package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;

/* renamed from: X.KUt */
/* loaded from: classes8.dex */
public final class RunnableC43019KUt implements Runnable {
    public static final String __redex_internal_original_name = "SwipeableSavedRepliesTrayCreationView$10$2";
    public final /* synthetic */ KDN A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC43019KUt(KDN kdn, Throwable th) {
        this.A00 = kdn;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00.A00;
        swipeableSavedRepliesTrayCreationView.A0U();
        swipeableSavedRepliesTrayCreationView.A0W(this.A01);
    }
}
