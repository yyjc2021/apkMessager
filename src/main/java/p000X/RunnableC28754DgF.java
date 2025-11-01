package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.DgF, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28754DgF implements Runnable {
    public static final String __redex_internal_original_name = "CommunityMessagingAdminOnboardingFragment$onViewCreated$startChattingClickListener$1$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ C23322B3r A01;

    public RunnableC28754DgF(Uri uri, C23322B3r c23322B3r) {
        this.A01 = c23322B3r;
        this.A00 = uri;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23322B3r c23322B3r = this.A01;
        C32936FfS c32936FfS = (C32936FfS) c23322B3r.A02.get();
        if (c32936FfS != null) {
            FbUserSession fbUserSession = c23322B3r.A00;
            if (fbUserSession == null) {
                C18N.A1A();
                throw C0RU.createAndThrow();
            }
            c32936FfS.A00(this.A00, fbUserSession);
        }
    }
}
