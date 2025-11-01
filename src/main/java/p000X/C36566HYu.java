package p000X;

import com.meta.wearable.comms.calling.hera.engine.base.EngineState;
import com.meta.wearable.comms.calling.hera.engine.base.EngineSubscriber;

/* renamed from: X.HYu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36566HYu extends EngineSubscriber {
    public final /* synthetic */ C4KY A00;
    public final /* synthetic */ C51179Olz A01;

    public C36566HYu(C4KY c4ky, C51179Olz c51179Olz) {
        this.A01 = c51179Olz;
        this.A00 = c4ky;
    }

    @Override // com.meta.wearable.comms.calling.hera.engine.base.EngineSubscriber
    public void onStateUpdate(EngineState engineState, EngineState engineState2) {
        C24750yX.A0G(engineState, 0);
        C24750yX.A0G(engineState2, 1);
        this.A00.DGA(engineState2);
    }
}
