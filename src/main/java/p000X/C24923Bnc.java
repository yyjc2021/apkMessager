package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.Bnc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24923Bnc extends C1H4 {
    public final Uri A00;
    public final FbUserSession A01;
    public final C29X A02;

    public C24923Bnc(Uri uri, FbUserSession fbUserSession, C29X c29x) {
        this.A01 = fbUserSession;
        this.A02 = c29x;
        this.A00 = uri;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        return new C5LK(null, this.A00, this.A02, null, null, "single_animated_reaction", "single_animated_reaction", 1.0f, -1, true);
    }
}
