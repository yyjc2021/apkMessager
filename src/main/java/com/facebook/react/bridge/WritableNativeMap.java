package com.facebook.react.bridge;

import p000X.C0OO;
import p000X.C24750yX;
import p000X.InterfaceC55540Rk8;
import p000X.InterfaceC55702Rn3;
import p000X.InterfaceC56171RxB;

/* loaded from: classes10.dex */
public final class WritableNativeMap extends ReadableNativeMap implements InterfaceC56171RxB {
    public WritableNativeMap() {
        initHybrid();
    }

    private final native void initHybrid();

    private final native void mergeNativeMap(ReadableNativeMap readableNativeMap);

    private final native void putNativeArray(String str, ReadableNativeArray readableNativeArray);

    private final native void putNativeMap(String str, ReadableNativeMap readableNativeMap);

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A00(InterfaceC55702Rn3 interfaceC55702Rn3, String str) {
        boolean z;
        C24750yX.A0G(str, 0);
        if (interfaceC55702Rn3 != null) {
            z = interfaceC55702Rn3 instanceof ReadableNativeArray;
        }
        C0OO.A02(z, "Illegal type provided");
        putNativeArray(str, (ReadableNativeArray) interfaceC55702Rn3);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(InterfaceC55540Rk8 interfaceC55540Rk8, String str) {
        boolean z;
        C24750yX.A0G(str, 0);
        if (interfaceC55540Rk8 != null) {
            z = interfaceC55540Rk8 instanceof ReadableNativeMap;
        }
        C0OO.A02(z, "Illegal type provided");
        putNativeMap(str, (ReadableNativeMap) interfaceC55540Rk8);
    }

    public native void putBoolean(String str, boolean z);

    public native void putDouble(String str, double d);

    public native void putInt(String str, int i);

    public native void putLong(String str, long j);

    public native void putNull(String str);

    public native void putString(String str, String str2);
}
