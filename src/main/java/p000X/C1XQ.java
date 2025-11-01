package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.endtoend.EndToEnd;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mci.AccountSession;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1XQ */
/* loaded from: classes2.dex */
public final class C1XQ {
    public C39971oj A00;
    public AccountSession A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1SN A06;
    public final C4GV A07;

    public C1XQ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = C273518x.A00(66918);
        this.A04 = C273518x.A00(66919);
        this.A06 = C1SM.A00();
        this.A05 = C273318u.A00(67523);
        this.A07 = new C4GV() { // from class: X.1XR
            public C1XR() {
            }

            @Override // p000X.C4GV
            public void AG6(long j) {
            }

            @Override // p000X.C4GV
            public void AHn(int i, int i2, String str, int i3, String str2) {
                C56342fP c56342fP;
                C1XQ c1xq = this.A00;
                C0M4 c0m4 = c1xq.A05.A00;
                c0m4.get();
                FbUserSession fbUserSession2 = c1xq.A02;
                if (C30341Nf.A0C(fbUserSession2)) {
                    c0m4.get();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342153641998091250L) && (c56342fP = (C56342fP) AbstractC29061Hl.A06(fbUserSession2, 68256)) != null) {
                        AccountSession accountSession = c1xq.A01;
                        if (accountSession == null) {
                            C24750yX.A0O("accountSession");
                            throw C0RU.createAndThrow();
                        }
                        c56342fP.A00(accountSession);
                    }
                }
                C0M4 c0m42 = c1xq.A03.A00;
                ((MessagingPerformanceLogger) c0m42.get()).A0h("wa_msys_connected");
                ((C1NX) c1xq.A04.A00.get()).A00("wa_msys_connected");
                MessagingPerformanceLogger messagingPerformanceLogger = (MessagingPerformanceLogger) c0m42.get();
                if (EndToEnd.A05()) {
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerStart(164041751);
                    MessagingPerformanceLogger.A09(messagingPerformanceLogger).markerEnd(164041751, (short) 2);
                }
                C1SN c1sn = c1xq.A06;
                List list = c1sn.A01;
                synchronized (list) {
                    c1sn.A00 = true;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC90274Jd) it.next()).BuC(i, i2, str, i3, str2);
                    }
                }
                C0DO.A02.A00();
            }

            @Override // p000X.C4GV
            public void AHo(int i, int i2, int i3) {
                C1XQ c1xq = this.A00;
                ((MessagingPerformanceLogger) c1xq.A03.A00.get()).A0h("wa_msys_connecting");
                ((C1NX) c1xq.A04.A00.get()).A00("wa_msys_connecting");
                C0DO.A02.A00();
                C1SN c1sn = c1xq.A06;
                List list = c1sn.A01;
                synchronized (list) {
                    c1sn.A00 = false;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC90274Jd) it.next()).BuB(i, i2, i3);
                    }
                }
            }

            @Override // p000X.C4GV
            public void AOB() {
            }

            @Override // p000X.C4GV
            public void AOg(String str, String str2, int i, int i2, int i3, int i4, int i5) {
                C1XQ c1xq = this.A00;
                ((MessagingPerformanceLogger) c1xq.A03.A00.get()).A0h("wa_msys_disconnected");
                ((C1NX) c1xq.A04.A00.get()).A00("wa_msys_disconnected");
                C1SN c1sn = c1xq.A06;
                List list = c1sn.A01;
                synchronized (list) {
                    c1sn.A00 = false;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC90274Jd) it.next()).BuA(str, str2, i, i2, i3, i4, i5);
                    }
                }
                C0DO c0do = C0DO.A02;
                synchronized (c0do) {
                    long jNow = C0DO.A04.now();
                    long j = c0do.A00;
                    if (j == 0) {
                        C0DQ c0dq = c0do.A01;
                        c0dq.misfiredEventCounts++;
                        c0dq.disconnectedCount++;
                    } else {
                        C0DQ c0dq2 = c0do.A01;
                        c0dq2.disconnectedCount++;
                        c0dq2.connectedDuration += jNow - j;
                        c0do.A00 = 0L;
                    }
                }
            }

            @Override // p000X.C4GV
            public void Bhw() {
            }
        };
    }

    public final synchronized void A00(AccountSession accountSession, boolean z) {
        C24750yX.A0G(accountSession, 0);
        this.A01 = accountSession;
        if (this.A00 == null) {
            C39971oj c39971oj = new C39971oj(this.A07, accountSession);
            this.A00 = c39971oj;
            c39971oj.A01(z);
        }
    }
}
