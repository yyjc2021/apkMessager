package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.C0M7;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$RemoteClientVideoState", m489f = "VideoStreamsManager.kt", i = {0}, m490l = {186}, m491m = "deinitSenderReceiver", n = {"this"}, s = {"L$0"})
/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$RemoteClientVideoState$deinitSenderReceiver$1 */
/* loaded from: classes10.dex */
public final class C0328x4dacf1d0 extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ VideoStreamsManager.RemoteClientVideoState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0328x4dacf1d0(VideoStreamsManager.RemoteClientVideoState remoteClientVideoState, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = remoteClientVideoState;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deinitSenderReceiver(this);
    }
}
