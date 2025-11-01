package p000X;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.5I9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5I9 {
    public final Map A00 = new ConcurrentHashMap(16);

    public final Object A00(Function0 function0, SerialDescriptor serialDescriptor, C5IU c5iu) {
        Object obj;
        C24750yX.A0G(c5iu, 1);
        Map map = this.A00;
        Map mapA12 = C18N.A12(serialDescriptor, map);
        if (mapA12 != null && (obj = mapA12.get(c5iu)) != null) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        C24750yX.A0G(objInvoke, 2);
        Object concurrentHashMap = map.get(serialDescriptor);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap(2);
            map.put(serialDescriptor, concurrentHashMap);
        }
        ((Map) concurrentHashMap).put(c5iu, objInvoke);
        return objInvoke;
    }
}
