package com.facebook.common.dextricks;

import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC10760Rg;
import p000X.AbstractC16560id;
import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public final class Mlog {
    public static final String TAG = "DexLibLoader";
    public static final boolean VERBOSE = true;

    public static void assertThat(boolean z, String str, Object... objArr) {
        if (z) {
            return;
        }
        String strA00 = AbstractC16560id.A00(str, objArr);
        Log.e(TAG, strA00);
        throw AnonymousClass001.A0J(AbstractC10760Rg.A0k(TAG, ": ", strA00));
    }

    @NeverInline
    /* renamed from: e */
    public static void m56e(Throwable th, String str, Object... objArr) {
        Log.e(TAG, AbstractC16560id.A00(str, objArr), th);
    }

    /* renamed from: d */
    public static void m54d(Throwable th, String str, Object... objArr) {
    }

    /* renamed from: i */
    public static void m58i(Throwable th, String str, Object... objArr) {
    }

    /* renamed from: v */
    public static void m60v(Throwable th, String str, Object... objArr) {
    }

    @NeverInline
    /* renamed from: w */
    public static void m62w(Throwable th, String str, Object... objArr) {
        AbstractC16560id.A03(TAG, str, objArr, th);
    }

    /* renamed from: e */
    public static void m55e(String str, Object... objArr) {
        AbstractC16560id.A02(TAG, str, objArr);
    }

    /* renamed from: w */
    public static void m61w(String str, Object... objArr) {
        AbstractC16560id.A03(TAG, str, objArr);
    }

    /* renamed from: d */
    public static void m53d(String str, Object... objArr) {
    }

    /* renamed from: i */
    public static void m57i(String str, Object... objArr) {
    }

    /* renamed from: v */
    public static void m59v(String str, Object... objArr) {
    }
}
