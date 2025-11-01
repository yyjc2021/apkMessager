package com.facebook.messaging.rtc.incall.plugins.notification.feature.raisehand;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC1929398j;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187098rB;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C9RM;

/* loaded from: classes5.dex */
public final class RaiseHandImplementation extends AbstractC199529br {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final AbstractC1929398j A07;
    public final C0K4 A08;

    public RaiseHandImplementation(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A06 = C273318u.A00(16396);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 65714);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66503);
        this.A08 = C187098rB.A00(C0RG.A0C, this, 11);
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 69439);
        this.A07 = new C9RM(this, 3);
    }
}
