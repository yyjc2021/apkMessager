package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.3D8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3D8 {
    public static final FbUserSession A00(Bundle bundle) {
        String string = bundle.getString("fb_user_session_key");
        if (string == null) {
            return null;
        }
        return (FbUserSession) ((AnonymousClass473) ((C19p) C272118f.A01(66011)).A02.A00(string));
    }
}
