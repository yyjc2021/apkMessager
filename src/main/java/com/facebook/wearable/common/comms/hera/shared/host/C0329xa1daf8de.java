package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.C0M7;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$RemoteClientVideoState", m489f = "VideoStreamsManager.kt", i = {0, 1}, m490l = {149, MapboxConstants.ANIMATION_DURATION_SHORT}, m491m = "initAndStartForwardSender", n = {"this", "this"}, s = {"L$0", "L$0"})
/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$RemoteClientVideoState$initAndStartForwardSender$1 */
/* loaded from: classes10.dex */
public final class C0329xa1daf8de extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VideoStreamsManager.RemoteClientVideoState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0329xa1daf8de(VideoStreamsManager.RemoteClientVideoState remoteClientVideoState, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = remoteClientVideoState;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.initAndStartForwardSender(this);
    }
}
