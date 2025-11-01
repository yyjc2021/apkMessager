package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import p000X.C0M7;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$RemoteClientAudioState", m489f = "AudioStreamsManager.kt", i = {0}, m490l = {138}, m491m = "deinitSenderReceiver", n = {"this"}, s = {"L$0"})
/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.AudioStreamsManager$RemoteClientAudioState$deinitSenderReceiver$1 */
/* loaded from: classes10.dex */
public final class C0316x3cc14786 extends C0M7 {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AudioStreamsManager.RemoteClientAudioState this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0316x3cc14786(AudioStreamsManager.RemoteClientAudioState remoteClientAudioState, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = remoteClientAudioState;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.deinitSenderReceiver(this);
    }
}
