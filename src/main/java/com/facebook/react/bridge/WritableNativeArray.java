package com.facebook.react.bridge;

import p000X.AnonymousClass001;
import p000X.InterfaceC55540Rk8;
import p000X.InterfaceC55702Rn3;
import p000X.InterfaceC56170RxA;

/* loaded from: classes10.dex */
public final class WritableNativeArray extends ReadableNativeArray implements InterfaceC56170RxA {
    public WritableNativeArray() {
        initHybrid();
    }

    private final native void initHybrid();

    private final native void pushNativeArray(ReadableNativeArray readableNativeArray);

    private final native void pushNativeMap(ReadableNativeMap readableNativeMap);

    public void A00(InterfaceC55702Rn3 interfaceC55702Rn3) {
        if (interfaceC55702Rn3 != null && !(interfaceC55702Rn3 instanceof ReadableNativeArray)) {
            throw AnonymousClass001.A0P("Illegal type provided");
        }
        pushNativeArray((ReadableNativeArray) interfaceC55702Rn3);
    }

    public void A01(InterfaceC55540Rk8 interfaceC55540Rk8) {
        if (interfaceC55540Rk8 != null && !(interfaceC55540Rk8 instanceof ReadableNativeMap)) {
            throw AnonymousClass001.A0P("Illegal type provided");
        }
        pushNativeMap((ReadableNativeMap) interfaceC55540Rk8);
    }

    public native void pushBoolean(boolean z);

    public native void pushDouble(double d);

    public native void pushInt(int i);

    public native void pushLong(long j);

    public native void pushNull();

    public native void pushString(String str);
}
