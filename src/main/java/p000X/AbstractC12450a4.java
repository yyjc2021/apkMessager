package p000X;

import com.facebook.analytics.appstatelogger.foregroundstate.EntityAppState$ForegroundInit;
import com.facebook.errorreporting.lacrima.common.asl.aslnative.AppStateLoggerNative;

/* renamed from: X.0a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC12450a4 {
    public static C22790tx A00;
    public static final Object A02 = AnonymousClass001.A0S();
    public static final Object A01 = new EntityAppState$ForegroundInit();

    public static void A00(Object obj) {
        synchronized (A02) {
            C22790tx c22790tx = A00;
            if (c22790tx == null) {
                C18960nH.A0F("lacrima", "GlobalAppState.setAppStateCallback wasn't called?");
                return;
            }
            C22800u2 c22800u2 = c22790tx.A00;
            C19740oc c19740oc = c22800u2.A0A;
            if (c19740oc.A0E || c19740oc.A0F) {
                return;
            }
            if (c22800u2.A0E != null && AppStateLoggerNative.sAppStateLoggerNativeInited && AppStateLoggerNative.isShuttingDownNative()) {
                return;
            }
            synchronized (c22800u2.A0N) {
                Object obj2 = A01;
                if (obj == obj2 && c22800u2.A04) {
                    return;
                }
                C12430a1 c12430a1 = c22800u2.A07;
                Integer num = C0RG.A01;
                c12430a1.A04(num, obj);
                C20650qH c20650qH = c22800u2.A0C;
                if (c20650qH != null) {
                    c20650qH.A04(num, obj);
                }
                c22800u2.A05(null, C0RG.A00, null, false);
                C20910ql c20910ql = c22800u2.A0D;
                if (c20910ql != null) {
                    if (obj != obj2 || c22800u2.A0O) {
                        c20910ql.A01(obj == obj2 ? 1 : 3);
                    }
                }
            }
        }
    }

    public static void A01(Object obj) {
        synchronized (A02) {
            C22790tx c22790tx = A00;
            if (c22790tx == null) {
                C18960nH.A0F("lacrima", "GlobalAppState.setAppStateCallback wasn't called?");
                return;
            }
            C22800u2 c22800u2 = c22790tx.A00;
            C19740oc c19740oc = c22800u2.A0A;
            if (c19740oc.A0E || c19740oc.A0F) {
                return;
            }
            if (c22800u2.A0E != null && AppStateLoggerNative.sAppStateLoggerNativeInited && AppStateLoggerNative.isShuttingDownNative()) {
                return;
            }
            synchronized (c22800u2.A0N) {
                C12430a1 c12430a1 = c22800u2.A07;
                Integer num = C0RG.A1G;
                c12430a1.A04(num, obj);
                C20650qH c20650qH = c22800u2.A0C;
                if (c20650qH != null) {
                    c20650qH.A04(num, obj);
                }
                c22800u2.A05(null, C0RG.A00, null, false);
            }
        }
    }
}
