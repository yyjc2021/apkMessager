package com.facebook.nativeutil;

import com.facebook.jni.HybridData;
import java.util.AbstractMap;
import java.util.Map;
import java.util.Set;
import p000X.AbstractC50862Ofx;
import p000X.AbstractC85263y5;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C17950lL;

/* loaded from: classes3.dex */
public class NativeMap extends AbstractMap<String, Object> {
    public static final NativeMap $redex_init_class = null;
    public final HybridData mHybridData = initHybridData();

    static {
        C17950lL.loadLibrary("nativeutil-jni");
    }

    public NativeMap(Map map) {
        putAll(map);
    }

    public static native HybridData initHybridData();

    private native void putBoolean(String str, boolean z);

    private native void putDouble(String str, double d);

    private native void putInt(String str, long j);

    private native void putNativeList(String str, NativeList nativeList);

    private native void putNativeMap(String str, NativeMap nativeMap);

    private native void putNull(String str);

    private native void putString(String str, String str2);

    public native Map consumeMap();

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        throw AnonymousClass001.A0q(AbstractC50862Ofx.A00(20));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public /* bridge */ /* synthetic */ Object put(Object obj, Object obj2) {
        String str = (String) obj;
        Object objA00 = AbstractC85263y5.A00(obj2);
        if (objA00 == null) {
            putNull(str);
            return obj2;
        }
        if (objA00 instanceof Boolean) {
            putBoolean(str, ((Boolean) objA00).booleanValue());
            return obj2;
        }
        if ((objA00 instanceof Integer) || (objA00 instanceof Long) || (objA00 instanceof Short)) {
            putInt(str, ((Number) objA00).longValue());
            return obj2;
        }
        if (objA00 instanceof Number) {
            putDouble(str, ((Number) objA00).doubleValue());
            return obj2;
        }
        if (objA00 instanceof String) {
            putString(str, (String) objA00);
            return obj2;
        }
        if (objA00 instanceof NativeMap) {
            putNativeMap(str, (NativeMap) objA00);
            return obj2;
        }
        if (objA00 instanceof NativeList) {
            putNativeList(str, (NativeList) objA00);
            return obj2;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1D(objA00, AbstractC93724aA.A00(56), sbA0k);
        throw AnonymousClass001.A0L(sbA0k.toString());
    }

    public NativeMap() {
    }
}
