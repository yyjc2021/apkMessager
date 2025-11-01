package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.HashMap;

/* renamed from: X.L9r, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44877L9r {
    public int A00;
    public int A01;
    public final FbUserSession A02;

    public C44877L9r(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        C19510oB.A04(new C49297Nlc(this, 1), false);
    }

    public final String A00() {
        if (C18N.A1X(C1CO.A03(), 72339863583788258L)) {
            return AbstractC44811L6q.A0j(A01());
        }
        return null;
    }

    public final HashMap A01() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("APP_FOREGROUNDED", C18N.A0l(this.A01));
        mapA0w.put("APP_BACKGROUNDED", C18N.A0l(this.A00));
        return mapA0w;
    }
}
