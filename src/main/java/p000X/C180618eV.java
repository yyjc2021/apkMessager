package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;

/* renamed from: X.8eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180618eV {
    public final C180628eW A00;

    public C180618eV(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadViewSurfaceOptions threadViewSurfaceOptions, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C180628eW(context, fbUserSession, threadKey, threadViewSurfaceOptions);
    }
}
