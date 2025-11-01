package p000X;

import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandSurfaceTriggerCache;

/* loaded from: classes9.dex */
public final /* synthetic */ class OMW extends C0L1 implements C08Q {
    public static final OMW A00 = new OMW();

    public OMW() {
        super(4, OnDemandSurfaceTriggerCache.class, "<init>", "<init>(Lcom/facebook/quickpromotion/sdk/models/ondemand/OnDemandFetchKey;Lcom/facebook/quickpromotion/sdk/fetcher/ondemand/OnDemandTriggerContext;Lcom/facebook/quickpromotion/sdk/fetcher/ondemand/OnDemandCacheContext;Ljava/lang/String;)V", 0);
    }

    @Override // p000X.C08Q
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        BTO bto = (BTO) obj;
        InterfaceC50469OUg interfaceC50469OUg = (InterfaceC50469OUg) obj2;
        C27317CsX c27317CsX = (C27317CsX) obj3;
        String str = (String) obj4;
        C24750yX.A0G(bto, 0);
        C18Q.A0W(interfaceC50469OUg, c27317CsX, str);
        return new OnDemandSurfaceTriggerCache(bto, c27317CsX, interfaceC50469OUg, str);
    }
}
