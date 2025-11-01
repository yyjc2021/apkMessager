package p000X;

import android.os.Looper;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.QaJ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53752QaJ {
    public final ConcurrentHashMap A00 = AbstractC50863Ofy.A15();
    public final ConcurrentHashMap A01 = AbstractC50863Ofy.A15();
    public final Looper A04 = Looper.myLooper();
    public final AtomicLong A03 = new AtomicLong(0);
    public final AtomicInteger A02 = AbstractC50863Ofy.A18(0);

    public static final void A00(C53752QaJ c53752QaJ) {
        if (!C24750yX.areEqual(Looper.myLooper(), c53752QaJ.A04)) {
            throw new RuntimeException();
        }
    }

    public final Future A01(PfR pfR, String str) {
        C24750yX.A0G(str, 1);
        A00(this);
        Object obj = this.A00.get(pfR);
        if (obj != null) {
            return (Future) ((AbstractMap) obj).get(str);
        }
        throw AnonymousClass001.A0O();
    }

    public final void A02() {
        AbstractC53801QbX.A02("DemuxDecodeWrapperManager", "clearInterruptSeek", new Object[0]);
        for (Object obj : PfR.A00) {
            AbstractC53801QbX.A02("DemuxDecodeWrapperManager", AnonymousClass001.A0Z(obj, "clearInterruptSeek trackType=", AbstractC50864Ofz.A18(obj, 0)), new Object[0]);
            AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(obj, this.A01);
            if (abstractMapA10 != null) {
                Iterator itA11 = AnonymousClass001.A11(abstractMapA10);
                while (itA11.hasNext()) {
                    ((InterfaceC56028RuZ) C18N.A0o(itA11)).AFa();
                }
            }
        }
    }

    public final void A03(PfR pfR, InterfaceC56028RuZ interfaceC56028RuZ, String str, Future future) {
        C18P.A1I(str, future);
        A00(this);
        ConcurrentHashMap concurrentHashMap = this.A01;
        AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, concurrentHashMap);
        ConcurrentHashMap concurrentHashMap2 = this.A00;
        AbstractMap abstractMapA102 = AbstractC50863Ofy.A10(pfR, concurrentHashMap2);
        if (abstractMapA10 == null) {
            abstractMapA10 = AbstractC50863Ofy.A15();
            concurrentHashMap.put(pfR, abstractMapA10);
        }
        if (abstractMapA102 == null) {
            abstractMapA102 = AbstractC50863Ofy.A15();
            concurrentHashMap2.put(pfR, abstractMapA102);
        }
        abstractMapA10.put(str, interfaceC56028RuZ);
        abstractMapA102.put(str, future);
    }
}
