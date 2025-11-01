package p000X;

import com.facebook.presence.DefaultPresenceManager;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.3T3 */
/* loaded from: classes2.dex */
public final class C3T3 implements InterfaceC88694Bl {

    /* renamed from: $t */
    public final int f319$t;
    public final Object A00;

    public C3T3(DefaultPresenceManager defaultPresenceManager, int i) {
        this.f319$t = i;
        this.A00 = defaultPresenceManager;
    }

    @Override // p000X.InterfaceC88694Bl
    public void Ch7() {
        if (this.f319$t != 0) {
            DefaultPresenceManager defaultPresenceManager = (DefaultPresenceManager) this.A00;
            DefaultPresenceManager.A0G(defaultPresenceManager);
            defaultPresenceManager.A00 = EnumC32091Xz.A03;
            Iterator itA0v = C18O.A0v(defaultPresenceManager.A0w);
            while (itA0v.hasNext()) {
                ((AbstractC882749i) itA0v.next()).A01();
            }
            DefaultPresenceManager.A0N(defaultPresenceManager, true);
            return;
        }
        C02M.A05("PresenceManager:onMqttConnected", -1851115743);
        try {
            DefaultPresenceManager defaultPresenceManager2 = (DefaultPresenceManager) this.A00;
            C1YI c1yi = defaultPresenceManager2.A0l.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c1yi.A02;
            c1ye.A05("presence.perflogging.PresencePerfLoggingInterfaceSpec", "markSendContactsStart");
            try {
                if (C1YI.A00(c1yi)) {
                    C18N.A1G(c1ye, "markSendContactsStart", atomicIntegerA15);
                    try {
                        try {
                            C31941Xh c31941XhA03 = AbstractC29061Hl.A03(c1yi);
                            synchronized (c31941XhA03) {
                                C31941Xh.A01(c31941XhA03, "send_contacts_start", "send_contacts_start");
                            }
                            C18P.A18(c1ye);
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
                c1ye.A00();
                defaultPresenceManager2.A0X();
                defaultPresenceManager2.A00 = EnumC32091Xz.A02;
                C0SN c0sn = new C0SN(0);
                c0sn.addAll(defaultPresenceManager2.A0w.keySet());
                Iterator it = c0sn.iterator();
                while (it.hasNext()) {
                    ((AbstractC882749i) it.next()).A00();
                }
                C02M.A00(1283722815);
            } catch (Throwable th2) {
                c1ye.A00();
                throw th2;
            }
        } catch (Throwable th3) {
            C02M.A00(-625101378);
            throw th3;
        }
    }
}
