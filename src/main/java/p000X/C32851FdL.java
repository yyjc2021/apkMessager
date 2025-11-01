package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.FdL */
/* loaded from: classes7.dex */
public final class C32851FdL {
    public C33690Fts A00;

    public ThreadSummary A00() {
        ThreadSummary threadSummary;
        long j;
        C34404GPt c34404GPt = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34404GPt.A06;
        c1ye.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", "getThreadSummary");
        try {
            try {
                try {
                    if (C34404GPt.A00(c34404GPt)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", "getThreadSummary");
                        threadSummary = c34404GPt.A03.A0A;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else if (C34404GPt.A01(c34404GPt)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", "getThreadSummary");
                        threadSummary = ((CVF) C273418w.A0D(c34404GPt.A04.A02)).A06;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    } else {
                        if (!C34404GPt.A02(c34404GPt)) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", "getThreadSummary");
                        threadSummary = c34404GPt.A0A.A08;
                        j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, 820237276);
                        }
                    }
                    return threadSummary;
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
