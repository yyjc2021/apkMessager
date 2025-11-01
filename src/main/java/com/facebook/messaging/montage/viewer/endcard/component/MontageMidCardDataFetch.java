package com.facebook.messaging.montage.viewer.endcard.component;

import p000X.AbstractC32385FDz;
import p000X.C1279360w;
import p000X.C152567Br;
import p000X.C18960nH;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C34876Ggr;
import p000X.C4XT;
import p000X.C84883x4;
import p000X.ECK;
import p000X.InterfaceC164817mo;

/* loaded from: classes7.dex */
public final class MontageMidCardDataFetch extends C4XT {
    public AbstractC32385FDz A00;
    public C1279360w A01;

    public static MontageMidCardDataFetch create(C1279360w c1279360w, AbstractC32385FDz abstractC32385FDz) {
        MontageMidCardDataFetch montageMidCardDataFetch = new MontageMidCardDataFetch();
        montageMidCardDataFetch.A01 = c1279360w;
        montageMidCardDataFetch.A00 = abstractC32385FDz;
        return montageMidCardDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A01;
        C24750yX.A0G(c1279360w, 0);
        C84883x4 c84883x4 = (C84883x4) C272118f.A01(81950);
        C34876Ggr c34876Ggr = new C34876Ggr();
        c34876Ggr.A01.A01(c84883x4.A00(), "nt_context");
        C152567Br c152567Br = new C152567Br(null, c34876Ggr);
        C18960nH.A0E("GraphServiceEmitter", "No-op! use adaptive graphql portal to set prefetch pacing");
        c152567Br.A02 = 300L;
        c152567Br.A01(300L);
        c152567Br.A00 = 300L;
        return ECK.A0h(c1279360w, c152567Br, 1567251216773138L);
    }
}
