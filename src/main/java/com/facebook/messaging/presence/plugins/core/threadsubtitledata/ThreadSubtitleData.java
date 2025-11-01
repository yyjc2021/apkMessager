package com.facebook.messaging.presence.plugins.core.threadsubtitledata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC165637oT;
import p000X.AbstractC29061Hl;
import p000X.C180548eO;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C56K;
import p000X.C79H;
import p000X.GvD;

/* loaded from: classes7.dex */
public final class ThreadSubtitleData {
    public C56K A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadKey A05;
    public final C180548eO A06;
    public final Context A07;

    public ThreadSubtitleData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        AbstractC165637oT.A1P(context, fbUserSession, c180548eO);
        this.A07 = context;
        this.A01 = fbUserSession;
        this.A05 = threadKey;
        this.A06 = c180548eO;
        this.A04 = C273318u.A00(99973);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 65584);
        this.A02 = C273518x.A00(16644);
        this.A00 = C56K.A08;
        ((C79H) C273418w.A0D(this.A04)).A00 = new GvD(this, 3);
    }
}
