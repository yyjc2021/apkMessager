package com.facebook.growth.messaging.fbentrypoint.plugins.toolbarbutton.stories.storiesfbbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18P;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C42281tR;
import p000X.C45611zV;
import p000X.C45621zW;
import p000X.C45631zX;
import p000X.C45641zY;

/* loaded from: classes7.dex */
public final class StoriesFbButtonImplementation {
    public final FbUserSession A00;
    public final C45641zY A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public StoriesFbButtonImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A05 = context;
        this.A00 = fbUserSession;
        C273418w c273418wA00 = C273318u.A00(98361);
        this.A03 = c273418wA00;
        this.A04 = C273518x.A00(67738);
        this.A02 = C273318u.A00(67716);
        C45611zV c45611zV = (C45611zV) C273418w.A0D(c273418wA00);
        C42281tR c42281tR = (C42281tR) C272118f.A01(67417);
        this.A01 = new C45641zY(context, (C45631zX) C273418w.A0D(this.A02), (C45621zW) C273418w.A0D(this.A04), c42281tR, c45611zV);
    }
}
