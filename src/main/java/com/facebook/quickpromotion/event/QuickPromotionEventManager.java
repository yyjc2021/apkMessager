package com.facebook.quickpromotion.event;

import android.content.Context;
import com.facebook.common.network.FbNetworkManager;
import com.facebook.inject.FbInjector;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.C4EB;

/* loaded from: classes4.dex */
public final class QuickPromotionEventManager {
    public long A00;
    public C4EB A01;
    public Integer A02;
    public final C49Y A03;
    public final FbNetworkManager A04;
    public final C273418w A05;
    public final Context A06;

    public QuickPromotionEventManager() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A06 = contextA00;
        this.A03 = (C49Y) C28231Dh.A01(contextA00, 65619);
        this.A04 = (FbNetworkManager) C272118f.A01(65824);
        this.A05 = C273518x.A00(131160);
        this.A02 = C0RG.A00;
    }
}
