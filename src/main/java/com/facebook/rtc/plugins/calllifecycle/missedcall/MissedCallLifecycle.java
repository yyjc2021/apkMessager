package com.facebook.rtc.plugins.calllifecycle.missedcall;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C80113nm;

/* loaded from: classes5.dex */
public final class MissedCallLifecycle {
    public C80113nm A00;
    public Function0 A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final Context A09;

    public MissedCallLifecycle(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A09 = context;
        this.A02 = fbUserSession;
        this.A04 = C273518x.A00(131160);
        this.A08 = C273518x.A00(100737);
        this.A06 = AbstractC29061Hl.A00(context, fbUserSession, 66446);
        this.A05 = C273318u.A00(147971);
        this.A03 = C273318u.A00(67833);
        this.A07 = C273518x.A00(66506);
    }
}
