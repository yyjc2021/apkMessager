package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.supervision;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.C187208rO;
import p000X.C187678sK;
import p000X.C18N;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C8u0;
import p000X.ECE;
import p000X.InterfaceC76223ei;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes2.dex */
public final class SupervisionEdgeMailboxLifecycleListener {
    public final Context A00;
    public final C273418w A01;
    public final InterfaceC76223ei A02;
    public final FbUserSession A03;

    @NeverInline
    public SupervisionEdgeMailboxLifecycleListener(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A03 = fbUserSession;
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A02 = new C8u0(this, 2);
    }

    public static final void A00(SupervisionEdgeMailboxLifecycleListener supervisionEdgeMailboxLifecycleListener) {
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(supervisionEdgeMailboxLifecycleListener.A03, 69476);
        SharedPreferences sharedPreferences = supervisionEdgeMailboxLifecycleListener.A00.getSharedPreferences(ECE.A00(88), 0);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C187678sK(mailboxFeature, mailboxFutureImplA04, 7), false);
        mailboxFutureImplA04.addResultCallback(new C187208rO(sharedPreferences, 14));
    }
}
