package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.state.gen.State;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import kotlin.jvm.functions.Function2;

/* renamed from: X.3nY */
/* loaded from: classes3.dex */
public abstract class AbstractC79973nY {
    public static final C80113nm A02;
    public static final List A04;
    public static final C79993na A01 = AbstractC79983nZ.A00();
    public static final C80003nb A03 = new C80003nb((QuickPerformanceLogger) C272118f.A01(16494));
    public static final ConcurrentHashMap A05 = new ConcurrentHashMap();
    public static AtomicReference A00 = new AtomicReference(null);

    static {
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        C24750yX.A0C(listSynchronizedList);
        A04 = listSynchronizedList;
        A02 = new C80113nm(null, null, "CALL_ENDED_NO_OP_STORE", C80103nl.A00, AbstractC80033ne.A00(C80023nd.A02, null, C80013nc.A00), false);
    }

    public static final C80113nm A00() {
        Object next;
        State stateA00;
        if (!A01.A00) {
            Collection collectionValues = A05.values();
            C24750yX.A0C(collectionValues);
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                AbstractC186988qx abstractC186988qx = ((C80023nd) ((HTN) next).getState()).A00;
                if (abstractC186988qx != null && (stateA00 = C8QV.A00(abstractC186988qx)) != null && stateA00.isActive) {
                    break;
                }
            }
        } else {
            next = A00.get();
        }
        return (C80113nm) next;
    }

    public static final C80113nm A01(AnonymousClass473 anonymousClass473, String str, boolean z) {
        C24750yX.A0G(str, 0);
        C02M.A05("RpStores.getStoreForLocalCallId", -1101317888);
        try {
            ConcurrentHashMap concurrentHashMap = A05;
            final C189368w2 c189368w2 = new C189368w2(anonymousClass473, str, z);
            Object objComputeIfAbsent = concurrentHashMap.computeIfAbsent(str, new Function() { // from class: X.4NY
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    return c189368w2.invoke(obj);
                }
            });
            if (objComputeIfAbsent == null) {
                C24750yX.A08();
                throw C0RU.createAndThrow();
            }
            C80113nm c80113nm = (C80113nm) objComputeIfAbsent;
            if (C24750yX.areEqual(c80113nm, A02)) {
                C78333kU.A02("RpStores", AbstractC10760Rg.A0Z("Accessing an RpStore after the Call has ended & UI is finished. localCallId=", str));
            }
            C02M.A00(-152463413);
            return c80113nm;
        } catch (Throwable th) {
            C02M.A00(2080881940);
            throw th;
        }
    }

    public static final C80113nm A02(String str) {
        return A01(null, str, false);
    }

    public static final void A03(C80113nm c80113nm, C80113nm c80113nm2) {
        C78333kU c78333kU = C78333kU.A00;
        StringBuilder sb = new StringBuilder();
        sb.append("notifyActiveCallStoreSubscribers: oldStore=");
        sb.append(c80113nm);
        sb.append(", newStore=");
        sb.append(c80113nm2);
        c78333kU.A04("RpStores", sb.toString(), null);
        Iterator it = A04.iterator();
        while (it.hasNext()) {
            ((Function2) it.next()).invoke(c80113nm, c80113nm2);
        }
    }
}
