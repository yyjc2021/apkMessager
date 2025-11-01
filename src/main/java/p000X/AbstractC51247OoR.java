package p000X;

import android.util.Log;
import android.util.LruCache;
import com.meta.warp.core.api.engine.camera.CameraState;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import java.util.Iterator;

/* renamed from: X.OoR, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC51247OoR {
    public static final CameraState A00(EngineState engineState) {
        AbstractC51181Om7 abstractC51181Om7;
        Object next;
        C24750yX.A0G(engineState, 0);
        CameraState cameraState = CameraState.DEFAULT_INSTANCE;
        C24750yX.A0G(cameraState, 2);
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
            if (C24750yX.areEqual(((Any) next).type_, "CameraState")) {
                break;
            }
        }
        Any any = (Any) next;
        if (any != null) {
            C51208Omi c51208OmiA00 = AbstractC53341QCx.A01.A00(any.toByteArray());
            LruCache lruCache = AbstractC53341QCx.A00;
            Object obj = lruCache.get(c51208OmiA00);
            if (obj == null) {
                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) cameraState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                lruCache.put(c51208OmiA00, abstractC51181Om7);
                C24750yX.A0F(abstractC51181Om7);
            } else if (obj instanceof CameraState) {
                abstractC51181Om7 = (AbstractC51181Om7) obj;
            } else {
                Log.e("ProtobufAny.unpack", "Unpacking LRU cache hashing collision! Cached value is ignored.");
                abstractC51181Om7 = (AbstractC51181Om7) ((InterfaceC55763Ro7) cameraState.dynamicMethod(PdU.GET_PARSER, null, null)).CgW(any.value_);
                lruCache.put(c51208OmiA00, abstractC51181Om7);
                C24750yX.A0F(abstractC51181Om7);
            }
        }
        return (CameraState) abstractC51181Om7;
    }
}
