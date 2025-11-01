package com.facebook.messaging.communitymessaging.plugins.requesttojoin.requesttojoinchatheader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AnonymousClass001;
import p000X.C140206hE;
import p000X.C273418w;
import p000X.C27639Cz9;
import p000X.C2JG;
import p000X.EBw;

/* loaded from: classes6.dex */
public final class RequestToJoinChatHeaderImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public EBw A04;
    public ThreadSummary A05;
    public MigColorScheme A06;
    public ParcelableSecondaryData A07;
    public List A08;

    public static final void A00(C2JG c2jg, RequestToJoinChatHeaderImplementation requestToJoinChatHeaderImplementation, boolean z) {
        C27639Cz9 c27639Cz9 = (C27639Cz9) AbstractC272018e.A05(83078);
        FbUserSession fbUserSession = requestToJoinChatHeaderImplementation.A01;
        ThreadSummary threadSummary = requestToJoinChatHeaderImplementation.A05;
        if (threadSummary == null) {
            throw AnonymousClass001.A0O();
        }
        ((C140206hE) C273418w.A0D(c27639Cz9.A00)).A01(null, AbstractC22352AkD.A0b(threadSummary).A0w(), z);
        AbstractC22355AkG.A1P(c2jg, z);
        if (!z) {
            c27639Cz9.A03(fbUserSession, CommunityMemberListSource.A0L, threadSummary.A06, AbstractC22360AkL.A09(threadSummary.A0g));
        }
        AbstractC22358AkJ.A0b(requestToJoinChatHeaderImplementation.A03).A05(fbUserSession, threadSummary, z);
    }
}
