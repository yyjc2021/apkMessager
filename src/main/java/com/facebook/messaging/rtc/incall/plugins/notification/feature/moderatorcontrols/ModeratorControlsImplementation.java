package com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC165607oQ;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C18P;
import p000X.C1919492q;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class ModeratorControlsImplementation extends AbstractC199529br {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C1919492q A0A;

    public ModeratorControlsImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 66074);
        this.A08 = AbstractC165607oQ.A0K();
        this.A06 = C273318u.A01(context, 66826);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 68187);
        this.A03 = AbstractC165607oQ.A0S(fbUserSession);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A04 = C273318u.A01(context, 66204);
        this.A0A = new C1919492q(fbUserSession, this);
    }
}
