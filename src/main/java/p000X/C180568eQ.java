package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.surfaceoptions.model.ThreadViewSurfaceOptions;

/* renamed from: X.8eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C180568eQ {
    public final C180578eR A00;

    public C180568eQ(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C180548eO c180548eO, InterfaceC165037nE interfaceC165037nE, ThreadViewSurfaceOptions threadViewSurfaceOptions, String str, String str2) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C180578eR(context, fbUserSession, abstractC90674Kz, threadKey, c180548eO, interfaceC165037nE, threadViewSurfaceOptions, str2);
    }
}
