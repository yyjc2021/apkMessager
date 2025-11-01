package com.facebook.messaging.presence.plugins.core.communitythreadsubtitledata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mci.PrivacyContext;
import p000X.AbstractC165607oQ;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.C180548eO;
import p000X.C187208rO;
import p000X.C18M;
import p000X.C18O;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C30265EFs;
import p000X.C48272Au;
import p000X.C9Ss;
import p000X.F7b;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes5.dex */
public final class CommunityPresenceThreadSubtitleData {
    public boolean A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final ThreadKey A07;
    public final C180548eO A08;
    public final C9Ss A09;
    public final Context A0A;

    public CommunityPresenceThreadSubtitleData(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C180548eO c180548eO) {
        C18O.A1M(context, 1, c180548eO);
        this.A0A = context;
        this.A01 = fbUserSession;
        this.A07 = threadKey;
        this.A08 = c180548eO;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 98489);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A03 = AbstractC93734aB.A0d();
        this.A06 = C273518x.A00(68574);
        this.A02 = AbstractC93734aB.A0W();
        this.A09 = new C9Ss(this);
    }

    public static final void A00(ThreadKey threadKey, CommunityPresenceThreadSubtitleData communityPresenceThreadSubtitleData) {
        F7b f7b = (F7b) C273418w.A0D(communityPresenceThreadSubtitleData.A04);
        Long lA12 = AbstractC165607oQ.A12(threadKey);
        PrivacyContext privacyContextA00 = ((C48272Au) C273418w.A0D(communityPresenceThreadSubtitleData.A06)).A00(C18M.A00(264));
        C187208rO c187208rO = new C187208rO(communityPresenceThreadSubtitleData, 20);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7b.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, c187208rO);
        if (interfaceExecutorC879147rARm.CtE(new C30265EFs(f7b, mailboxFutureImplA06, privacyContextA00, lA12, 1))) {
            return;
        }
        mailboxFutureImplA06.cancel(false);
    }
}
