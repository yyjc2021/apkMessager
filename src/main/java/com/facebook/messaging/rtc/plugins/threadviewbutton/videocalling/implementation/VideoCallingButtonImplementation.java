package com.facebook.messaging.rtc.plugins.threadviewbutton.videocalling.implementation;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60U;

/* loaded from: classes5.dex */
public final class VideoCallingButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A06;
    public final C273418w A0A;
    public final ThreadKey A0B;
    public final NavigationTrigger A0C;
    public final C60U A0D;
    public final String A0E;
    public final C273418w A08 = C273318u.A00(66873);
    public final C273418w A04 = C273318u.A00(67294);
    public final C273418w A09 = C273518x.A00(100108);
    public final C273418w A05 = C273318u.A00(100203);
    public final C273418w A03 = C273318u.A00(68454);
    public final C273418w A02 = C273518x.A00(131187);
    public final C273418w A07 = C273318u.A00(66967);

    public VideoCallingButtonImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, NavigationTrigger navigationTrigger, C60U c60u, String str) {
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A0B = threadKey;
        this.A0D = c60u;
        this.A0C = navigationTrigger;
        this.A0E = str;
        this.A06 = C273318u.A01(context, 69059);
        this.A0A = C273318u.A01(context, 66965);
    }
}
