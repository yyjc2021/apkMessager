package p000X;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public final class R5U implements InterfaceC56103Rvt, InterfaceC55976Rtc {
    public final Context A03;
    public final QWL A04;
    public final Map A01 = AnonymousClass001.A0w();
    public final ConcurrentHashMap A02 = AbstractC50863Ofy.A15();
    public final C8F9 A05 = AbstractC50863Ofy.A0U();
    public int A00 = 0;

    public R5U(Context context, QWL qwl) {
        this.A03 = context.getApplicationContext();
        this.A04 = qwl;
    }

    private void A00() {
        InterfaceC56158Rwx interfaceC56158Rwx;
        if (this.A00 == 0) {
            Q6E q6e = InterfaceC56158Rwx.A00;
            if (BVy(q6e)) {
                interfaceC56158Rwx = (InterfaceC56158Rwx) AfK(q6e);
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(566), "ComponentManager", null, AbstractC165607oQ.A06(this));
                }
            } else {
                interfaceC56158Rwx = null;
            }
            this.A00 = 1;
            List list = this.A05.A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                AbstractC54465R6y abstractC54465R6y = (AbstractC54465R6y) ((InterfaceC55689Rmq) list.get(i));
                if (!abstractC54465R6y.A01) {
                    abstractC54465R6y.A01 = true;
                }
            }
            ConcurrentHashMap concurrentHashMap = this.A02;
            Iterator itA11 = AnonymousClass001.A11(concurrentHashMap);
            while (itA11.hasNext()) {
                ((InterfaceC55995Rtw) itA11.next()).init();
            }
            Iterator itA112 = AnonymousClass001.A11(concurrentHashMap);
            while (itA112.hasNext()) {
                ((InterfaceC55995Rtw) itA112.next()).BTa();
            }
            if (interfaceC56158Rwx != null) {
                interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(565), "ComponentManager", null, AbstractC165607oQ.A06(this));
            }
        }
    }

    public void A01(InterfaceC56160Rwz interfaceC56160Rwz, P3F p3f) {
        this.A02.put(interfaceC56160Rwz, interfaceC56160Rwz);
        Map map = this.A01;
        synchronized (map) {
            Map mapA12 = C18N.A12(p3f, map);
            if (mapA12 == null) {
                mapA12 = AnonymousClass001.A0w();
                map.put(p3f, mapA12);
            }
            C18N.A1M(interfaceC56160Rwz, mapA12, 0);
        }
    }

    public void A02(InterfaceC55689Rmq interfaceC55689Rmq) {
        C8F9 c8f9 = this.A05;
        if (c8f9.A00.contains(interfaceC55689Rmq)) {
            return;
        }
        c8f9.A01(interfaceC55689Rmq);
        AbstractC54465R6y abstractC54465R6y = (AbstractC54465R6y) interfaceC55689Rmq;
        if (abstractC54465R6y.A01) {
            return;
        }
        abstractC54465R6y.A01 = true;
    }

    @Override // p000X.InterfaceC55976Rtc
    public void AAM(String str) {
        if (this.A00 == 0) {
            throw AnonymousClass001.A0P(str);
        }
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC56160Rwz AfJ(P3F p3f) {
        InterfaceC56160Rwz interfaceC56160Rwz;
        synchronized (this) {
            A00();
            Map map = this.A01;
            synchronized (map) {
                try {
                    Map mapA12 = C18N.A12(p3f, map);
                    interfaceC56160Rwz = mapA12 != null ? (InterfaceC56160Rwz) AbstractC93744aC.A0h(mapA12, 0) : null;
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (interfaceC56160Rwz == null) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Requested component is null for index: ");
                sbA0k.append(0);
                throw C18P.A0d(p3f, " and componentClass: ", sbA0k);
            }
        }
        return interfaceC56160Rwz;
    }

    @Override // p000X.InterfaceC56103Rvt
    public InterfaceC55689Rmq AfK(Q6E q6e) {
        List list = this.A05.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC55689Rmq interfaceC55689Rmq = (InterfaceC55689Rmq) list.get(i);
            if (interfaceC55689Rmq.Aut() == q6e) {
                return interfaceC55689Rmq;
            }
        }
        throw AnonymousClass002.A05(q6e, "Requested core component is null for key ", AnonymousClass001.A0k());
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afq(Q64 q64) {
        throw AnonymousClass001.A0P("ConnectConfigurationKey not supported!");
    }

    @Override // p000X.InterfaceC56103Rvt
    public Object Afr(QSt qSt) {
        return this.A04.A00.get(qSt);
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVx(P3F p3f) {
        boolean zContainsKey;
        Map map = this.A01;
        synchronized (map) {
            zContainsKey = map.containsKey(p3f);
        }
        return zContainsKey;
    }

    @Override // p000X.InterfaceC56103Rvt
    public boolean BVy(Q6E q6e) {
        List list = this.A05.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((InterfaceC55689Rmq) list.get(i)).Aut() == q6e) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void destroy() {
        if (this.A00 != 0) {
            pause();
            Iterator itA11 = AnonymousClass001.A11(this.A02);
            while (itA11.hasNext()) {
                ((InterfaceC56160Rwz) itA11.next()).release();
            }
            this.A00 = 0;
        }
    }

    @Override // p000X.InterfaceC56103Rvt
    public Context getContext() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void pause() {
        AAM("LiteCameraController must be initialized before invoking pause()");
        if (this.A00 == 2) {
            this.A00 = 1;
            Iterator itA11 = AnonymousClass001.A11(this.A02);
            while (itA11.hasNext()) {
                ((InterfaceC56160Rwz) itA11.next()).disconnect();
            }
        }
    }

    @Override // p000X.InterfaceC55976Rtc
    public synchronized void resume() {
        InterfaceC56158Rwx interfaceC56158Rwx;
        A00();
        AAM("LiteCameraController must be initialized before invoking resume()");
        if (this.A00 == 1) {
            Q6E q6e = InterfaceC56158Rwx.A00;
            if (BVy(q6e)) {
                interfaceC56158Rwx = (InterfaceC56158Rwx) AfK(q6e);
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(492), "ComponentManager", null, AbstractC165607oQ.A06(this));
                }
            } else {
                interfaceC56158Rwx = null;
            }
            this.A00 = 2;
            ConcurrentHashMap concurrentHashMap = this.A02;
            Iterator itA11 = AnonymousClass001.A11(concurrentHashMap);
            while (itA11.hasNext()) {
                ((InterfaceC56160Rwz) itA11.next()).Ci2();
            }
            Iterator itA112 = AnonymousClass001.A11(concurrentHashMap);
            while (itA112.hasNext()) {
                ((InterfaceC56160Rwz) itA112.next()).connect();
            }
            if (interfaceC56158Rwx != null) {
                interfaceC56158Rwx.BfJ(AbstractC165597oP.A00(491), "ComponentManager", null, AbstractC165607oQ.A06(this));
            }
        }
    }
}
