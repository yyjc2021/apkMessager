package com.meta.wearable.warp.core.utils.logging;

import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93764aE;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.InterfaceC55592Rkz;

/* loaded from: classes10.dex */
public final class WarpLog {
    public static final Companion Companion = new Companion();
    public static InterfaceC55592Rkz _logger;
    public static boolean elevateLogs;

    public static final /* synthetic */ InterfaceC55592Rkz access$get_logger$cp() {
        return null;
    }

    /* renamed from: d */
    public static final void m468d(String str, String str2) {
        Companion.m478d(str, str2);
    }

    /* renamed from: e */
    public static final void m469e(String str, String str2) {
        Companion.m479e(str, str2);
    }

    public static final void enableNativeLogExport() {
        HeraNativeLoader.load();
        nativeEnableNativeLogExport();
    }

    /* renamed from: i */
    public static final void m473i(String str, String str2) {
        Companion.m483i(str, str2);
    }

    public static final native void nativeEnableNativeLogExport();

    /* renamed from: v */
    public static final void m474v(String str, String str2) {
    }

    /* renamed from: w */
    public static final void m475w(String str, String str2) {
        Companion.m485w(str, str2);
    }

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ void e$default(Companion companion, String str, String str2, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                th = null;
            }
            companion.m480e(str, str2, th);
        }

        private final void nativeEnableNativeLogExport() {
            WarpLog.nativeEnableNativeLogExport();
        }

        public static /* synthetic */ void w$default(Companion companion, String str, String str2, Throwable th, int i, Object obj) {
            if ((i & 4) != 0) {
                th = null;
            }
            companion.m486w(str, str2, th);
        }

        @NeverInline
        /* renamed from: d */
        public final void m478d(String str, String str2) {
            C24750yX.A0G(str, 0);
            if (C18960nH.A01.BYv(3) || !WarpLog.elevateLogs) {
                return;
            }
            C18960nH.A0F(str, str2);
        }

        /* renamed from: e */
        public final void m479e(String str, String str2) {
            C24750yX.A0G(str, 0);
            C18960nH.A0Q(str, null, str2);
        }

        public final void enableNativeLogExport() {
            HeraNativeLoader.load();
            WarpLog.nativeEnableNativeLogExport();
        }

        @NeverInline
        /* renamed from: i */
        public final void m483i(String str, String str2) {
            C24750yX.A0G(str, 0);
            if (C18960nH.A01.BYv(4) || !WarpLog.elevateLogs) {
                return;
            }
            C18960nH.A0F(str, str2);
        }

        public final void setExternalLogger(InterfaceC55592Rkz interfaceC55592Rkz) {
            C24750yX.A0G(interfaceC55592Rkz, 0);
            WarpLog._logger = interfaceC55592Rkz;
        }

        /* renamed from: v */
        public final void m484v(String str, String str2) {
        }

        /* renamed from: w */
        public final void m485w(String str, String str2) {
            C24750yX.A0G(str, 0);
            C18960nH.A0I(str, str2, null);
        }

        public Companion() {
        }

        public static /* synthetic */ void e$default(Companion companion, String str, Throwable th, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                th = null;
            }
            companion.m482e(str, th, str2);
        }

        public static /* synthetic */ void w$default(Companion companion, String str, Throwable th, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                th = null;
            }
            companion.m487w(str, th, str2);
        }

        @NeverInline
        /* renamed from: e */
        public final void m481e(String str, String str2, String... strArr) {
            AbstractC93764aE.A13(str, str2, strArr);
            C18960nH.A0N(str, str2, Arrays.copyOf(strArr, strArr.length));
        }

        @NeverInline
        /* renamed from: w */
        public final void m486w(String str, String str2, Throwable th) {
            C24750yX.A0G(str, 0);
            C18960nH.A0I(str, str2, th);
        }

        /* renamed from: e */
        public final void m480e(String str, String str2, Throwable th) {
            C24750yX.A0G(str, 0);
            C18960nH.A0Q(str, th, str2);
        }

        /* renamed from: w */
        public final void m487w(String str, Throwable th, String str2) {
            C24750yX.A0G(str, 0);
            C18960nH.A0R(str, th, str2);
        }

        /* renamed from: e */
        public final void m482e(String str, Throwable th, String str2) {
            C24750yX.A0G(str, 0);
            C18960nH.A0Q(str, th, str2);
        }
    }

    /* renamed from: e */
    public static final void m470e(String str, String str2, Throwable th) {
        Companion.m480e(str, str2, th);
    }

    /* renamed from: w */
    public static final void m476w(String str, String str2, Throwable th) {
        Companion.m486w(str, str2, th);
    }

    /* renamed from: e */
    public static final void m471e(String str, String str2, String... strArr) {
        Companion.m481e(str, str2, strArr);
    }

    /* renamed from: w */
    public static final void m477w(String str, Throwable th, String str2) {
        Companion.m487w(str, th, str2);
    }

    /* renamed from: e */
    public static final void m472e(String str, Throwable th, String str2) {
        Companion.m482e(str, th, str2);
    }
}
