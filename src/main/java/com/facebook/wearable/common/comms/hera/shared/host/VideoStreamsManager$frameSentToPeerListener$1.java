package com.facebook.wearable.common.comms.hera.shared.host;

import kotlin.jvm.functions.Function0;
import p000X.C0Es;
import p000X.C0RQ;

/* loaded from: classes10.dex */
public final class VideoStreamsManager$frameSentToPeerListener$1 extends C0RQ implements Function0 {
    public final /* synthetic */ VideoStreamsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStreamsManager$frameSentToPeerListener$1(VideoStreamsManager videoStreamsManager) {
        super(0);
        this.this$0 = videoStreamsManager;
    }

    /* renamed from: invoke */
    public final void m582invoke() {
        VideoStreamsManager videoStreamsManager = this.this$0;
        if (videoStreamsManager.firstFrameSentToPeer) {
            return;
        }
        videoStreamsManager.eventLogger.handleFirstVideoFrameSentToPeer(videoStreamsManager.currentCallId, null, null);
        this.this$0.firstFrameSentToPeer = true;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        m582invoke();
        return C0Es.A00;
    }
}
