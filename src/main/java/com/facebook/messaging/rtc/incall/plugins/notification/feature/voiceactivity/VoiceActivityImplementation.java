package com.facebook.messaging.rtc.incall.plugins.notification.feature.voiceactivity;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165607oQ;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C188518uc;
import p000X.C18P;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class VoiceActivityImplementation extends AbstractC199529br {
    public final C273418w A00;
    public final C273418w A01;
    public final C188518uc A02;
    public final Context A03;
    public final FbUserSession A04;

    public VoiceActivityImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A03 = context;
        this.A04 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A00 = AbstractC165607oQ.A0T(fbUserSession);
        this.A02 = new C188518uc(this, 14);
    }
}
