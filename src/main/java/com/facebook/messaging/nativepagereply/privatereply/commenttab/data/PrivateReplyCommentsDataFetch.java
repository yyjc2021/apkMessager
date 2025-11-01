package com.facebook.messaging.nativepagereply.privatereply.commenttab.data;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.AbstractC272018e;
import p000X.AnonymousClass066;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C34877Ggs;
import p000X.C4XT;
import p000X.D38;
import p000X.ECK;
import p000X.EnumC680238d;
import p000X.FE2;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class PrivateReplyCommentsDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public FE2 A01;
    public C1279360w A02;

    public static PrivateReplyCommentsDataFetch create(C1279360w c1279360w, FE2 fe2) {
        PrivateReplyCommentsDataFetch privateReplyCommentsDataFetch = new PrivateReplyCommentsDataFetch();
        privateReplyCommentsDataFetch.A02 = c1279360w;
        privateReplyCommentsDataFetch.A00 = fe2.A00;
        privateReplyCommentsDataFetch.A01 = fe2;
        return privateReplyCommentsDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A02;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0I(c1279360w, fbUserSession);
        AnonymousClass066.A04(C18P.A1O());
        String str = ((FbUserSessionImpl) fbUserSession).A00;
        ((D38) C1C7.A02(null, fbUserSession, 83034)).A02.clear();
        AbstractC272018e.A05(68103);
        C34877Ggs c34877Ggs = new C34877Ggs();
        GraphQlQueryParamSet graphQlQueryParamSet = c34877Ggs.A01;
        graphQlQueryParamSet.A06("pageID", str);
        graphQlQueryParamSet.A06("commType", C18O.A0k(C1CO.A08(), 36888743961298739L));
        C152567Br c152567Br = new C152567Br(null, c34877Ggs);
        c152567Br.A04 = C1CL.A02(fbUserSession);
        return ECK.A0h(c1279360w, c152567Br, 367103207806489L);
    }
}
