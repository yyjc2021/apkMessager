package com.facebook.messaging.rtc.incall.plugins.notification.feature.audioevents;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165607oQ;
import p000X.AbstractC199529br;
import p000X.C188518uc;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class AudioEventsImplementation extends AbstractC199529br {
    public boolean A00;
    public final Context A01;
    public final C273418w A02;
    public final C188518uc A03;
    public final FbUserSession A04;

    public AudioEventsImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = context;
        this.A04 = fbUserSession;
        this.A02 = AbstractC165607oQ.A0T(fbUserSession);
        this.A03 = new C188518uc(this, 12);
    }
}
