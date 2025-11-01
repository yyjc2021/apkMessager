package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.1qa */
/* loaded from: classes2.dex */
public final class C40911qa {
    public final FbUserSession A00;
    public final C40921qb A01;
    public final Set A02;
    public final Set A03;

    public C40911qa(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        HashSet hashSet = new HashSet();
        this.A03 = hashSet;
        HashSet hashSet2 = new HashSet();
        this.A02 = hashSet2;
        C40921qb c40921qb = (C40921qb) C272118f.A01(67338);
        this.A01 = c40921qb;
        MessagingPerformanceLogger messagingPerformanceLogger = c40921qb.A0H;
        messagingPerformanceLogger.A06 = hashSet;
        messagingPerformanceLogger.A05 = hashSet2;
    }
}
