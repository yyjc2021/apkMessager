package com.facebook.omnistore.module;

import com.facebook.omnistore.Collection;
import com.facebook.omnistore.Omnistore;
import p000X.C59712nP;
import p000X.InterfaceC76413fH;

/* loaded from: classes2.dex */
public interface OmnistoreComponent extends InterfaceC76413fH {
    String getCollectionLabel();

    void onCollectionAvailable(Collection collection);

    void onCollectionInvalidated();

    C59712nP provideSubscriptionInfo(Omnistore omnistore);
}
