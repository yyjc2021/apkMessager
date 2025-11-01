package com.facebook.nativeutil;

import com.facebook.jni.HybridData;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC85263y5;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C17950lL;

/* loaded from: classes3.dex */
public class NativeList {
    public static final NativeList $redex_init_class = null;
    public final HybridData mHybridData;

    static {
        C17950lL.loadLibrary("nativeutil-jni");
    }

    public NativeList(List list) {
        this.mHybridData = initHybridData();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Object objA00 = AbstractC85263y5.A00(it.next());
                if (objA00 == null) {
                    addNull();
                } else if (objA00 instanceof Boolean) {
                    addBoolean(AnonymousClass001.A1U(objA00));
                } else if ((objA00 instanceof Integer) || (objA00 instanceof Long) || (objA00 instanceof Short)) {
                    addInt(AnonymousClass001.A07(objA00));
                } else if (objA00 instanceof Number) {
                    addDouble(((Number) objA00).doubleValue());
                } else if (objA00 instanceof String) {
                    addString((String) objA00);
                } else if (objA00 instanceof NativeMap) {
                    addNativeMap((NativeMap) objA00);
                } else {
                    if (!(objA00 instanceof NativeList)) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        AnonymousClass001.A1D(objA00, AbstractC93724aA.A00(56), sbA0k);
                        throw AnonymousClass001.A0L(sbA0k.toString());
                    }
                    addNativeList((NativeList) objA00);
                }
            }
        }
    }

    private native void addBoolean(boolean z);

    private native void addDouble(double d);

    private native void addInt(long j);

    private native void addNativeList(NativeList nativeList);

    private native void addNativeMap(NativeMap nativeMap);

    private native void addNull();

    private native void addString(String str);

    public static native HybridData initHybridData();

    public native List consumeList();

    public NativeList(HybridData hybridData) {
        this.mHybridData = hybridData;
    }
}
