package com.facebook.messaging.rtc.incall.plugins.notification.feature.avatar;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C9RG;

/* loaded from: classes5.dex */
public final class AvatarImplementation extends AbstractC199529br {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C9RG A05;

    public AvatarImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66475);
        this.A02 = C273318u.A01(context, 66769);
        this.A04 = C273318u.A00(16396);
        this.A05 = new C9RG(this, 4);
    }
}
