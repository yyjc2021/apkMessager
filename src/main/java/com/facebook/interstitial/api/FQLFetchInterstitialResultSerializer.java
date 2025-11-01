package com.facebook.interstitial.api;

import com.fasterxml.jackson.databind.JsonSerializer;
import p000X.AbstractC39481nm;
import p000X.AbstractC90784Lo;
import p000X.C4MK;
import p000X.C90714Ld;
import p000X.ECK;

/* loaded from: classes9.dex */
public class FQLFetchInterstitialResultSerializer extends JsonSerializer {
    static {
        C90714Ld.A02(new FQLFetchInterstitialResultSerializer(), FQLFetchInterstitialResult.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        FQLFetchInterstitialResult fQLFetchInterstitialResult = (FQLFetchInterstitialResult) obj;
        if (fQLFetchInterstitialResult == null) {
            c4mk.A0k();
        }
        c4mk.A0m();
        int i = fQLFetchInterstitialResult.rank;
        c4mk.A16("rank");
        c4mk.A0q(i);
        AbstractC39481nm.A0E(c4mk, "nux_id", fQLFetchInterstitialResult.nuxID);
        AbstractC39481nm.A06(c4mk, abstractC90784Lo, fQLFetchInterstitialResult.data, "nux_data");
        ECK.A1X(c4mk, "fetchTimeMs", fQLFetchInterstitialResult.fetchTimeMs);
    }
}
