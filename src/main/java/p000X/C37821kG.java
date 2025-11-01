package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.1kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37821kG {
    public final C37831kH A00;

    public C37821kG(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("Observers")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C37831kH(fbUserSession, context);
    }
}
