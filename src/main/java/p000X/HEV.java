package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HEV implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEBubbleAndCloseCutoverBubble$1$onSuccess$1";
    public final /* synthetic */ Uri A00;
    public final /* synthetic */ Bundle A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C34234GDz A03;

    public HEV(Uri uri, Bundle bundle, FbUserSession fbUserSession, C34234GDz c34234GDz) {
        this.A03 = c34234GDz;
        this.A00 = uri;
        this.A02 = fbUserSession;
        this.A01 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A03.A01(C34234GDz.A00(this.A00, null), this.A01);
    }
}
