package com.facebook.messaging.montage.plugins.quickreplydataloader.montagepill;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C137476cL;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class MontagePillQuickReplyDataLoaderImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C137476cL A03;
    public final Context A04;

    public MontagePillQuickReplyDataLoaderImplementation(Context context, FbUserSession fbUserSession, C137476cL c137476cL) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C24750yX.A0G(c137476cL, 3);
        this.A04 = context;
        this.A00 = fbUserSession;
        this.A03 = c137476cL;
        this.A01 = C273318u.A00(163885);
        this.A02 = C273318u.A01(context, 163886);
    }
}
