package com.facebook.messaging.business.ads.orderhistory.data;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C24750yX;
import p000X.C34872Ggn;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.FEY;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class UserInboxOrderHistoryDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;
    public FEY A01;
    public C1279360w A02;

    public static UserInboxOrderHistoryDataFetch create(C1279360w c1279360w, FEY fey) {
        UserInboxOrderHistoryDataFetch userInboxOrderHistoryDataFetch = new UserInboxOrderHistoryDataFetch();
        userInboxOrderHistoryDataFetch.A02 = c1279360w;
        userInboxOrderHistoryDataFetch.A00 = fey.A00;
        userInboxOrderHistoryDataFetch.A01 = fey;
        return userInboxOrderHistoryDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A02;
        String str = this.A00;
        C24750yX.A0I(c1279360w, str);
        C34872Ggn c34872Ggn = new C34872Ggn();
        GraphQlQueryParamSet graphQlQueryParamSet = c34872Ggn.A01;
        graphQlQueryParamSet.A06("userID", str);
        graphQlQueryParamSet.A05("buyer_hub_orders_paginating_first", 20);
        return C1281561t.A01(c1279360w, C139956go.A01(c1279360w, new C152567Br(null, c34872Ggn)));
    }
}
