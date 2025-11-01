package com.facebook.messaging.neue.plugins.nullstate.inboxtabemptyview;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C61812rB;

/* loaded from: classes2.dex */
public final class MessengerInboxTabEmptyViewImplementation {
    public final Context A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C0K4 A05;
    public final FbUserSession A06;

    public MessengerInboxTabEmptyViewImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(context, 2);
        this.A06 = fbUserSession;
        this.A00 = context;
        this.A02 = C273518x.A00(16710);
        this.A04 = C273318u.A00(65907);
        this.A03 = C273518x.A00(98441);
        this.A01 = C273518x.A00(67656);
        this.A05 = AnonymousClass016.A00(C0RG.A01, new C61812rB(this, 14));
    }
}
