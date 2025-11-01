package com.facebook.errorreporting.lacrima.common.check;

import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC19630oQ;
import p000X.AnonymousClass001;
import p000X.C0EL;
import p000X.C20500pw;

/* loaded from: classes.dex */
public abstract class DirectReports {
    public static boolean A00;

    public static void A01(String str, String str2) {
        A03(null, null, null, null, str, str2, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String A00(String str) {
        if (A00) {
            switch (str.hashCode()) {
                case -650531544:
                    if (str.equals("android_large_anr_app_death")) {
                        return "android_large_anr";
                    }
                    break;
                case 1288731213:
                    if (str.equals("android_large_java_app_death")) {
                        return "android_large_java";
                    }
                    break;
                case 1964439497:
                    if (str.equals("android_critical_java_app_death")) {
                        return "android_critical_java";
                    }
                    break;
                case 2142212140:
                    if (str.equals("android_critical_anr_app_death")) {
                        return "android_critical_anr";
                    }
                    break;
            }
        }
        return str;
    }

    public static void A02(String str, String str2, String str3, String str4, String str5, String str6, Throwable th) {
        HashMap mapA0w = AnonymousClass001.A0w();
        C20500pw.A02(AbstractC19630oQ.A5K, C0EL.A01(th), mapA0w);
        C20500pw.A03(str, str2, str3, str4, mapA0w);
        C20500pw.A04(str5, str6, mapA0w);
        C20500pw.A00().A06("android_large_soft_error", mapA0w);
    }

    @NeverInline
    public static void A03(String str, String str2, String str3, String str4, String str5, String str6, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (map != null) {
            mapA0w.putAll(map);
        }
        C20500pw.A03(str, str2, str3, str4, mapA0w);
        C20500pw.A04(str5, str6, mapA0w);
        C20500pw.A00().A06("android_large_soft_error", mapA0w);
    }

    public static void A04(String str, String str2, String str3, String str4, Throwable th, Map map) {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(map);
        C20500pw.A03(str, str2, str3, str4, mapA0w);
        C20500pw.A02(AbstractC19630oQ.A4k, "j", mapA0w);
        if (th != null) {
            C20500pw.A02(AbstractC19630oQ.A6n, C0EL.A01(th), mapA0w);
        }
        C20500pw.A00().A06("android_critical_java", mapA0w);
        C20500pw.A05(mapA0w);
        C20500pw.A00().A06("android_large_java", mapA0w);
    }
}
