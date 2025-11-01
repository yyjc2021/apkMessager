package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.plugins.core.graphqlmutation.PollMutationGraphQLImplementation;
import com.facebook.messaging.polling.plugins.core.msysmutation.PollMutationMsysImplementation;
import com.facebook.messaging.polling.plugins.core.tammutation.PollMutationTamImplementation;
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TRq {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public ThreadKey A03;
    public C1YE A04;
    public PollMutationGraphQLImplementation A05;
    public PollMutationMsysImplementation A06;
    public PollMutationTamImplementation A07;
    public PollMutationHandlerInterfaceSpec$MutationHandlerOverride A08;
    public Object A09;
    public Object A0A;
    public Object A0B;

    public static boolean A00(TRq tRq) {
        Object obj;
        Boolean boolBZU;
        if (tRq.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRq.A04;
            String strA00 = AbstractC93724aA.A00(33);
            c1ye.A02("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation");
            try {
                try {
                    C4H2 c4h2 = tRq.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC56225RyY.A1U(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = tRq.A00;
                        FbUserSession fbUserSession = tRq.A01;
                        C24750yX.A0H(context, 1, fbUserSession);
                        PollMutationGraphQLImplementation pollMutationGraphQLImplementation = new PollMutationGraphQLImplementation();
                        pollMutationGraphQLImplementation.A02 = context;
                        pollMutationGraphQLImplementation.A03 = fbUserSession;
                        pollMutationGraphQLImplementation.A04 = C273318u.A01(context, 163892);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tRq.A05 = pollMutationGraphQLImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    tRq.A09 = obj;
                } catch (Exception e) {
                    tRq.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRq.A09 != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:38:0x0016, B:40:0x001a, B:42:0x0020, B:45:0x002b, B:47:0x0035, B:49:0x0057, B:51:0x005e, B:50:0x005c, B:43:0x0025), top: B:63:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(TRq tRq) {
        Object obj;
        Boolean boolBZU;
        if (tRq.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRq.A04;
            String strA00 = AbstractC93724aA.A00(33);
            c1ye.A02("messaging.polling.core.msysmutation.PollMutationMsysImplementation");
            try {
                try {
                    C4H2 c4h2 = tRq.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC56225RyY.A1U(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride = tRq.A08;
                        C24750yX.A0G(pollMutationHandlerInterfaceSpec$MutationHandlerOverride, 0);
                        if (pollMutationHandlerInterfaceSpec$MutationHandlerOverride == PollMutationHandlerInterfaceSpec$MutationHandlerOverride.A03) {
                            Context context = tRq.A00;
                            FbUserSession fbUserSession = tRq.A01;
                            C24750yX.A0H(context, 1, fbUserSession);
                            PollMutationMsysImplementation pollMutationMsysImplementation = new PollMutationMsysImplementation();
                            pollMutationMsysImplementation.A02 = context;
                            pollMutationMsysImplementation.A03 = fbUserSession;
                            pollMutationMsysImplementation.A04 = AbstractC29061Hl.A02(fbUserSession, 83001);
                            pollMutationMsysImplementation.A05 = AbstractC165607oQ.A0J();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tRq.A06 = pollMutationMsysImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tRq.A0A = obj;
                    }
                } catch (Exception e) {
                    tRq.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRq.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0055 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:38:0x0016, B:40:0x001a, B:42:0x0020, B:45:0x002b, B:47:0x0039, B:49:0x0050, B:51:0x0057, B:50:0x0055, B:43:0x0025), top: B:63:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(TRq tRq) {
        Object obj;
        Boolean boolBZU;
        if (tRq.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = tRq.A04;
            String strA00 = AbstractC93724aA.A00(33);
            c1ye.A02("messaging.polling.core.tammutation.PollMutationTamImplementation");
            try {
                try {
                    C4H2 c4h2 = tRq.A02;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC56225RyY.A1U(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = tRq.A03;
                        Context context = tRq.A00;
                        C24750yX.A0G(threadKey, 0);
                        if (threadKey.A11()) {
                            FbUserSession fbUserSession = tRq.A01;
                            C24750yX.A0H(context, 1, fbUserSession);
                            PollMutationTamImplementation pollMutationTamImplementation = new PollMutationTamImplementation();
                            pollMutationTamImplementation.A02 = context;
                            pollMutationTamImplementation.A03 = fbUserSession;
                            pollMutationTamImplementation.A04 = AbstractC165607oQ.A0J();
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            tRq.A07 = pollMutationTamImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        tRq.A0B = obj;
                    }
                } catch (Exception e) {
                    tRq.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return tRq.A0B != C1Y5.A03;
    }
}
