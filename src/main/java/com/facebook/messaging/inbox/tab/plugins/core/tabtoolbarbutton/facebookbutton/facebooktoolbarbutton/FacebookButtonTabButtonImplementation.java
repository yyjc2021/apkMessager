package com.facebook.messaging.inbox.tab.plugins.core.tabtoolbarbutton.facebookbutton.facebooktoolbarbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C42281tR;
import p000X.C45611zV;
import p000X.C45621zW;
import p000X.C45631zX;
import p000X.C45641zY;

/* loaded from: classes2.dex */
public final class FacebookButtonTabButtonImplementation {
    public final FbUserSession A00;
    public final C45641zY A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public FacebookButtonTabButtonImplementation(FbUserSession fbUserSession, Context context) {
        this.A00 = fbUserSession;
        C273418w c273418wA00 = C273318u.A00(98361);
        this.A03 = c273418wA00;
        this.A02 = C273318u.A00(67716);
        this.A05 = C273518x.A00(101210);
        this.A06 = C273518x.A00(68120);
        this.A04 = C273518x.A00(67417);
        C45611zV c45611zV = (C45611zV) c273418wA00.A00.get();
        C42281tR c42281tR = (C42281tR) C272118f.A01(67417);
        this.A01 = new C45641zY(context, (C45631zX) this.A02.A00.get(), (C45621zW) C272118f.A01(67738), c42281tR, c45611zV);
    }
}
