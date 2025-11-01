package p000X;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

/* renamed from: X.QiP, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53907QiP {
    public ConcurrentMap A00 = AbstractC50863Ofy.A15();
    public ConcurrentMap A01 = AbstractC50863Ofy.A15();
    public static final Logger A03 = AbstractC50863Ofy.A1A(C53907QiP.class);
    public static final C53907QiP A02 = new C53907QiP();

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.QiP) */
    public static synchronized QO1 A00(C53907QiP c53907QiP, String str) {
        QO1 qo1;
        synchronized (c53907QiP) {
            ConcurrentMap concurrentMap = c53907QiP.A00;
            if (!concurrentMap.containsKey(str)) {
                throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0Z("No key manager found for key type ", str));
            }
            qo1 = (QO1) concurrentMap.get(str);
        }
        return qo1;
    }

    public synchronized void A01(MF8 mf8, QO1 qo1) throws GeneralSecurityException {
        if (!mf8.A00()) {
            throw AbstractC44810L6p.A0w("Cannot register key manager: FIPS compatibility insufficient");
        }
        try {
            String str = qo1.A03;
            ConcurrentMap concurrentMap = this.A01;
            if (concurrentMap.containsKey(str) && !AnonymousClass001.A1U(concurrentMap.get(str))) {
                throw AbstractC44810L6p.A0w(AbstractC10760Rg.A0Z("New keys are already disallowed for key type ", str));
            }
            ConcurrentMap concurrentMap2 = this.A00;
            QO1 qo12 = (QO1) concurrentMap2.get(str);
            if (qo12 != null) {
                Class<?> cls = qo12.getClass();
                Class<?> cls2 = qo1.getClass();
                if (!cls.equals(cls2)) {
                    A03.warning(AbstractC10760Rg.A0Z("Attempted overwrite of a registered key manager for key type ", str));
                    throw AbstractC50864Ofz.A1A("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", new Object[]{str, cls.getName(), cls2.getName()});
                }
            }
            concurrentMap2.putIfAbsent(str, qo1);
            C18N.A1O(str, true, concurrentMap);
        } catch (Throwable th) {
        }
    }

    public synchronized void A02(QO1 qo1) {
        A01(MF8.A00, qo1);
    }
}
