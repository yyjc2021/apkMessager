package com.facebook.messaging.rtc.incall.plugins.notification.feature.screensharing;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;
import p000X.AbstractC199529br;
import p000X.AbstractC29061Hl;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C187098rB;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class ScreenSharingImplementation extends AbstractC199529br {
    public Function0 A00;
    public final Context A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final String A05;
    public final C0K4 A06;

    public ScreenSharingImplementation(Context context, FbUserSession fbUserSession, String str) {
        C18Q.A0W(context, fbUserSession, str);
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A05 = str;
        this.A04 = C273318u.A01(context, 66826);
        this.A06 = C187098rB.A00(C0RG.A0C, this, 12);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 66850);
    }
}
