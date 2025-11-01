package com.facebook.messaging.rtc.incall.plugins.notification.feature.effect.interactive;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C1919392p;
import p000X.C193729Cj;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class InteractiveEffectNotificationFeature extends AbstractC199529br {
    public final Context A00;
    public final FbUserSession A01;
    public final C193729Cj A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C1919392p A06;

    public InteractiveEffectNotificationFeature(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66438);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 67687);
        this.A05 = C273318u.A01(context, 66826);
        this.A02 = new C193729Cj(this, 1);
        this.A06 = new C1919392p(this);
    }
}
