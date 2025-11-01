package com.facebook.messaging.msys.thread.xma.plugins.externallinkshare.metadata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C6DJ;

/* loaded from: classes4.dex */
public final class ExternalLinkShareXmaMetadata {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C6DJ A04;

    @NeverInline
    public ExternalLinkShareXmaMetadata(Context context, FbUserSession fbUserSession, C6DJ c6dj) {
        C18Q.A0W(c6dj, fbUserSession, context);
        this.A04 = c6dj;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = C273518x.A00(68528);
        this.A03 = C273518x.A00(147894);
    }
}
