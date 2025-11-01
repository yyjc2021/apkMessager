package com.facebook.messaging.business.ads.destinationads;

import p000X.C0M4;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C45U;
import p000X.InterfaceC76673fl;
import redex.C$StoreFenceHelper;

/* loaded from: classes3.dex */
public final class DestinationAdsAuthorityIntentHandler {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public InterfaceC76673fl A03;

    public static final DestinationAdsAuthorityIntentHandler A00(C45U c45u) {
        DestinationAdsAuthorityIntentHandler destinationAdsAuthorityIntentHandler = new DestinationAdsAuthorityIntentHandler();
        destinationAdsAuthorityIntentHandler.A01 = new C271918d((InterfaceC76673fl) null, 164253);
        destinationAdsAuthorityIntentHandler.A02 = new C271918d((InterfaceC76673fl) null, 99377);
        destinationAdsAuthorityIntentHandler.A00 = C271818c.A00(99704);
        destinationAdsAuthorityIntentHandler.A03 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return destinationAdsAuthorityIntentHandler;
    }
}
