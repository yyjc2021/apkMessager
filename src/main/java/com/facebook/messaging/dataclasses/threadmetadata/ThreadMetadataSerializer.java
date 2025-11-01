package com.facebook.messaging.dataclasses.threadmetadata;

import com.facebook.pando.TreeWithGraphQL;
import p000X.AbstractC47274MfN;
import p000X.C02M;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class ThreadMetadataSerializer {
    static {
        C02M.A05("ThreadMetadataSerializer.loadLibrary", -943557503);
        C20050pB.loadLibrary("pandoblobserializerjni");
        C20050pB.loadLibrary("pando-jni");
        C02M.A00(-1181566678);
    }

    public static native TreeWithGraphQL fromJSONString(String str);

    public static ThreadMetadata fromString(String str) {
        int i;
        C02M.A05("ThreadMetadataSerializer.fromString", -2094093226);
        ThreadMetadata threadMetadata = null;
        if (str == null) {
            i = 435925200;
        } else {
            try {
                TreeWithGraphQL treeWithGraphQLFromJSONString = fromJSONString(str);
                if (treeWithGraphQLFromJSONString == null) {
                    i = -911614009;
                } else {
                    threadMetadata = new ThreadMetadata(treeWithGraphQLFromJSONString);
                    i = 320813458;
                }
            } catch (Throwable th) {
                C02M.A00(-1210478868);
                throw th;
            }
        }
        C02M.A00(i);
        return threadMetadata;
    }

    public static native void init();

    public static native String toJSONString(TreeWithGraphQL treeWithGraphQL);

    public static String toString(ThreadMetadata threadMetadata) {
        C02M.A05("ThreadMetadataSerializer.toString", 1908040832);
        if (threadMetadata == null) {
            C02M.A00(655447919);
            return null;
        }
        try {
            String jSONString = toJSONString(AbstractC47274MfN.A00(threadMetadata));
            C02M.A00(-1194892495);
            return jSONString;
        } catch (Throwable th) {
            C02M.A00(-2013540444);
            throw th;
        }
    }
}
