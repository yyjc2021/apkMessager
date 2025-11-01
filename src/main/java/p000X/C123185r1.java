package p000X;

import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5r1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123185r1 {
    public final C123195r2 A00;

    @NeverInline
    public C123185r1(FbUserSession fbUserSession, C81123pj c81123pj, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        this.A00 = new C123195r2(fbUserSession, c81123pj);
    }
}
