package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.VideoStreamsManager$1$1", m489f = "VideoStreamsManager.kt", i = {}, m490l = {87}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class VideoStreamsManager$1$1 extends C0NU implements Function2 {
    public final /* synthetic */ int $it;
    public int label;
    public final /* synthetic */ VideoStreamsManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoStreamsManager$1$1(VideoStreamsManager videoStreamsManager, int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = videoStreamsManager;
        this.$it = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new VideoStreamsManager$1$1(this.this$0, this.$it, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
        return ((VideoStreamsManager$1$1) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            RawVideoMixer rawVideoMixer = this.this$0.cameraVideoMixer;
            int i2 = this.$it;
            this.label = 1;
            if (rawVideoMixer.A00(i2, this) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }
}
