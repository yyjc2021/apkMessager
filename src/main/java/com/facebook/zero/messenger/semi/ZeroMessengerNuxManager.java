package com.facebook.zero.messenger.semi;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.zero.messenger.free.AutoMessengerNuxActivity;
import com.facebook.zero.messenger.optin.p120ui.ZeroMessengerOptinActivity;
import com.facebook.zero.messenger.semi.activity.ZeroMessengerNuxActivity;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import p000X.AbstractC10200Or;
import p000X.AbstractC165597oP;
import p000X.AbstractC272018e;
import p000X.AbstractC36434HSp;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C3K5;
import p000X.C40691qE;
import p000X.C48198Mvn;
import p000X.C49946O5f;
import p000X.HXU;
import p000X.InterfaceC879347t;
import p000X.L7Y;
import p000X.QGR;

/* loaded from: classes2.dex */
public final class ZeroMessengerNuxManager {
    public InterfaceC879347t A00;
    public final C273418w A05 = C273518x.A00(16691);
    public final C273418w A01 = C273518x.A00(16702);
    public final C273418w A02 = C273518x.A00(65752);
    public final C273418w A03 = C273518x.A00(148196);
    public final QuickPerformanceLogger A06 = (QuickPerformanceLogger) C272118f.A01(16494);
    public final AtomicLong A04 = new AtomicLong(0);

    private final int A00(Integer num, String str, int i) {
        String str2;
        int iNextInt = new Random().nextInt();
        QuickPerformanceLogger quickPerformanceLogger = this.A06;
        quickPerformanceLogger.markerStart(i, iNextInt);
        quickPerformanceLogger.markerPoint(i, iNextInt, "nux_flow_start");
        switch (num.intValue()) {
            case 0:
                str2 = "FROM_TOKEN_FETCH";
                break;
            case 1:
                str2 = "FROM_APP_INIT";
                break;
            default:
                str2 = "FROM_INBOX_LIFECYCLE";
                break;
        }
        quickPerformanceLogger.markerPoint(i, iNextInt, str2);
        quickPerformanceLogger.markerAnnotate(i, iNextInt, AbstractC165597oP.A00(103), str);
        return iNextInt;
    }

    public static final C40691qE A01(ZeroMessengerNuxManager zeroMessengerNuxManager) {
        return (C40691qE) zeroMessengerNuxManager.A05.A00.get();
    }

    private final void A02(Context context, Integer num, String str, String str2) {
        AtomicLong atomicLong = this.A04;
        C273418w.A0G(this.A02);
        atomicLong.set(System.currentTimeMillis());
        Intent intentA0E = C18N.A0E(context, ZeroMessengerOptinActivity.class);
        intentA0E.putExtra(AbstractC36434HSp.A00(44), String.valueOf(A00(num, str, 238958692)));
        intentA0E.putExtra("extra_feature", str);
        intentA0E.putExtra(AbstractC36434HSp.A00(302), str2);
        AbstractC10200Or.A09(context, intentA0E);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r13v0 com.facebook.zero.messenger.semi.ZeroMessengerNuxManager) */
    /* JADX WARN: Removed duplicated region for block: B:65:0x003b A[Catch: all -> 0x016c, TryCatch #0 {, blocks: (B:53:0x0001, B:55:0x0005, B:58:0x000e, B:60:0x001d, B:62:0x0029, B:65:0x003b, B:67:0x003f, B:70:0x0052, B:72:0x005e, B:74:0x0064, B:75:0x008f, B:76:0x0094, B:78:0x00a1, B:80:0x00ad, B:82:0x00b9, B:86:0x00f0, B:88:0x00fc, B:89:0x0100, B:91:0x010c, B:93:0x0128, B:83:0x00be, B:85:0x00c4, B:56:0x000a), top: B:99:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0052 A[Catch: all -> 0x016c, TryCatch #0 {, blocks: (B:53:0x0001, B:55:0x0005, B:58:0x000e, B:60:0x001d, B:62:0x0029, B:65:0x003b, B:67:0x003f, B:70:0x0052, B:72:0x005e, B:74:0x0064, B:75:0x008f, B:76:0x0094, B:78:0x00a1, B:80:0x00ad, B:82:0x00b9, B:86:0x00f0, B:88:0x00fc, B:89:0x0100, B:91:0x010c, B:93:0x0128, B:83:0x00be, B:85:0x00c4, B:56:0x000a), top: B:99:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00be A[Catch: all -> 0x016c, PHI: r4
      0x00be: PHI (r4v3 java.lang.String) = (r4v2 java.lang.String), (r4v4 java.lang.String) binds: [B:77:0x009f, B:79:0x00ab] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:53:0x0001, B:55:0x0005, B:58:0x000e, B:60:0x001d, B:62:0x0029, B:65:0x003b, B:67:0x003f, B:70:0x0052, B:72:0x005e, B:74:0x0064, B:75:0x008f, B:76:0x0094, B:78:0x00a1, B:80:0x00ad, B:82:0x00b9, B:86:0x00f0, B:88:0x00fc, B:89:0x0100, B:91:0x010c, B:93:0x0128, B:83:0x00be, B:85:0x00c4, B:56:0x000a), top: B:99:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A03(FbUserSession fbUserSession, ZeroMessengerNuxManager zeroMessengerNuxManager, Integer num) {
        Intent intentA0E;
        synchronized (zeroMessengerNuxManager) {
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            if (contextA00 != null && !((Boolean) AbstractC272018e.A05(66281)).booleanValue()) {
                AtomicLong atomicLong = zeroMessengerNuxManager.A04;
                long j = atomicLong.get();
                if (j != 0) {
                    C273418w.A0G(zeroMessengerNuxManager.A02);
                    if (System.currentTimeMillis() - j >= 4000) {
                        if (num == C0RG.A0C) {
                            if (C18N.A1V(C1DO.A07, C1CO.A08(), 36310632784069614L)) {
                                if (!A01(zeroMessengerNuxManager).A06("auto_messenger_nux")) {
                                    String str = "semi_free_messenger_nux";
                                    if (!A01(zeroMessengerNuxManager).A06("semi_free_messenger_nux")) {
                                        str = "free_messenger_nux";
                                        if (A01(zeroMessengerNuxManager).A06("free_messenger_nux")) {
                                            if (!C18P.A1P(66281)) {
                                                C273418w.A0G(zeroMessengerNuxManager.A02);
                                                atomicLong.set(System.currentTimeMillis());
                                                intentA0E = C18N.A0E(contextA00, ZeroMessengerNuxActivity.class);
                                                intentA0E.putExtra("extra_feature", str);
                                                intentA0E.putExtra(AbstractC36434HSp.A00(44), String.valueOf(zeroMessengerNuxManager.A00(num, str, 238947887)));
                                                AbstractC10200Or.A09(contextA00, intentA0E);
                                            }
                                        } else if (A01(zeroMessengerNuxManager).A06("semi_free_messenger_nux_optin")) {
                                            zeroMessengerNuxManager.A02(contextA00, num, "semi_free_messenger_nux_optin", "semi_free_messenger_nux");
                                        } else if (A01(zeroMessengerNuxManager).A06("free_messenger_nux_optin")) {
                                            zeroMessengerNuxManager.A02(contextA00, num, "free_messenger_nux_optin", "free_messenger_nux");
                                        } else if (A01(zeroMessengerNuxManager).A05("free_messenger_optout_nux")) {
                                            QGR qgr = (QGR) C273418w.A0D(zeroMessengerNuxManager.A03);
                                            C24750yX.A0G(fbUserSession, 0);
                                            C0M4 c0m4 = qgr.A00.A00;
                                            if (((C40691qE) c0m4.get()).A06("free_messenger_optout_nux")) {
                                                Context contextA002 = FbInjector.A00();
                                                C24750yX.A0F(contextA002);
                                                HXU.A00(contextA002);
                                                C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
                                                HashMap mapA0w = AnonymousClass001.A0w();
                                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                                HashMap mapA0w3 = AnonymousClass001.A0w();
                                                new BitSet(0);
                                                HashMap mapA01 = C3K5.A01(mapA0w);
                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                HashMap mapA0w4 = AnonymousClass001.A0w();
                                                mapA0w4.putAll(mapA0w3);
                                                L7Y.A02(contextA002, c49946O5f, "com.bloks.www.bloks.zero.free_messenger_optout_nux", arrayListA0t, mapA0w4, mapA0w2, mapA01);
                                                ((C40691qE) c0m4.get()).A01("free_messenger_optout_nux");
                                            }
                                        }
                                    }
                                } else if (!C18P.A1P(66281)) {
                                    C273418w.A0G(zeroMessengerNuxManager.A02);
                                    atomicLong.set(System.currentTimeMillis());
                                    intentA0E = C18N.A0E(contextA00, AutoMessengerNuxActivity.class);
                                    intentA0E.putExtra(AbstractC36434HSp.A00(44), String.valueOf(zeroMessengerNuxManager.A00(num, "auto_messenger_nux", 238951010)));
                                    intentA0E.putExtra("nux_feature", "auto_messenger_nux");
                                    AbstractC10200Or.A09(contextA00, intentA0E);
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
