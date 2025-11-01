package com.facebook.messaging.business.plugins.suggestasyoutype.disclosure;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C18N;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C41664JlN;
import p000X.C4GU;

/* loaded from: classes8.dex */
public final class SAYTDisclosureBanner {
    public static final C28051Cd A06 = C41664JlN.A02;
    public C4GU A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final Context A05;

    public SAYTDisclosureBanner(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A05 = context;
        this.A02 = C18N.A0L();
        this.A03 = C273318u.A00(115339);
        this.A04 = C273318u.A00(115338);
    }
}
