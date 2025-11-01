package com.facebook.messaging.games.extension.discovery.components;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC07670Bu;
import p000X.AbstractC16250gj;
import p000X.C1279360w;
import p000X.C1281561t;
import p000X.C130396Bp;
import p000X.C139956go;
import p000X.C152567Br;
import p000X.C24750yX;
import p000X.C34874Ggp;
import p000X.C35711Gze;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.FEb;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class GamesDiscoveryDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A01;
    public FEb A02;
    public C1279360w A03;

    public static GamesDiscoveryDataFetch create(C1279360w c1279360w, FEb fEb) {
        GamesDiscoveryDataFetch gamesDiscoveryDataFetch = new GamesDiscoveryDataFetch();
        gamesDiscoveryDataFetch.A03 = c1279360w;
        gamesDiscoveryDataFetch.A01 = fEb.A01;
        gamesDiscoveryDataFetch.A00 = fEb.A00;
        gamesDiscoveryDataFetch.A02 = fEb;
        return gamesDiscoveryDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        ImmutableList immutableListCopyOf;
        C1279360w c1279360w = this.A03;
        String str = this.A00;
        boolean z = this.A01;
        C24750yX.A0G(c1279360w, 0);
        C1281561t c1281561tA01 = null;
        if (z) {
            immutableListCopyOf = ImmutableList.copyOf((Iterable) C24750yX.A07("PRODUCTION"));
            C24750yX.A0C(immutableListCopyOf);
        } else {
            immutableListCopyOf = null;
        }
        C34874Ggp c34874Ggp = new C34874Ggp();
        GraphQlQueryParamSet graphQlQueryParamSet = c34874Ggp.A01;
        graphQlQueryParamSet.A07("rollout_states", immutableListCopyOf);
        graphQlQueryParamSet.A06("thread_jid", str);
        C152567Br c152567Br = new C152567Br(null, c34874Ggp);
        c152567Br.A01(0L);
        C1281561t c1281561tA012 = C1281561t.A01(c1279360w, C139956go.A01(c1279360w, c152567Br));
        if (z) {
            C34874Ggp c34874Ggp2 = new C34874Ggp();
            ImmutableList immutableListA00 = AbstractC07670Bu.A00(AbstractC16250gj.A1H("DOGFOOD", "DEVELOPMENT"));
            GraphQlQueryParamSet graphQlQueryParamSet2 = c34874Ggp2.A01;
            graphQlQueryParamSet2.A07("rollout_states", immutableListA00);
            graphQlQueryParamSet2.A06("thread_jid", str);
            C152567Br c152567Br2 = new C152567Br(null, c34874Ggp2);
            c152567Br2.A01(0L);
            c1281561tA01 = C1281561t.A01(c1279360w, C139956go.A01(c1279360w, c152567Br2));
        }
        return C130396Bp.A01(new C35711Gze(c1279360w), c1281561tA012, c1281561tA01, null, null, null, null, null, null, null, null, c1279360w, false, true, true, true, true);
    }
}
