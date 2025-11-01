package com.facebook.jni;

import java.util.ArrayList;
import p000X.C17950lL;

/* loaded from: classes.dex */
public class CpuCapabilitiesJni {
    public static native boolean nativeDeviceSupportsNeon();

    public static native boolean nativeDeviceSupportsVFPFP16();

    public static native boolean nativeDeviceSupportsX86();

    public static native ArrayList nativeGetArmFeatures();

    static {
        C17950lL.loadLibrary("fb");
    }
}
