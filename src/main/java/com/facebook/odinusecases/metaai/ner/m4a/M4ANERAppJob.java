package com.facebook.odinusecases.metaai.ner.m4a;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C46107LqW;
import p000X.C5GU;
import p000X.MWV;
import p000X.N25;
import p000X.Nt6;

/* loaded from: classes9.dex */
public final class M4ANERAppJob {
    public final C273418w A01 = C273518x.A00(67028);
    public final C273418w A00 = C273318u.A00(67032);

    /* JADX WARN: Removed duplicated region for block: B:33:0x010e A[Catch: all -> 0x0123, TryCatch #0 {all -> 0x0123, blocks: (B:3:0x0008, B:5:0x000e, B:6:0x001a, B:8:0x0044, B:9:0x0052, B:11:0x0061, B:13:0x0067, B:14:0x0072, B:16:0x00a1, B:17:0x00aa, B:19:0x00bb, B:21:0x00bf, B:22:0x00c5, B:23:0x00cc, B:25:0x00d7, B:27:0x00f5, B:29:0x00f9, B:30:0x00ff, B:33:0x010e, B:32:0x0107, B:37:0x011e, B:38:0x0122), top: B:42:0x0008, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession) {
        int i;
        Nt6 nt6;
        Context contextA00;
        FbNetworkManager fbNetworkManager;
        C02M.A05("M4ANERAppJob.downloadModelAndInitializeNer", 738228507);
        try {
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance == null) {
                throw AnonymousClass001.A0O();
            }
            C5GU c5gu = new C5GU(qPLInstance, 652098223);
            c5gu.A00();
            try {
                nt6 = new Nt6(fbUserSession);
                c5gu.A01("memory_check_start");
                contextA00 = FbInjector.A00();
                fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
                c5gu.A03(AnonymousClass000.A00(75), fbNetworkManager.A0H());
            } catch (Exception e) {
                c5gu.A04(false, e.getMessage());
            }
            if (fbNetworkManager.A0R()) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) nt6.A00;
                if (mobileConfigUnsafeContext.Ac4(2378184487706893270L) || !fbNetworkManager.A0Q()) {
                    C24750yX.A0F(contextA00);
                    C24750yX.A0G(contextA00, 0);
                    ActivityManager activityManagerA0C = AbstractC165637oT.A0C(contextA00);
                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                    activityManagerA0C.getMemoryInfo(memoryInfo);
                    long j = memoryInfo.availMem / 1048576;
                    c5gu.A02("available_memory", j);
                    c5gu.A01("memory_check_end");
                    if (j < mobileConfigUnsafeContext.AxI(72622953469641948L)) {
                        c5gu.A04(false, "not_enough_memory");
                        i = -291173995;
                    } else {
                        C46107LqW c46107LqWA00 = ((MWV) AbstractC29061Hl.A06(fbUserSession, 132601)).A00(c5gu);
                        if (!c46107LqWA00.A02) {
                            String strA00 = c46107LqWA00.A01;
                            if (strA00 == null) {
                                strA00 = AbstractC93724aA.A00(1136);
                            }
                            c5gu.A04(false, strA00);
                            i = 115029252;
                        } else if (mobileConfigUnsafeContext.Ac4(2378184487707220953L)) {
                            C46107LqW c46107LqWA01 = ((N25) AbstractC29061Hl.A06(fbUserSession, 132713)).A01(C24750yX.A07(nt6));
                            c5gu.A01(AbstractC93724aA.A00(1111));
                            if (c46107LqWA01.A02) {
                                c5gu.A04(true, null);
                                i = 1915047434;
                            } else {
                                String strA002 = c46107LqWA01.A01;
                                if (strA002 == null) {
                                    strA002 = AbstractC93724aA.A00(1394);
                                }
                                c5gu.A04(false, strA002);
                                i = 2117945515;
                            }
                        }
                    }
                } else {
                    c5gu.A04(false, AbstractC93724aA.A00(1415));
                    i = 961632770;
                }
            } else {
                c5gu.A04(false, AbstractC93724aA.A00(1418));
                i = 4857601;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1031530834);
            throw th;
        }
    }
}
