package com.facebook.messaging.tincan.tincanoverwamsys.backgroundsync.service;

import p000X.AbstractC07770Ce;
import p000X.AbstractServiceC44988LGt;
import p000X.C0DX;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C48970NeH;
import p000X.C48974NeL;
import p000X.NBV;
import p000X.NBW;

/* loaded from: classes9.dex */
public final class MsgrBackgroundSyncWorkerService extends AbstractServiceC44988LGt {
    public final C273418w A01 = C273318u.A00(132526);
    public final C273418w A00 = C273318u.A00(132524);

    @Override // p000X.AbstractServiceC44988LGt, android.app.Service
    public void onCreate() {
        int iA00 = AbstractC07770Ce.A00(this, -1174067796);
        int iA04 = C0DX.A04(280067083);
        C48974NeL c48974NeL = (C48974NeL) C273418w.A0D(this.A01);
        C24750yX.A0G(c48974NeL, 0);
        NBW.A00 = c48974NeL;
        NBV.A00 = (C48970NeH) C273418w.A0D(this.A00);
        super.onCreate();
        C0DX.A0A(-749955167, iA04);
        AbstractC07770Ce.A02(-427004098, iA00);
    }
}
