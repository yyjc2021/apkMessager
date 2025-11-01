package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.mrlimit.composerblock;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC165607oQ;
import p000X.C18O;
import p000X.C273318u;
import p000X.C273418w;

/* loaded from: classes5.dex */
public final class MrLimitComposerBlockBannerImplementation {
    public static String A07;
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final ThreadSummary A05;
    public final String A06;

    public MrLimitComposerBlockBannerImplementation(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, String str) {
        C18O.A1M(context, 1, str);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A05 = threadSummary;
        this.A06 = str;
        this.A03 = AbstractC165607oQ.A0N();
        this.A04 = C273318u.A00(68298);
        this.A02 = C273318u.A01(context, 66203);
    }
}
