package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.followup.plugins.threadlistobserver.followup.InboxFollowupImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.logging.inbox.BusinessInboxThreadListLoggingImplementation;
import com.facebook.messaging.threadcapabilities.graphql.plugins.inbox.ThreadCapabilitiesGraphQLInboxImplementation;
import com.facebook.messaging.threadcapabilities.msys.plugins.inbox.ThreadCapabilitiesMsysInboxImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.1kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C37831kH {
    public InboxFollowupImplementation A00;
    public BusinessInboxThreadListLoggingImplementation A01;
    public ThreadCapabilitiesGraphQLInboxImplementation A02;
    public ThreadCapabilitiesMsysInboxImplementation A03;
    public Object A04;
    public Object A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final C4H2 A0B = C1Y9.A02;
    public final C1YE A0C = C1YE.A01;

    public C37831kH(FbUserSession fbUserSession, Context context) {
        this.A09 = context;
        this.A0A = fbUserSession;
    }

    public static boolean A00(C37831kH c37831kH) {
        boolean zBooleanValue;
        Object obj;
        if (c37831kH.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c37831kH.A0C;
            c1ye.A02("messaging.nativepagereply.core.logging.inbox.BusinessInboxThreadListLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c37831kH.A0B.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        c37831kH.A01 = new BusinessInboxThreadListLoggingImplementation(c37831kH.A0A, c37831kH.A09);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c37831kH.A08 = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c37831kH.A08 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c37831kH.A08 != C1Y5.A03;
    }
}
