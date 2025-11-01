package com.facebook.video.prefetch.integration.launcher;

import com.facebook.auth.usersession.FbUserSession;
import p000X.ARM;
import p000X.AVQ;
import p000X.AVR;
import p000X.C0NX;
import p000X.C18N;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C207579tA;
import p000X.C208449vM;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;

/* loaded from: classes5.dex */
public final class VideoGraphQLRecordPostProcessor {
    public static final C208449vM Companion = new C208449vM();
    public static final C0NX unexpectedEventReporter = C18P.A0X();
    public static final C273418w videoPrefetchProfileHelper$delegate = C273518x.A00(69570);

    public static final void process(String str, String str2, String str3, String str4, boolean z) {
        C208449vM c208449vM = Companion;
        C24750yX.A0G(str, 0);
        C18Q.A0W(str2, str3, str4);
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (C18N.A1X(C1CO.A03(), 72340649562740384L)) {
            C273418w c273418wA00 = C273318u.A00(16419);
            C273418w.A0E(c273418wA00).execute(new AVR(fbUserSessionA02, str, str2, str3, str4, z));
            return;
        }
        C24750yX.A0G(fbUserSessionA02, 1);
        if (!str4.equals("newsfeed_feed_story") || !C18N.A1X(C1CO.A03(), 72340649565820593L)) {
            c208449vM.A00(fbUserSessionA02, str, str2, str3, str4, z);
            return;
        }
        C207579tA c207579tA = (C207579tA) C272118f.A01(69449);
        c207579tA.A01.execute(new ARM(c207579tA, new AVQ(fbUserSessionA02, str, str2, str3, str4, z)));
    }
}
