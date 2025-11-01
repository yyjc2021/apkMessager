package com.facebook.common.chipset;

import com.facebook.jni.HybridData;
import java.util.HashMap;
import java.util.Map;
import p000X.AnonymousClass001;
import p000X.C20050pB;

/* loaded from: classes4.dex */
public final class ChipsetInfoUtil {
    public static final ChipsetInfoUtil THE_ONE;
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("chipset");
        THE_ONE = new ChipsetInfoUtil();
    }

    public static native HybridData initHybrid();

    private native String[] nativeGetCpuinfoInfo();

    private native String[] nativeGetIsaInfo();

    private native String[] nativeGetOpenCLInfo();

    private native String[] nativeGetOpenGLInfo();

    private native String[] nativeGetVulkanInfo();

    public Map getCpuinfoInfo() {
        String[] strArrNativeGetCpuinfoInfo = nativeGetCpuinfoInfo();
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < strArrNativeGetCpuinfoInfo.length; i += 2) {
            mapA0w.put(strArrNativeGetCpuinfoInfo[i], strArrNativeGetCpuinfoInfo[i + 1]);
        }
        return mapA0w;
    }

    public Map getIsaInfo() {
        String[] strArrNativeGetIsaInfo = nativeGetIsaInfo();
        HashMap mapA0w = AnonymousClass001.A0w();
        if (strArrNativeGetIsaInfo != null) {
            for (int i = 0; i < strArrNativeGetIsaInfo.length; i += 2) {
                mapA0w.put(strArrNativeGetIsaInfo[i], strArrNativeGetIsaInfo[i + 1]);
            }
        }
        return mapA0w;
    }

    public Map getOpenCLInfo() {
        String[] strArrNativeGetOpenCLInfo = nativeGetOpenCLInfo();
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < strArrNativeGetOpenCLInfo.length; i += 2) {
            mapA0w.put(strArrNativeGetOpenCLInfo[i], strArrNativeGetOpenCLInfo[i + 1]);
        }
        return mapA0w;
    }

    public Map getOpenGLInfo() {
        String[] strArrNativeGetOpenGLInfo = nativeGetOpenGLInfo();
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < strArrNativeGetOpenGLInfo.length; i += 2) {
            mapA0w.put(strArrNativeGetOpenGLInfo[i], strArrNativeGetOpenGLInfo[i + 1]);
        }
        return mapA0w;
    }

    public Map getVulkanInfo() {
        String[] strArrNativeGetVulkanInfo = nativeGetVulkanInfo();
        HashMap mapA0w = AnonymousClass001.A0w();
        for (int i = 0; i < strArrNativeGetVulkanInfo.length; i += 2) {
            mapA0w.put(strArrNativeGetVulkanInfo[i], strArrNativeGetVulkanInfo[i + 1]);
        }
        return mapA0w;
    }
}
