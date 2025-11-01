package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.plugins.inboxperf.perflogging.PresencePerfLoggingImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1YI, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1YI {
    public PresencePerfLoggingImplementation A00;
    public Object A01;
    public final Context A03;
    public final FbUserSession A04;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A02 = C1YE.A01;

    public C1YI(FbUserSession fbUserSession, Context context) {
        this.A03 = context;
        this.A04 = fbUserSession;
    }

    public static boolean A00(C1YI c1yi) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c1yi.A01 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c1yi.A02;
            c1ye.A02("messaging.presence.inboxperf.perflogging.PresencePerfLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c1yi.A05.BZU("com.facebook.messaging.presence.plugins.inboxperf.PresenceInboxperfKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C21E.A00 != i || (bool = C21E.A01) == null) ? C21E.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c1yi.A00 = new PresencePerfLoggingImplementation(c1yi.A04);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c1yi.A01 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c1yi.A01 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c1yi.A01 != C1Y5.A03;
    }
}
