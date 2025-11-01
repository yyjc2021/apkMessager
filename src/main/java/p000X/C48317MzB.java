package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.MzB, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48317MzB {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ N3N A01;

    public C48317MzB(FbUserSession fbUserSession, N3N n3n) {
        this.A01 = n3n;
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(Throwable th) {
        Object obj = th;
        if (th == null) {
            obj = StrictModeDI.empty;
        }
        C18960nH.A0N("BaseConsentPromptLauncher", "Failed to fetch prompt: %s", obj);
        N3N n3n = this.A01;
        n3n.A0E = true;
        if (n3n.A00.isShowing()) {
            Context context = n3n.A01;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing() || activity.isDestroyed()) {
                    n3n.A01();
                } else {
                    n3n.A04.show();
                }
            }
        }
        n3n.A02();
    }
}
