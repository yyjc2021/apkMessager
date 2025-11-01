package com.facebook.messaging.notify.plugins.mute.activitybanner;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NotificationSetting;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165597oP;
import p000X.AbstractC47232Mef;
import p000X.AbstractC77253iK;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1CO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C2MA;
import p000X.C2TH;
import p000X.C33852Fwv;
import p000X.C40321pS;
import p000X.C4GU;
import p000X.C60P;
import p000X.C62112rg;
import p000X.C6YA;
import p000X.ECG;
import p000X.ECH;
import p000X.G3J;
import p000X.L77;
import p000X.LC1;
import p000X.ViewOnClickListenerC34486GaJ;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes7.dex */
public final class ThreadMutedActivityBanner {
    public C4GU A00;
    public C28051Cd A01;
    public boolean A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final ThreadKey A0D;

    public ThreadMutedActivityBanner(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, fbUserSession, threadKey);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A0D = threadKey;
        this.A0B = C273318u.A01(context, 16689);
        this.A07 = C18N.A0L();
        this.A0C = C273518x.A00(65777);
        this.A0A = C273318u.A01(context, 66318);
        this.A05 = C273318u.A01(context, 16687);
        this.A08 = ECG.A0K();
        this.A06 = C273318u.A00(98574);
        this.A09 = C273318u.A00(98642);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C60P c60p, LC1 lc1) {
        User user;
        C0M4 c0m4 = this.A0B.A00;
        if (((C40321pS) c0m4.get()).A0B(this.A04, threadKey)) {
            if (((C40321pS) c0m4.get()).A02(threadKey) == NotificationSetting.A04) {
                Context context2 = this.A03;
                if (AnonymousClass001.A1U(C273318u.A05(context2, 98399)) && AnonymousClass001.A1U(C273318u.A05(context2, 66210)) && ((L77) C273418w.A0D(this.A0C)).A0B()) {
                }
            }
        } else if (!((C33852Fwv) C273418w.A0D(this.A09)).A00 && !this.A02) {
            ThreadSummary threadSummary = c60p.A02;
            if ((threadSummary == null || threadSummary.A0U == null || !C2TH.A07(threadSummary)) && ((user = c60p.A04) == null || !user.A0D() || user.A02() == C2MA.NOT_BLOCKED)) {
                if (!ThreadKey.A0a(threadSummary != null ? threadSummary.A0i : null)) {
                    lc1.A01(new C6YA(null, new ViewOnClickListenerC34508Gag(lc1, this, 47), null, AbstractC47232Mef.A00(new ViewOnClickListenerC34486GaJ(6, fbUserSession, threadKey, c60p, lc1, this), C18N.A0t(context, 2132017938)), null, null, null, AbstractC165597oP.A00(C18N.A1X(C273418w.A09(this.A08), 36315559100426089L) ? 589 : 590), ((C40321pS) c0m4.get()).A05(fbUserSession, threadKey), ECH.A0u(context, 2132017937), null, null, 0, false));
                    G3J g3j = (G3J) C273418w.A0D(this.A06);
                    if (C18N.A1X(C273418w.A09(g3j.A03), 36318307879696090L)) {
                        long jA0B = C18N.A0B(C1CO.A08(), 36599782856332425L);
                        if (jA0B >= 0) {
                            if (jA0B == 0 || TimeUnit.MILLISECONDS.toSeconds(C273418w.A00(g3j.A00) - C273418w.A0B(g3j.A01).AxM(new C28051Cd(AbstractC10760Rg.A0k("/notifications/banner/thread/", threadKey.A0z(), "/last_impression_log_time")), 0L)) >= jA0B) {
                                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(g3j.A02), "messenger_notification_banner_events");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A7f("surface", "thread");
                                    c62112rgA0A.A7f("mute_type", "thread_mute");
                                    c62112rgA0A.A7f("action", "impression");
                                    c62112rgA0A.A7f("thread_id", threadKey.A0z());
                                    c62112rgA0A.A5q(AbstractC77253iK.A00(threadKey), "thread_type");
                                    c62112rgA0A.Beo();
                                    C18P.A13(g3j.A00.A00, C273418w.A0A(g3j.A01), new C28051Cd(AbstractC10760Rg.A0k("/notifications/banner/thread/", threadKey.A0z(), "/last_impression_log_time")));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        }
        lc1.A00();
    }
}
