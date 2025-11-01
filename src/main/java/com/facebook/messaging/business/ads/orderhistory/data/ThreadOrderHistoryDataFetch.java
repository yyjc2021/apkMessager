package com.facebook.messaging.business.ads.orderhistory.data;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import p000X.AbstractC93764aE;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C34871Ggm;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.FEZ;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class ThreadOrderHistoryDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A01;
    public FEZ A02;
    public C1279360w A03;

    public static ThreadOrderHistoryDataFetch create(C1279360w c1279360w, FEZ fez) {
        ThreadOrderHistoryDataFetch threadOrderHistoryDataFetch = new ThreadOrderHistoryDataFetch();
        threadOrderHistoryDataFetch.A03 = c1279360w;
        threadOrderHistoryDataFetch.A00 = fez.A00;
        threadOrderHistoryDataFetch.A01 = fez.A01;
        threadOrderHistoryDataFetch.A02 = fez;
        return threadOrderHistoryDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A03;
        String str = this.A00;
        String str2 = this.A01;
        AbstractC93764aE.A13(c1279360w, str, str2);
        C34871Ggm c34871Ggm = new C34871Ggm();
        GraphQlQueryParamSet graphQlQueryParamSet = c34871Ggm.A01;
        graphQlQueryParamSet.A06("pageID", str);
        graphQlQueryParamSet.A06("userID", str2);
        graphQlQueryParamSet.A05("buyer_hub_orders_paginating_first", 20);
        return C1281561t.A01(c1279360w, C139956go.A01(c1279360w, new C152567Br(null, c34871Ggm)));
    }
}
