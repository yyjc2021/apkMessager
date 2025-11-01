package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.71z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1512771z {
    public final C131596Hk A00;
    public final FbUserSession A01;

    public C1512771z(FbUserSession fbUserSession, Context context) {
        this.A01 = fbUserSession;
        C131606Hl c131606Hl = new C131606Hl(context);
        c131606Hl.A00 = -1;
        c131606Hl.A01 = -1;
        this.A00 = new C131596Hk(context, c131606Hl, false);
    }
}
