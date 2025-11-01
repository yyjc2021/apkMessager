package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.screentime.M4AScreenTimeSyncAppJob;
import com.facebook.rsys.call.gen.CallModel;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AWA implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f838$t;
    public final Object A00;
    public final Object A01;

    public AWA(M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob) {
        this.f838$t = 1;
        this.A01 = m4AScreenTimeSyncAppJob;
        this.A00 = AbstractC93744aC.A10();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f838$t != 0) {
            C80023nd c80023nd = (C80023nd) obj;
            C24750yX.A0G(c80023nd, 0);
            try {
                CallModel callModel = (CallModel) c80023nd.A00(CallModel.class);
                boolean z = false;
                if (callModel != null && callModel.inCallState == 7) {
                    z = true;
                }
                if (((AtomicBoolean) this.A00).getAndSet(z) != z) {
                    FbUserSession fbUserSession = C19p.A07;
                    M4AScreenTimeSyncAppJob m4AScreenTimeSyncAppJob = (M4AScreenTimeSyncAppJob) this.A01;
                    AbstractC93754aD.A1E(m4AScreenTimeSyncAppJob.A03);
                    AbstractC93754aD.A0z(m4AScreenTimeSyncAppJob.A00).execute(new RunnableC36007HBb(m4AScreenTimeSyncAppJob, z));
                }
            } catch (Exception e) {
                C18960nH.A0H(AbstractC93724aA.A00(762), "rpStoreSubscriber error", e);
            }
        } else {
            C183728kj c183728kj = (C183728kj) this.A00;
            C181488gO c181488gO = c183728kj.A03;
            InterfaceC30123E9j interfaceC30123E9j = c183728kj.A02;
            C24750yX.A0G(c181488gO, 1);
            if (interfaceC30123E9j != null) {
                interfaceC30123E9j.CPM(c181488gO);
            }
        }
        return C0Es.A00;
    }

    public AWA(C41681s6 c41681s6, C183728kj c183728kj) {
        this.f838$t = 0;
        this.A01 = c41681s6;
        this.A00 = c183728kj;
    }
}
