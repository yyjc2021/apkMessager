package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;

/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$RemoteClientVideoState$initAndStartReceiver$frameListener$1 */
/* loaded from: classes10.dex */
public final class C0331xebeb142 extends C0RQ implements Function0 {
    public final /* synthetic */ String $callId;
    public final /* synthetic */ VideoStreamsManager.RemoteClientVideoState this$0;
    public final /* synthetic */ VideoStreamsManager this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0331xebeb142(VideoStreamsManager.RemoteClientVideoState remoteClientVideoState, VideoStreamsManager videoStreamsManager, String str) {
        super(0);
        this.this$0 = remoteClientVideoState;
        this.this$1 = videoStreamsManager;
        this.$callId = str;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m581invoke() {
        if (this.this$0.firstFrameRendered) {
            return;
        }
        this.this$1.logCallVideoStreamFirstFrameRendered(this.$callId);
        this.this$0.firstFrameRendered = true;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m581invoke();
        return C0Es.A00;
    }
}
