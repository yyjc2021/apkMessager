package com.facebook.messaging.rtc.plugins.inbox.threaditemdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.EnumC35341fo;

/* loaded from: classes2.dex */
public final class RtcThreadItemDataImpl {
    public final FbUserSession A00;
    public final C273418w A01;
    public final EnumC35341fo A02;
    public final Context A03;

    public RtcThreadItemDataImpl(Context context, FbUserSession fbUserSession, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(enumC35341fo, 2);
        C24750yX.A0G(fbUserSession, 3);
        this.A03 = context;
        this.A02 = enumC35341fo;
        this.A00 = fbUserSession;
        this.A01 = C273318u.A00(67489);
    }
}
