package p000X;

import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.3Se, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C71933Se implements InterfaceC76223ei {
    public final AtomicBoolean A00 = new AtomicBoolean(false);
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ GTG A03;
    public final /* synthetic */ SettableFuture A04;

    public C71933Se(GTG gtg, SettableFuture settableFuture, long j, long j2) {
        this.A03 = gtg;
        this.A01 = j;
        this.A04 = settableFuture;
        this.A02 = j2;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        GTG gtg = this.A03;
        if (C18P.A0D(gtg.A06) - this.A01 > 10000) {
            this.A04.setException(new TimeoutException("timeout on waiting optimistic to non-optimistic transition"));
            return;
        }
        if (set.contains("orca_thread_list") || set.contains("workspeed_thread_list")) {
            MailboxFeature mailboxFeature = (MailboxFeature) gtg.A0G.get();
            long j = this.A02;
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C35681Gye(17, j, mailboxFeature, mailboxFutureImplA04), false);
            mailboxFutureImplA04.addResultCallback(new C35681Gye(22, j, this, this.A04));
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}
