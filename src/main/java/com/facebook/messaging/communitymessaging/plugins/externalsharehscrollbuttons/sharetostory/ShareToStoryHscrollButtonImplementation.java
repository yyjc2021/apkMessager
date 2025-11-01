package com.facebook.messaging.communitymessaging.plugins.externalsharehscrollbuttons.sharetostory;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BBN;
import p000X.C18O;
import p000X.C1E6;
import p000X.C273418w;
import p000X.C28530DcK;
import p000X.C84783ws;
import p000X.C84793wt;

/* loaded from: classes6.dex */
public final class ShareToStoryHscrollButtonImplementation {
    public FbUserSession A00;
    public C273418w A01;
    public ThreadSummary A02;
    public MigColorScheme A03;
    public String A04;
    public String A05;

    public static final void A00(Context context, FbUserSession fbUserSession, ShareToStoryHscrollButtonImplementation shareToStoryHscrollButtonImplementation, String str, String str2, String str3, String str4, String str5) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("community_id", str);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BBN.class, null, "CommunityDisplayInfoQuery", null, "fbandroid", null, -1197882219, 0, 2362943555L, 2362943555L, false, true));
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        C1E6.A0D(new C28530DcK(context, fbUserSession, shareToStoryHscrollButtonImplementation, str2, str3, str, str4, str5), AbstractC93744aC.A0T(fbUserSession, c84793wtA0F));
    }
}
