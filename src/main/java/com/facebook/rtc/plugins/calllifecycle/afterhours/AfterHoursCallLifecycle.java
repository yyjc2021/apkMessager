package com.facebook.rtc.plugins.calllifecycle.afterhours;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class AfterHoursCallLifecycle {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public AfterHoursCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(67833);
        this.A03 = C273318u.A00(67836);
        this.A05 = C273318u.A00(99502);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66039);
        this.A06 = C273318u.A01(context, 69059);
    }
}
