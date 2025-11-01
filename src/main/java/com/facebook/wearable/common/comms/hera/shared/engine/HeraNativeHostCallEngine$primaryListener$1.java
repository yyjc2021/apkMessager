package com.facebook.wearable.common.comms.hera.shared.engine;

import com.meta.wearable.comms.calling.hera.engine.consensus.DataListener;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public final class HeraNativeHostCallEngine$primaryListener$1 extends DataListener {
    public final /* synthetic */ HeraNativeHostCallEngine this$0;

    public HeraNativeHostCallEngine$primaryListener$1(HeraNativeHostCallEngine heraNativeHostCallEngine) {
        this.this$0 = heraNativeHostCallEngine;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.consensus.DataListener
    public void onData(byte[] bArr) {
        throw AnonymousClass001.A0R("getConnection");
    }
}
