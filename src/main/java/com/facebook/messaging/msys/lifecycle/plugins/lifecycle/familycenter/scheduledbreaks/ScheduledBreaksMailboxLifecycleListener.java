package com.facebook.messaging.msys.lifecycle.plugins.lifecycle.familycenter.scheduledbreaks;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.C187678sK;
import p000X.C18N;
import p000X.C18P;
import p000X.C22414AlE;
import p000X.C22463Am3;
import p000X.C22493AmX;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C8u0;
import p000X.InterfaceC76223ei;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes5.dex */
public final class ScheduledBreaksMailboxLifecycleListener {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final InterfaceC76223ei A03;

    @NeverInline
    public ScheduledBreaksMailboxLifecycleListener(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = AbstractC29061Hl.A02(fbUserSession, 66145);
        this.A03 = new C8u0(this, 1);
    }

    public static final void A00(ScheduledBreaksMailboxLifecycleListener scheduledBreaksMailboxLifecycleListener, boolean z) {
        FbUserSession fbUserSession = scheduledBreaksMailboxLifecycleListener.A01;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67934);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession, 69476);
        C273418w c273418wA0L = C18N.A0L();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C187678sK(mailboxFeature, mailboxFutureImplA04, 8), false);
        mailboxFutureImplA04.addResultCallback(new C22493AmX(5, c273418wA0L, scheduledBreaksMailboxLifecycleListener, c273418wA02, z));
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
        C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P, new C22414AlE(mailboxFeature, mailboxFutureImplA042, 1), false);
        mailboxFutureImplA042.addResultCallback(new C22463Am3(c273418wA0L, c273418wA02, 60));
    }
}
