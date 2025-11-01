package com.facebook.profilo.config.p098v2;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes.dex */
public class ConfigParser {
    public final HybridData mHybridData;

    public static native HybridData initHybrid(String str);

    public native Config parseConfig();

    static {
        C20050pB.loadLibrary("profilo_configjni");
    }

    public ConfigParser(String str) {
        this.mHybridData = initHybrid(str);
    }
}
