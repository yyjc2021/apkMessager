package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public final class KDN implements U9Z {

    /* renamed from: $t */
    public final int f2394$t;
    public final Object A00;
    public final Object A01;

    public KDN(FbUserSession fbUserSession, SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView, int i) {
        this.f2394$t = i;
        this.A00 = swipeableSavedRepliesTrayCreationView;
        this.A01 = fbUserSession;
    }

    @Override // p000X.U9Z
    public void onFailure(Throwable th) {
        C18N.A14(((SwipeableSavedRepliesTrayCreationView) this.A00).A07).execute(this.f2394$t != 0 ? new RunnableC43020KUu(this, th) : new RunnableC43019KUt(this, th));
    }

    @Override // p000X.U9Z
    public void onSuccess() {
        Executor executorA14;
        Runnable ks7;
        int i = this.f2394$t;
        SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
        if (i != 0) {
            executorA14 = C18N.A14(swipeableSavedRepliesTrayCreationView.A07);
            ks7 = new KS8(this);
        } else {
            if (swipeableSavedRepliesTrayCreationView.A08 == null) {
                return;
            }
            executorA14 = C18N.A14(swipeableSavedRepliesTrayCreationView.A07);
            ks7 = new KS7(this);
        }
        executorA14.execute(ks7);
    }
}
