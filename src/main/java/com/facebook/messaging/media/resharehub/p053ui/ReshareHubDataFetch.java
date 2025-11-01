package com.facebook.messaging.media.resharehub.p053ui;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.media.resharehub.model.ReshareHubTabModel;
import p000X.AbstractC165597oP;
import p000X.AbstractC165637oT;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC33511Fqq;
import p000X.AbstractC93754aD;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C1Vd;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C33805Fw0;
import p000X.C34875Ggq;
import p000X.C4XT;
import p000X.C58472je;
import p000X.ECK;
import p000X.EnumC680238d;
import p000X.FE3;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class ReshareHubDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReshareHubTabModel A00;
    public FE3 A01;
    public C1279360w A02;

    public static ReshareHubDataFetch create(C1279360w c1279360w, FE3 fe3) {
        ReshareHubDataFetch reshareHubDataFetch = new ReshareHubDataFetch();
        reshareHubDataFetch.A02 = c1279360w;
        reshareHubDataFetch.A00 = fe3.A01;
        reshareHubDataFetch.A01 = fe3;
        return reshareHubDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A02;
        ReshareHubTabModel reshareHubTabModel = this.A00;
        boolean zA0V = C24750yX.A0V(c1279360w, reshareHubTabModel);
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c1279360w.A00);
        C33805Fw0 c33805Fw0 = (C33805Fw0) AbstractC272018e.A05(99618);
        String str = reshareHubTabModel.A03.value;
        AbstractC93754aD.A1N(str, fbUserSessionA0G, zA0V ? 1 : 0);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(65);
        c58472jeA0H.A0B("type", C24750yX.A07("POST"));
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(61);
        c58472jeA0H2.A0A(AbstractC165597oP.A00(41), str);
        c58472jeA0H2.A0A("query", "");
        c58472jeA0H2.A0B(AbstractC165597oP.A00(205), C24750yX.A07(c58472jeA0H));
        c58472jeA0H2.A0B(AbstractC165597oP.A00(221), C24750yX.A07("REEL"));
        c58472jeA0H2.A09("num", Integer.valueOf(C1Vd.A00(AbstractC33511Fqq.A00, C273418w.A09(c33805Fw0.A00), 100)));
        c58472jeA0H2.A0A(AbstractC22351AkC.A00(459), "SKIP");
        C34875Ggq c34875Ggq = new C34875Ggq();
        c34875Ggq.A01.A01(c58472jeA0H2, "request");
        C152567Br c152567Br = new C152567Br(null, c34875Ggq);
        c152567Br.A01(86400L);
        c152567Br.A0A = zA0V;
        return ECK.A0h(c1279360w, c152567Br, 1248360392661872L);
    }
}
