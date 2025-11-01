package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.SjO */
/* loaded from: classes11.dex */
public final class C57237SjO {
    public TA6 A00;

    public long A00() {
        long j;
        TRq tRq = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = tRq.A04;
        c1ye.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "getSubmittedPollOptionSize");
        try {
            try {
                try {
                    if (TRq.A02(tRq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "getSubmittedPollOptionSize");
                        j = tRq.A07.A01;
                    } else if (TRq.A01(tRq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "getSubmittedPollOptionSize");
                        j = tRq.A06.A01;
                    } else {
                        if (!TRq.A00(tRq)) {
                            c1ye.A00();
                            return 0L;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "getSubmittedPollOptionSize");
                        j = tRq.A05.A01;
                    }
                    return j;
                } catch (Exception e) {
                    throw e;
                }
            } finally {
            }
        } finally {
            c1ye.A00();
        }
    }
}
