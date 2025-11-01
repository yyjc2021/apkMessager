package com.facebook.messaging.msys.thread.wellbeing.plugins.unsend.bannercta;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DM;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C37781kC;
import p000X.C48272Au;
import p000X.C48c;
import p000X.C49639Nrz;
import p000X.C49653Nsn;
import p000X.C49654Nso;
import p000X.C49655Nsp;
import p000X.C5S3;
import p000X.C82Y;
import p000X.InterfaceExecutorC879147r;
import p000X.L7P;

/* loaded from: classes9.dex */
public final class UnsendBannerCTAHandlerImplementation {
    public Context A00;
    public FbUserSession A01;
    public ThreadKey A02;

    public static final void A00(UnsendBannerCTAHandlerImplementation unsendBannerCTAHandlerImplementation, long j) {
        ThreadKey threadKey = unsendBannerCTAHandlerImplementation.A02;
        if (!threadKey.A19()) {
            if (threadKey.A1S()) {
                C82Y c82y = (C82Y) AbstractC272018e.A05(67958);
                c82y.A01();
                ThreadKey threadKey2 = unsendBannerCTAHandlerImplementation.A02;
                if (threadKey2 != null) {
                    C48c c48cA0A = C273418w.A0A(c82y.A00);
                    C28051Cd c28051Cd = C1DM.A4D;
                    C18N.A1I(c48cA0A, C5S3.A04(threadKey2), false);
                    return;
                }
                return;
            }
            return;
        }
        ((C37781kC) AbstractC29061Hl.A06(unsendBannerCTAHandlerImplementation.A01, 65700)).A0I(C49653Nsn.A00, j);
        MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(unsendBannerCTAHandlerImplementation.A01, 82439);
        C49654Nso c49654Nso = C49654Nso.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c49654Nso);
        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new L7P(mailboxFeature, mailboxFutureImplA06, 3), false);
        PrivacyContext privacyContextA00 = ((C48272Au) C272118f.A01(68574)).A00("876431843082365");
        C49655Nsp c49655Nsp = C49655Nsp.A00;
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(mailboxFeature, 0);
        MailboxFutureImpl mailboxFutureImplA062 = AbstractC62092re.A06(interfaceExecutorC879147rA0P, c49655Nsp);
        if (interfaceExecutorC879147rA0P.CtE(new C49639Nrz(2, mailboxFutureImplA062, mailboxFeature, privacyContextA00))) {
            return;
        }
        mailboxFutureImplA062.cancel(false);
    }
}
