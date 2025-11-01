package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.648, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass648 {
    public int A00;
    public boolean A01;
    public final Map A02;
    public final FbUserSession A03;

    public AnonymousClass648(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A03 = fbUserSession;
        this.A02 = new ConcurrentHashMap();
    }
}
