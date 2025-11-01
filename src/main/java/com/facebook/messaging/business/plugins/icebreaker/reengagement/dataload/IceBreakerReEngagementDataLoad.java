package com.facebook.messaging.business.plugins.icebreaker.reengagement.dataload;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.C180548eO;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class IceBreakerReEngagementDataLoad {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final C180548eO A05;
    public final Context A06;

    public IceBreakerReEngagementDataLoad(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18Q.A0J(1, context, fbUserSession, c180548eO, threadKey);
        this.A06 = context;
        this.A01 = fbUserSession;
        this.A05 = c180548eO;
        this.A04 = threadKey;
        this.A02 = C273318u.A01(context, 83114);
        this.A03 = C273318u.A00(67879);
    }
}
