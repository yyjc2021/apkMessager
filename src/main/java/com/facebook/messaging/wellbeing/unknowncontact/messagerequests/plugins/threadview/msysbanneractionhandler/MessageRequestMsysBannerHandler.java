package com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.msysbanneractionhandler;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.C273418w;
import p000X.C4D0;
import p000X.EN0;
import p000X.EnumC28011By;

/* loaded from: classes6.dex */
public final class MessageRequestMsysBannerHandler {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public ThreadKey A04;
    public ThreadSummary A05;
    public String A06;
    public C4D0 A07;

    public static final void A00(MessageRequestMsysBannerHandler messageRequestMsysBannerHandler) {
        EnumC28011By enumC28011By;
        EN0 en0 = (EN0) C273418w.A0D(messageRequestMsysBannerHandler.A02);
        ThreadKey threadKey = messageRequestMsysBannerHandler.A04;
        ThreadSummary threadSummary = messageRequestMsysBannerHandler.A05;
        if (threadSummary == null || (enumC28011By = threadSummary.A0c) == null) {
            enumC28011By = EnumC28011By.A0S;
        }
        en0.A03(enumC28011By, threadKey, messageRequestMsysBannerHandler.A06);
    }
}
