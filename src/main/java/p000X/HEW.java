package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class HEW implements Runnable {
    public static final String __redex_internal_original_name = "ThreadCutoverViewOpenHelper$openE2EEThreadAndCloseOpenCutoverThread$1$onSuccess$1";
    public final /* synthetic */ Bundle A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C34234GDz A02;
    public final /* synthetic */ C03G A03;

    public HEW(Bundle bundle, FbUserSession fbUserSession, C34234GDz c34234GDz, C03G c03g) {
        this.A02 = c34234GDz;
        this.A03 = c03g;
        this.A01 = fbUserSession;
        this.A00 = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A02.A01(C34234GDz.A00((Uri) this.A03.element, null), this.A00);
    }
}
