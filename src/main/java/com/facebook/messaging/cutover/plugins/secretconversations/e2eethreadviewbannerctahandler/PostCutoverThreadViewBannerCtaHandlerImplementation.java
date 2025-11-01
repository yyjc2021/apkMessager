package com.facebook.messaging.cutover.plugins.secretconversations.e2eethreadviewbannerctahandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;
import p000X.C139736gO;
import p000X.C21188ABs;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2BR;
import p000X.OBS;

/* loaded from: classes9.dex */
public final class PostCutoverThreadViewBannerCtaHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C139736gO A04;
    public ThreadKey A05;

    @NeverInline
    public static final void A00(PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation, ThreadSummary threadSummary, Function1 function1) {
        C2BR c2br = (C2BR) C273318u.A05(postCutoverThreadViewBannerCtaHandlerImplementation.A00, 66826);
        UserKey userKeyA00 = UserKey.A00(threadSummary.A1Z);
        C24750yX.A0F(userKeyA00);
        c2br.A01(userKeyA00).A01(new C21188ABs(function1, 1));
    }

    public static final void A01(PostCutoverThreadViewBannerCtaHandlerImplementation postCutoverThreadViewBannerCtaHandlerImplementation, Function1 function1) {
        C273418w.A0E(postCutoverThreadViewBannerCtaHandlerImplementation.A03).execute(new OBS(postCutoverThreadViewBannerCtaHandlerImplementation, function1));
    }
}
