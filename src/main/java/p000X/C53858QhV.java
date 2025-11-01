package p000X;

import androidx.media3.common.util.Util;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import redex.C$StoreFenceHelper;

/* renamed from: X.QhV, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53858QhV {
    public CopyOnWriteArrayList A02 = AbstractC50863Ofy.A16();
    public int A00 = 0;
    public C52830Pu9 A01 = null;

    public C53858QhV() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C53858QhV A00(C52830Pu9 c52830Pu9, C53858QhV c53858QhV, int i) {
        CopyOnWriteArrayList copyOnWriteArrayList = c53858QhV.A02;
        C53858QhV c53858QhV2 = new C53858QhV();
        c53858QhV2.A02 = copyOnWriteArrayList;
        c53858QhV2.A00 = i;
        c53858QhV2.A01 = c52830Pu9;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c53858QhV2;
    }

    public static void A01(final InterfaceC56100Rvq interfaceC56100Rvq, C53858QhV c53858QhV) {
        Iterator it = c53858QhV.A02.iterator();
        while (it.hasNext()) {
            C52498PoQ c52498PoQ = (C52498PoQ) it.next();
            final C53863Qha c53863Qha = c52498PoQ.A01;
            Util.A0O(c52498PoQ.A00, new Runnable() { // from class: X.RSW
                public static final String __redex_internal_original_name = "MediaSourceEventListener$EventDispatcher$$ExternalSyntheticLambda4";

                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC56100Rvq.accept(c53863Qha);
                }
            });
        }
    }
}
