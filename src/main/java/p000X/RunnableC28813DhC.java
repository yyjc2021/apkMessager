package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DhC, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28813DhC implements Runnable {
    public static final String __redex_internal_original_name = "NotificationPageAccountMessageReminderController$registerForUpdates$1$2";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C27642CzD A01;
    public final /* synthetic */ C26928Clr A02;

    public RunnableC28813DhC(FbUserSession fbUserSession, C27642CzD c27642CzD, C26928Clr c26928Clr) {
        this.A02 = c26928Clr;
        this.A01 = c27642CzD;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C26928Clr c26928Clr = this.A02;
        C40311pR.A0I(c26928Clr.A00, this.A01.A03(this.A00));
    }
}
