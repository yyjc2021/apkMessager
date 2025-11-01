package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.util.queue.JobQueue;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C4D0;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$videoProxyImpl$1$onParticipantVideoUpdated$$inlined$runOnQueue$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {353}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$videoProxyImpl$1$onParticipantVideoUpdated$$inlined$runOnQueue$1 */
/* loaded from: classes10.dex */
public final class C0322x2d541548 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $enabled$inlined;
    public final /* synthetic */ String $participantId$inlined;
    public int label;
    public final /* synthetic */ HeraHostSharedImpl$videoProxyImpl$1 this$0;
    public final /* synthetic */ HeraHostSharedImpl this$0$inline_fun;
    public final /* synthetic */ HeraHostSharedImpl this$1$inlined;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$videoProxyImpl$1$onParticipantVideoUpdated$$inlined$runOnQueue$1$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {358, 362}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$videoProxyImpl$1$onParticipantVideoUpdated$$inlined$runOnQueue$1$1, reason: invalid class name */
    public final class AnonymousClass1 extends C0NU implements Function1 {
        public final /* synthetic */ boolean $enabled$inlined;
        public final /* synthetic */ String $participantId$inlined;
        public int label;
        public final /* synthetic */ HeraHostSharedImpl$videoProxyImpl$1 this$0;
        public final /* synthetic */ HeraHostSharedImpl this$1$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(InterfaceC09350Kg interfaceC09350Kg, boolean z, HeraHostSharedImpl$videoProxyImpl$1 heraHostSharedImpl$videoProxyImpl$1, String str, HeraHostSharedImpl heraHostSharedImpl) {
            super(1, interfaceC09350Kg);
            this.$enabled$inlined = z;
            this.this$0 = heraHostSharedImpl$videoProxyImpl$1;
            this.$participantId$inlined = str;
            this.this$1$inlined = heraHostSharedImpl;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
            return new AnonymousClass1(interfaceC09350Kg, this.$enabled$inlined, this.this$0, this.$participantId$inlined, this.this$1$inlined);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC09350Kg interfaceC09350Kg) {
            return ((AnonymousClass1) create(interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[RETURN] */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objStopPeerVideoMixer;
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                boolean z = this.$enabled$inlined;
                Set set = this.this$0.participantsWithActiveVideo;
                if (z) {
                    int size = set.size();
                    this.this$0.participantsWithActiveVideo.add(this.$participantId$inlined);
                    if (size == 0) {
                        VideoStreamsManager videoStreamsManager = this.this$1$inlined.videoStreamsManager;
                        this.label = 1;
                        objStopPeerVideoMixer = videoStreamsManager.startPeerVideoMixer(this);
                        if (objStopPeerVideoMixer == c0ay) {
                            return c0ay;
                        }
                    }
                } else {
                    set.remove(this.$participantId$inlined);
                    if (this.this$0.participantsWithActiveVideo.isEmpty()) {
                        VideoStreamsManager videoStreamsManager2 = this.this$1$inlined.videoStreamsManager;
                        this.label = 2;
                        objStopPeerVideoMixer = videoStreamsManager2.stopPeerVideoMixer(this);
                        if (objStopPeerVideoMixer == c0ay) {
                        }
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0322x2d541548(HeraHostSharedImpl heraHostSharedImpl, InterfaceC09350Kg interfaceC09350Kg, boolean z, HeraHostSharedImpl$videoProxyImpl$1 heraHostSharedImpl$videoProxyImpl$1, String str, HeraHostSharedImpl heraHostSharedImpl2) {
        super(2, interfaceC09350Kg);
        this.this$0$inline_fun = heraHostSharedImpl;
        this.$enabled$inlined = z;
        this.this$0 = heraHostSharedImpl$videoProxyImpl$1;
        this.$participantId$inlined = str;
        this.this$1$inlined = heraHostSharedImpl2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0322x2d541548(this.this$0$inline_fun, interfaceC09350Kg, this.$enabled$inlined, this.this$0, this.$participantId$inlined, this.this$1$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
        return ((C0322x2d541548) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            JobQueue jobQueue = this.this$0$inline_fun.queue;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(null, this.$enabled$inlined, this.this$0, this.$participantId$inlined, this.this$1$inlined);
            this.label = 1;
            if (jobQueue.A00(this, anonymousClass1) == c0ay) {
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
