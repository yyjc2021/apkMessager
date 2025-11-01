package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.threadview.events.OnNewLoaderResult;
import com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread;

/* renamed from: X.6jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C141656jy implements InterfaceC30531Og {
    public final C273418w A00;

    public C141656jy(FbUserSession fbUserSession) {
        this.A00 = AbstractC29061Hl.A02(fbUserSession, 68829);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C141666jz c141666jz;
        ThreadKey threadKey;
        InterfaceC161487hC interfaceC161487hC;
        InterfaceC161487hC interfaceC161487hC2;
        C24750yX.A0G(interfaceC872644c, 0);
        C24750yX.A0G(str, 1);
        int iHashCode = str.hashCode();
        if (iHashCode == -1976370007) {
            if (str.equals("com.facebook.orca.threadview.events.OnNewLoaderResult")) {
                OnNewLoaderResult onNewLoaderResult = (OnNewLoaderResult) interfaceC872644c;
                C24750yX.A0G(onNewLoaderResult, 0);
                ThreadSummary threadSummary = onNewLoaderResult.A00.A03;
                if (threadSummary != null) {
                    c141666jz = (C141666jz) this.A00.A00.get();
                    threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    long j = threadSummary.A0N;
                    synchronized (c141666jz) {
                        interfaceC161487hC = c141666jz.A00;
                        InterfaceC161487hC c141686k1 = C141676k0.A00;
                        if (C24750yX.areEqual(interfaceC161487hC, c141686k1) || (interfaceC161487hC instanceof C141686k1)) {
                            c141686k1 = new C141686k1(threadKey, j);
                        } else if (!(interfaceC161487hC instanceof C141696k2)) {
                            throw C18N.A16();
                        }
                        c141666jz.A00 = c141686k1;
                    }
                    if (interfaceC161487hC instanceof C141696k2) {
                        C141696k2 c141696k2 = (C141696k2) interfaceC161487hC;
                        if (!C24750yX.areEqual(c141696k2.A01, threadKey) || c141696k2.A00 > j) {
                            return;
                        }
                        ((C94784cC) c141666jz.A02.A00.get()).A04(c141666jz.A01, "thread_view_converged", threadKey.A0z().hashCode());
                        return;
                    }
                    return;
                }
                return;
            }
            throw C18P.A0c(str);
        }
        if (iHashCode != 1956440992) {
            if (iHashCode == 2098069214 && str.equals("com.facebook.xapp.messaging.threadlist.events.OnThreadListOpenThread")) {
                OnThreadListOpenThread onThreadListOpenThread = (OnThreadListOpenThread) interfaceC872644c;
                C24750yX.A0G(onThreadListOpenThread, 0);
                C1736989d c1736989d = onThreadListOpenThread.A00;
                if (c1736989d != null) {
                    c141666jz = (C141666jz) this.A00.A00.get();
                    threadKey = c1736989d.A01;
                    long j2 = c1736989d.A00;
                    synchronized (c141666jz) {
                        interfaceC161487hC2 = c141666jz.A00;
                        InterfaceC161487hC c141696k22 = C141676k0.A00;
                        if (C24750yX.areEqual(interfaceC161487hC2, c141696k22) || (interfaceC161487hC2 instanceof C141696k2)) {
                            c141696k22 = new C141696k2(threadKey, j2);
                        } else if (!(interfaceC161487hC2 instanceof C141686k1)) {
                            throw C18N.A16();
                        }
                        c141666jz.A00 = c141696k22;
                    }
                    if (interfaceC161487hC2 instanceof C141686k1) {
                        C141686k1 c141686k12 = (C141686k1) interfaceC161487hC2;
                        if (!C24750yX.areEqual(c141686k12.A01, threadKey) || c141686k12.A00 < j2) {
                            return;
                        }
                        ((C94784cC) c141666jz.A02.A00.get()).A04(c141666jz.A01, "thread_view_converged", threadKey.A0z().hashCode());
                        return;
                    }
                    return;
                }
                return;
            }
        } else if (str.equals("com.facebook.xapp.messaging.events.common.threadview.threadlifecycle.OnThreadClosed")) {
            C141666jz c141666jz2 = (C141666jz) C273418w.A0D(this.A00);
            synchronized (c141666jz2) {
                c141666jz2.A00 = C141676k0.A00;
            }
            return;
        }
        throw C18P.A0c(str);
    }
}
