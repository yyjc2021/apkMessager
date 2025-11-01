package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Omm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51211Omm {
    public final C40811JTm A00;
    public final C51258Ook A01 = new C51258Ook();
    public final Context A02;
    public final FbUserSession A03;

    public C51211Omm(FbUserSession fbUserSession, Context context) {
        this.A02 = context;
        this.A03 = fbUserSession;
        this.A00 = C18N.A1X(C4e7.A00(), 36320949287863286L) ? new C40811JTm(fbUserSession, context) : null;
    }
}
