package com.facebook.appperf.loopermessages;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ConcurrentLinkedQueue;
import p000X.AbstractC36437HSs;
import p000X.AbstractC47623MlS;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C48221MwH;
import p000X.C50329OMn;
import p000X.InterfaceC12730ah;
import p000X.MOK;
import p000X.MTI;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LooperMonitor {
    public static final LooperMonitor INSTANCE = new LooperMonitor();
    public static final String TAG = "LooperMonitor";
    public static boolean isGlobalLooperObserverRegistered;
    public static final MTI tokenPool;

    static {
        C50329OMn c50329OMn = C50329OMn.A00;
        C24750yX.A0G(c50329OMn, 1);
        MTI mti = new MTI();
        mti.A03 = c50329OMn;
        mti.A00 = 10;
        mti.A01 = new ConcurrentLinkedQueue();
        mti.A02 = AbstractC36437HSs.A16();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        tokenPool = mti;
    }

    public final void start(InterfaceC12730ah interfaceC12730ah) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C24750yX.A0G(interfaceC12730ah, 0);
        C48221MwH c48221MwH = AbstractC47623MlS.A00;
        if (!C18P.A1Z(AbstractC47623MlS.A04) || isGlobalLooperObserverRegistered) {
            return;
        }
        isGlobalLooperObserverRegistered = true;
        MOK mok = new MOK();
        mok.A00 = interfaceC12730ah;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c48221MwH.A00(mok);
    }

    public final void stop() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        C48221MwH c48221MwH = AbstractC47623MlS.A00;
        if (C18P.A1Z(AbstractC47623MlS.A04) && isGlobalLooperObserverRegistered) {
            c48221MwH.A00(null);
            isGlobalLooperObserverRegistered = false;
        }
    }
}
