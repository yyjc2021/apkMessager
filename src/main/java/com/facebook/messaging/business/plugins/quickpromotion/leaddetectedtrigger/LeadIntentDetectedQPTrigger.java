package com.facebook.messaging.business.plugins.quickpromotion.leaddetectedtrigger;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import p000X.AbstractC29061Hl;
import p000X.AbstractC62092re;
import p000X.AbstractC63362tn;
import p000X.C18P;
import p000X.C18Q;
import p000X.C46257Lv9;
import p000X.C4GJ;
import p000X.InterfaceExecutorC879147r;
import p000X.L8H;
import p000X.LBQ;
import p000X.OTw;

/* loaded from: classes9.dex */
public final class LeadIntentDetectedQPTrigger {
    public AbstractC63362tn A00;
    public final FbUserSession A01;
    public final Context A02;
    public final ThreadKey A03;

    public LeadIntentDetectedQPTrigger(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18Q.A0W(context, threadKey, fbUserSession);
        this.A02 = context;
        this.A03 = threadKey;
        this.A01 = fbUserSession;
    }

    public static final void A00(LeadIntentDetectedQPTrigger leadIntentDetectedQPTrigger, OTw oTw) {
        C46257Lv9 c46257Lv9 = new C46257Lv9((C4GJ) AbstractC29061Hl.A06(leadIntentDetectedQPTrigger.A01, 16585));
        long jA0w = leadIntentDetectedQPTrigger.A03.A0w();
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c46257Lv9.mMailboxApiHandleMetaProvider.ARm(0);
        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new LBQ(7, jA0w, c46257Lv9, mailboxFutureImplA04), false);
        L8H.A00(mailboxFutureImplA04, oTw, 2);
    }
}
