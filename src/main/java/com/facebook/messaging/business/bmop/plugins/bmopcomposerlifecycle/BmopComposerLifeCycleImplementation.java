package com.facebook.messaging.business.bmop.plugins.bmopcomposerlifecycle;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28051Cd;
import p000X.C4JC;

/* loaded from: classes4.dex */
public final class BmopComposerLifeCycleImplementation {
    public LithoView A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C28051Cd A04;
    public final Context A05;

    public BmopComposerLifeCycleImplementation(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A05 = context;
        this.A01 = fbUserSession;
        this.A02 = C273518x.A00(16424);
        this.A03 = C273518x.A00(65663);
        C4JC c4jcA06 = C1DM.A2S.A06("bmop/red_dot_enabled");
        C24750yX.A0C(c4jcA06);
        this.A04 = (C28051Cd) c4jcA06;
    }
}
