package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;

/* renamed from: X.KXw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43100KXw implements Runnable {
    public static final String __redex_internal_original_name = "MontageFbStoriesEditorLauncherImpl$onMontageVideoCapture$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Uri A01;
    public final /* synthetic */ MontageFbStoriesEditorLauncherImpl A02;
    public final /* synthetic */ String A03;

    public RunnableC43100KXw(Context context, Uri uri, MontageFbStoriesEditorLauncherImpl montageFbStoriesEditorLauncherImpl, String str) {
        this.A02 = montageFbStoriesEditorLauncherImpl;
        this.A01 = uri;
        this.A00 = context;
        this.A03 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        HQw hQw = (HQw) AbstractC272018e.A05(196684);
        FbUserSession fbUserSession = this.A02.A00;
        hQw.BdE(this.A00, this.A01, fbUserSession, this.A03);
    }
}
