package p000X;

import android.util.Log;
import android.util.LruCache;
import com.facebook.wearable.common.comms.rtc.callengine2.callcore.proto.CallCoreState;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import java.util.Iterator;

/* renamed from: X.Oma, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51201Oma {
    public static final CallCoreState A00(EngineState engineState) {
        AbstractC51181Om7 abstractC51181Om7;
        Object next;
        C24750yX.A0G(engineState, 0);
        CallCoreState callCoreState = CallCoreState.DEFAULT_INSTANCE;
        C24750yX.A0G(callCoreState, 2);
        InterfaceC56206RyA interfaceC56206RyA = engineState.moduleStates_;
        C24750yX.A0C(interfaceC56206RyA);
        Iterator<E> it = interfaceC56206RyA.iterator();
        while (true) {
            abstractC51181Om7 = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((Any) next).type_, "CallCoreState")) {
                break;
            }
        }
        Any any = (Any) next;
        if (any != null) {
            C51208Omi c51208OmiA00 = AbstractC53341QCx.A01.A00(any.toByteArray());
            LruCache lruCache = AbstractC53341QCx.A00;
            Object obj = lruCache.get(c51208OmiA00);
            if (obj == null) {
                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) callCoreState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                lruCache.put(c51208OmiA00, abstractC51181Om7);
                C24750yX.A0F(abstractC51181Om7);
            } else if (obj instanceof CallCoreState) {
                abstractC51181Om7 = (AbstractC51181Om7) obj;
            } else {
                Log.e("ProtobufAny.unpack", "Unpacking LRU cache hashing collision! Cached value is ignored.");
                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) callCoreState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                lruCache.put(c51208OmiA00, abstractC51181Om7);
                C24750yX.A0F(abstractC51181Om7);
            }
        }
        return (CallCoreState) abstractC51181Om7;
    }

    public static final EngineState A01(CallCoreState callCoreState, EngineState engineState) {
        AbstractC51198OmT abstractC51198OmT;
        C51218OnL c51218OnLA00 = C51218OnL.A00(CallCoreState.DEFAULT_INSTANCE, "CallCoreState");
        InterfaceC56206RyA interfaceC56206RyA = engineState.moduleStates_;
        C24750yX.A0C(interfaceC56206RyA);
        Iterator<E> it = interfaceC56206RyA.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!C24750yX.areEqual(((Any) it.next()).type_, "CallCoreState")) {
                i++;
            } else if (i >= 0) {
                abstractC51198OmT = (AbstractC51198OmT) engineState.dynamicMethod(PdU.NEW_BUILDER, null, null);
                if (!abstractC51198OmT.A01.equals(engineState)) {
                    AbstractC51181Om7 abstractC51181Om7A00 = AbstractC51198OmT.A00(abstractC51198OmT);
                    AbstractC50864Ofz.A0l(abstractC51181Om7A00).Bjz(abstractC51181Om7A00, engineState);
                }
                Any anyA01 = c51218OnLA00.A01(callCoreState);
                EngineState engineState2 = (EngineState) AbstractC51198OmT.A00(abstractC51198OmT);
                anyA01.getClass();
                InterfaceC56206RyA interfaceC56206RyABkp = engineState2.moduleStates_;
                if (!((AbstractC51190OmI) interfaceC56206RyABkp).A00) {
                    interfaceC56206RyABkp = interfaceC56206RyABkp.Bkp(AbstractC50864Ofz.A0E(interfaceC56206RyABkp));
                    engineState2.moduleStates_ = interfaceC56206RyABkp;
                }
                interfaceC56206RyABkp.set(i, anyA01);
            }
        }
        abstractC51198OmT = (AbstractC51198OmT) engineState.dynamicMethod(PdU.NEW_BUILDER, null, null);
        if (!abstractC51198OmT.A01.equals(engineState)) {
            AbstractC51181Om7 abstractC51181Om7A002 = AbstractC51198OmT.A00(abstractC51198OmT);
            AbstractC50864Ofz.A0l(abstractC51181Om7A002).Bjz(abstractC51181Om7A002, engineState);
        }
        Any anyA012 = c51218OnLA00.A01(callCoreState);
        EngineState engineState3 = (EngineState) AbstractC51198OmT.A00(abstractC51198OmT);
        anyA012.getClass();
        InterfaceC56206RyA interfaceC56206RyABkp2 = engineState3.moduleStates_;
        if (!((AbstractC51190OmI) interfaceC56206RyABkp2).A00) {
            interfaceC56206RyABkp2 = interfaceC56206RyABkp2.Bkp(AbstractC50864Ofz.A0E(interfaceC56206RyABkp2));
            engineState3.moduleStates_ = interfaceC56206RyABkp2;
        }
        interfaceC56206RyABkp2.add(anyA012);
        return (EngineState) abstractC51198OmT.A01();
    }
}
