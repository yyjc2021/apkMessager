package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.papaya.client.ICallback;
import com.facebook.papaya.mldw.Host;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Map;
import java.util.Random;

/* renamed from: X.5h4 */
/* loaded from: classes4.dex */
public final class C118115h4 {
    public FbUserSession A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;

    public static void A00(InterfaceC164607mT interfaceC164607mT, C118115h4 c118115h4) {
        String name = interfaceC164607mT.getName();
        C7QJ c7qj = (C7QJ) c118115h4.A08.get();
        synchronized (c7qj) {
            int iHashCode = name.hashCode();
            QuickPerformanceLogger quickPerformanceLogger = c7qj.A00;
            quickPerformanceLogger.markerStart(188226264, iHashCode, false);
            quickPerformanceLogger.markerAnnotate(188226264, iHashCode, "population", c7qj.A01);
            quickPerformanceLogger.markerAnnotate(188226264, iHashCode, "executor_name", name);
        }
        C118685iS c118685iS = (C118685iS) c118115h4.A06.get();
        SettableFuture settableFutureA0f = C18N.A0f();
        c118685iS.A03.execute(new RunnableC54923RTc(interfaceC164607mT, c118685iS, settableFutureA0f));
        C1E6.A0D(new AOH(name, c118115h4, 6), settableFutureA0f);
    }

    public void A01() {
        C118685iS c118685iS = (C118685iS) this.A06.get();
        ICallback iCallback = new ICallback() { // from class: X.5iY
            @Override // com.facebook.papaya.client.ICallback
            public final void onExecutorComplete(String str, Map map) {
                C118115h4 c118115h4 = this.A00;
                if (str.equals(((C118125h5) c118115h4.A05.get()).getName())) {
                    c118115h4.A03();
                    return;
                }
                if (str.equals(((C118135h6) c118115h4.A04.get()).getName())) {
                    c118115h4.A02();
                    return;
                }
                C4GG it = ((C118175hA) c118115h4.A07.get()).A03().iterator();
                while (it.hasNext()) {
                    InterfaceC164607mT interfaceC164607mT = (InterfaceC164607mT) it.next();
                    if (str.equals(interfaceC164607mT.getName()) && interfaceC164607mT.BX8()) {
                        C118115h4.A00(interfaceC164607mT, c118115h4);
                        return;
                    }
                }
            }
        };
        C118695iT c118695iT = c118685iS.A01;
        synchronized (c118695iT) {
            c118695iT.A00 = iCallback;
        }
    }

    public void A02() {
        C0M4 c0m4 = this.A04;
        if (((C118135h6) c0m4.get()).BX8()) {
            c0m4.get();
            if (C18N.A1X(C1CO.A0A(this.A00), 36316890545139585L)) {
                long jAkJ = (long) ((MobileConfigUnsafeContext) C1CO.A09(c0m4)).AkJ(37161315475456484L);
                String name = ((C118135h6) c0m4.get()).getName();
                if (new Random().nextInt(100) < jAkJ) {
                    ((C48270MyN) this.A09.get()).A00(this.A00, (Host) this.A02.get(), name);
                }
            }
            if (C18N.A1X(C1CO.A08(), 36316890543632248L)) {
                C0M4 c0m42 = this.A01;
                if (C18N.A0Q(c0m42).AxM(C1DM.A6h, 0L) >= C18N.A0Q(c0m42).AxM(C1DM.A6i, 0L)) {
                    return;
                }
            }
            C48c c48cA0V = C18P.A0V(this.A01);
            c48cA0V.CkB(C1DM.A6h, System.currentTimeMillis());
            c48cA0V.commit();
            A00((InterfaceC164607mT) c0m4.get(), this);
        }
    }

    public void A03() {
        C0M4 c0m4 = this.A05;
        if (((C118125h5) c0m4.get()).BX8()) {
            if (C18N.A1X(C1CO.A08(), 36316890543632248L)) {
                C0M4 c0m42 = this.A01;
                if (C18N.A0Q(c0m42).AxM(C1DM.A6k, 0L) >= C18N.A0Q(c0m42).AxM(C1DM.A6j, 0L)) {
                    return;
                }
            }
            C48c c48cA0V = C18P.A0V(this.A01);
            c48cA0V.CkB(C1DM.A6k, System.currentTimeMillis());
            c48cA0V.commit();
            A00((InterfaceC164607mT) c0m4.get(), this);
        }
    }
}
