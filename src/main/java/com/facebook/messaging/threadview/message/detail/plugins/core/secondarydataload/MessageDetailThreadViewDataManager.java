package com.facebook.messaging.threadview.message.detail.plugins.core.secondarydataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.message.detail.plugins.core.secondarydataload.MessageDetailThreadViewDataManager;
import p000X.AbstractC90674Kz;
import p000X.AnonymousClass977;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60P;
import p000X.C6TO;
import p000X.C97D;
import p000X.OV1;

/* loaded from: classes5.dex */
public final class MessageDetailThreadViewDataManager {
    public C60P A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final C180548eO A05;
    public final C97D A06;
    public final AnonymousClass977 A07;
    public final C6TO A08;
    public final Context A09;
    public final AbstractC90674Kz A0A;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.977] */
    public MessageDetailThreadViewDataManager(Context context, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, fbUserSession, c180548eO, abstractC90674Kz);
        C24750yX.A0G(threadKey, 5);
        this.A09 = context;
        this.A01 = fbUserSession;
        this.A05 = c180548eO;
        this.A0A = abstractC90674Kz;
        this.A04 = threadKey;
        this.A08 = (C6TO) abstractC90674Kz.A00(67529);
        this.A03 = C273518x.A00(68618);
        this.A02 = C273318u.A00(83048);
        this.A06 = new C97D(this);
        this.A07 = new OV1() { // from class: X.977
            @Override // p000X.OV1
            public void CSm(C6CQ c6cq) {
                String strA0g;
                ThreadSummary threadSummary;
                ThreadKey threadKey2;
                MessageDetailThreadViewDataManager messageDetailThreadViewDataManager = this.A00;
                messageDetailThreadViewDataManager.A05.A01(C6CQ.class, c6cq);
                C60P c60p = messageDetailThreadViewDataManager.A00;
                Long lValueOf = null;
                if (C2TH.A07(c60p != null ? c60p.A02 : null)) {
                    return;
                }
                C22724AqU c22724AqU = (C22724AqU) C273418w.A0D(messageDetailThreadViewDataManager.A02);
                String strA0g2 = C18O.A0g(messageDetailThreadViewDataManager.A04);
                C60P c60p2 = messageDetailThreadViewDataManager.A00;
                if (c60p2 == null || (threadSummary = c60p2.A02) == null || (threadKey2 = threadSummary.A0g) == null) {
                    strA0g = null;
                    if (c60p2 != null) {
                    }
                    c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, strA0g, String.valueOf(lValueOf), strA0g2, null, AbstractC93724aA.A00(398), "thread_view", "seen_count_rendered", null, null, AbstractC93754aD.A0y("seen_count_number", String.valueOf(c6cq.A01), C18N.A17("mid", c6cq.A02))));
                }
                strA0g = C18O.A0g(threadKey2);
                ThreadSummary threadSummary2 = c60p2.A02;
                if (threadSummary2 != null) {
                    lValueOf = Long.valueOf(threadSummary2.A06);
                }
                c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, strA0g, String.valueOf(lValueOf), strA0g2, null, AbstractC93724aA.A00(398), "thread_view", "seen_count_rendered", null, null, AbstractC93754aD.A0y("seen_count_number", String.valueOf(c6cq.A01), C18N.A17("mid", c6cq.A02))));
            }
        };
    }
}
