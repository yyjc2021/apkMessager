package com.facebook.messaging.communitymessaging.plugins.communitynavigation.threadsettingsrow;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC10200Or;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22362AkN;
import p000X.AnonymousClass001;
import p000X.C122035or;
import p000X.C18O;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.EnumC35341fo;
import p000X.GA2;

/* loaded from: classes7.dex */
public final class CommunityNavigationThreadSettingsRow {
    public static final long A06 = AbstractC165607oQ.A06(CommunityNavigationThreadSettingsRow.class);
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public ThreadSummary A03;
    public MigColorScheme A04;
    public C33901cz A05;

    public static final void A00(FbUserSession fbUserSession, CommunityNavigationThreadSettingsRow communityNavigationThreadSettingsRow) {
        C122035or c122035or = (C122035or) C272118f.A01(98402);
        ThreadSummary threadSummary = communityNavigationThreadSettingsRow.A03;
        String strA10 = AbstractC22362AkN.A10(threadSummary);
        String strA0y = AbstractC22353AkE.A0y(threadSummary);
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, strA10, strA0y, C18O.A0g(threadSummary.A0i), null, "visit_community_button", "thread_settings", "return_from_thread_to_community", null, null, null));
        ((GA2) C273418w.A0D(communityNavigationThreadSettingsRow.A02)).A00(fbUserSession, EnumC35341fo.A06, strA0y, "visit_community_button");
        if (strA10 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC10200Or.A09(communityNavigationThreadSettingsRow.A00, c122035or.A08(strA10, strA0y, "visit_community_button"));
    }
}
