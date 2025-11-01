package com.facebook.odinusecases.metaai.psi.m4a;

import android.app.ActivityManager;
import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import p000X.AbstractC18130li;
import p000X.AbstractC29061Hl;
import p000X.AbstractC44809L6o;
import p000X.AbstractC62092re;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C05E;
import p000X.C101754p6;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C44867L9g;
import p000X.C46107LqW;
import p000X.C49634Nru;
import p000X.C4GJ;
import p000X.C5GU;
import p000X.DTA;
import p000X.InterfaceExecutorC879147r;
import p000X.MWV;
import p000X.N25;
import p000X.Nt7;

/* loaded from: classes4.dex */
public final class M4APSIAppJob {
    public final C273418w A02 = C273518x.A00(67028);
    public final C273418w A01 = C273318u.A00(67032);
    public final C05E A00 = C05E.A01();
    public final C273418w A03 = C273518x.A00(65663);

    @NeverInline
    public M4APSIAppJob() {
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FbUserSession fbUserSession, C4GJ c4gj, M4APSIAppJob m4APSIAppJob, C28051Cd c28051Cd) {
        int i;
        Nt7 nt7;
        Context contextA00;
        FbNetworkManager fbNetworkManager;
        C02M.A05("M4APSIAppJob.downloadModelAndInitializePSI", 519309872);
        try {
            QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
            if (qPLInstance == null) {
                throw AnonymousClass001.A0O();
            }
            C5GU c5gu = new C5GU(qPLInstance, 723660691);
            c5gu.A00();
            try {
                nt7 = new Nt7(fbUserSession);
                c5gu.A01(AbstractC44809L6o.A00(463));
                contextA00 = FbInjector.A00();
                fbNetworkManager = (FbNetworkManager) C272118f.A01(65824);
                c5gu.A03(TraceFieldType.NetworkType, fbNetworkManager.A0H());
            } catch (Exception e) {
                c5gu.A04(false, e.getMessage());
            }
            if (!fbNetworkManager.A0R()) {
                c5gu.A04(false, "network_unavailable");
                i = -565360480;
            } else if (C18N.A1X(nt7.A01, 72342479220581178L) || !fbNetworkManager.A0Q()) {
                C24750yX.A0F(contextA00);
                C24750yX.A0G(contextA00, 0);
                Object systemService = contextA00.getSystemService("activity");
                C24750yX.A0K(systemService, AnonymousClass000.A00(140));
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
                long j = memoryInfo.availMem / 1048576;
                c5gu.A02(AnonymousClass000.A00(204), j);
                c5gu.A01(AbstractC44809L6o.A00(462));
                if (j < C18N.A0B(C1CO.A08(), 36607140136558673L)) {
                    c5gu.A04(false, AbstractC44809L6o.A00(479));
                    i = -1413246;
                } else {
                    C46107LqW c46107LqWA00 = ((MWV) AbstractC29061Hl.A06(fbUserSession, 132601)).A00(c5gu);
                    if (c46107LqWA00.A02) {
                        C46107LqW c46107LqWA01 = ((N25) AbstractC29061Hl.A06(fbUserSession, 132713)).A01(C24750yX.A07(nt7));
                        c5gu.A01("download_models_end");
                        if (c46107LqWA01.A02) {
                            C5GU c5gu2 = new C5GU(qPLInstance, 5508939);
                            c5gu2.A00();
                            C101754p6 c101754p6 = new C101754p6(c4gj);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c101754p6.mMailboxApiHandleMetaProvider.ARm(2);
                            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C49634Nru(mailboxFutureImplA04, c101754p6, 4), false);
                            mailboxFutureImplA04.addResultCallback(new C44867L9g(6, m4APSIAppJob, c5gu2, c28051Cd));
                            C101754p6 c101754p62 = new C101754p6(c4gj);
                            Long lValueOf = Long.valueOf(nt7.B0s());
                            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c101754p62, 2);
                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C44867L9g(5, lValueOf, c101754p62, mailboxFutureImplA042), false);
                            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                            int iAxI = (int) mobileConfigUnsafeContext.AxI(36607140135313481L);
                            String strBGD = mobileConfigUnsafeContext.BGD(36888615113656104L);
                            C24750yX.A0C(strBGD);
                            List listA0N = AbstractC18130li.A0N(strBGD, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
                            if (C18N.A1X(C1CO.A03(), 72342586593715095L)) {
                                boolean z = mobileConfigUnsafeContext.Ac4(36325665160714945L);
                                new C101754p6(c4gj).A02().addResultCallback(new DTA(AbstractC29061Hl.A02(fbUserSession, 83268), c4gj, m4APSIAppJob, listA0N, iAxI, z));
                                c5gu.A04(true, null);
                                i = -1993428472;
                            }
                        } else {
                            String str = c46107LqWA01.A01;
                            if (str == null) {
                                str = "model_download_failed";
                            }
                            c5gu.A04(false, str);
                            i = -24212619;
                        }
                    } else {
                        String str2 = c46107LqWA00.A01;
                        if (str2 == null) {
                            str2 = "executorch_voltron_failed";
                        }
                        c5gu.A04(false, str2);
                        i = 793702680;
                    }
                }
            } else {
                c5gu.A04(false, "network_metered");
                i = -1118964211;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-553693381);
            throw th;
        }
    }
}
