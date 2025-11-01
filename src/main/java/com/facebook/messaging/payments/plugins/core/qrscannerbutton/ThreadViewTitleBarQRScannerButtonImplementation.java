package com.facebook.messaging.payments.plugins.core.qrscannerbutton;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C60U;

/* loaded from: classes5.dex */
public final class ThreadViewTitleBarQRScannerButtonImplementation {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C60U A04;
    public final ThreadViewColorScheme A05;

    @NeverInline
    public ThreadViewTitleBarQRScannerButtonImplementation(Context context, FbUserSession fbUserSession, C60U c60u, ThreadViewColorScheme threadViewColorScheme) {
        AbstractC165637oT.A1P(context, threadViewColorScheme, fbUserSession);
        this.A00 = context;
        this.A05 = threadViewColorScheme;
        this.A04 = c60u;
        this.A01 = fbUserSession;
        this.A02 = AbstractC165607oQ.A0M();
        this.A03 = C273518x.A00(131740);
    }
}
