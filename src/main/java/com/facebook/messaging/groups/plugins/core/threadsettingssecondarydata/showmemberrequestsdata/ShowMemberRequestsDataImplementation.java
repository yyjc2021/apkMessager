package com.facebook.messaging.groups.plugins.core.threadsettingssecondarydata.showmemberrequestsdata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC22357AkI;
import p000X.AbstractC62092re;
import p000X.AbstractC93764aE;
import p000X.C18P;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34131G8i;
import p000X.C49639Nrz;
import p000X.InterfaceC76223ei;
import p000X.InterfaceExecutorC879147r;
import p000X.L8H;
import p000X.LCY;

/* loaded from: classes9.dex */
public final class ShowMemberRequestsDataImplementation {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final ThreadKey A04;
    public final C34131G8i A05;
    public final InterfaceC76223ei A06;
    public final AtomicBoolean A07;
    public final Context A08;

    public ShowMemberRequestsDataImplementation(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C34131G8i c34131G8i) {
        AbstractC93764aE.A0k(1, context, c34131G8i, fbUserSession);
        this.A08 = context;
        this.A04 = threadKey;
        this.A05 = c34131G8i;
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(67425);
        this.A03 = C273318u.A00(66870);
        this.A01 = C273518x.A00(16398);
        this.A06 = new LCY(this, 1);
        this.A07 = new AtomicBoolean();
    }

    public static final void A00(ShowMemberRequestsDataImplementation showMemberRequestsDataImplementation) {
        MailboxFeature mailboxFeatureA0Z = AbstractC22357AkI.A0Z(showMemberRequestsDataImplementation.A03);
        Long lValueOf = Long.valueOf(showMemberRequestsDataImplementation.A04.A04);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeatureA0Z.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C49639Nrz(3, mailboxFutureImplA04, mailboxFeatureA0Z, lValueOf), false);
        mailboxFutureImplA04.addResultCallback(C273418w.A0E(showMemberRequestsDataImplementation.A01), new L8H(showMemberRequestsDataImplementation, 5));
    }
}
