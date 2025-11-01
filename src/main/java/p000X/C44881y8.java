package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1y8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C44881y8 {
    public final C44891y9 A00;

    public C44881y8(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C44891y9(context, fbUserSession, abstractC90674Kz);
    }
}
