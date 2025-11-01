package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205259oZ {
    public final C207849tf A00;

    public C205259oZ(Context context, FbUserSession fbUserSession, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C207849tf c207849tf = new C207849tf();
        c207849tf.A02 = C1Y9.A02;
        c207849tf.A03 = C1YE.A01;
        c207849tf.A00 = context;
        c207849tf.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c207849tf;
    }
}
