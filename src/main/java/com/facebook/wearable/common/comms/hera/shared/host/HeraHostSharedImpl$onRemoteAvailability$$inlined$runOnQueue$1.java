package com.facebook.wearable.common.comms.hera.shared.host;

import com.facebook.wearable.common.comms.hera.shared.p135native.NativeMediaFactory;
import com.facebook.wearable.common.util.queue.JobQueue;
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

@DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {353}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $available$inlined;
    public final /* synthetic */ int $remoteId$inlined;
    public int label;
    public final /* synthetic */ HeraHostSharedImpl this$0;
    public final /* synthetic */ HeraHostSharedImpl this$0$inline_fun;

    @DebugMetadata(m488c = "com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1$1", m489f = "HeraHostSharedImpl.kt", i = {}, m490l = {354, 355, 357}, m491m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1$1 */
    public final class C03211 extends C0NU implements Function1 {
        public final /* synthetic */ boolean $available$inlined;
        public final /* synthetic */ int $remoteId$inlined;
        public int label;
        public final /* synthetic */ HeraHostSharedImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C03211(InterfaceC09350Kg interfaceC09350Kg, HeraHostSharedImpl heraHostSharedImpl, int i, boolean z) {
            super(1, interfaceC09350Kg);
            this.this$0 = heraHostSharedImpl;
            this.$remoteId$inlined = i;
            this.$available$inlined = z;
        }

        @Override // p000X.AbstractC09620Lt
        public final InterfaceC09350Kg create(InterfaceC09350Kg interfaceC09350Kg) {
            return new C03211(interfaceC09350Kg, this.this$0, this.$remoteId$inlined, this.$available$inlined);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(InterfaceC09350Kg interfaceC09350Kg) {
            return ((C03211) create(interfaceC09350Kg)).invokeSuspend(C0Es.A00);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        @Override // p000X.AbstractC09620Lt
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C0AY c0ay = C0AY.A02;
            int i = this.label;
            if (i == 0) {
                C0AX.A01(obj);
                HeraHostSharedImpl heraHostSharedImpl = this.this$0;
                VideoStreamsManager videoStreamsManager = heraHostSharedImpl.videoStreamsManager;
                int i2 = this.$remoteId$inlined;
                boolean z = this.$available$inlined;
                NativeMediaFactory mediaFactory = heraHostSharedImpl.getMediaFactory();
                this.label = 1;
                if (videoStreamsManager.onRemoteAvailability(i2, z, mediaFactory, this) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                    if (!this.$available$inlined) {
                        HeraHostSharedImpl heraHostSharedImpl2 = this.this$0;
                        int i3 = this.$remoteId$inlined;
                        this.label = 3;
                        if (heraHostSharedImpl2.maybeTurnOffCameraOnDisconnect(i3, this) == c0ay) {
                            return c0ay;
                        }
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
            }
            HeraHostSharedImpl heraHostSharedImpl3 = this.this$0;
            AudioStreamsManager audioStreamsManager = heraHostSharedImpl3.audioStreamsManager;
            int i4 = this.$remoteId$inlined;
            boolean z2 = this.$available$inlined;
            NativeMediaFactory mediaFactory2 = heraHostSharedImpl3.getMediaFactory();
            this.label = 2;
            if (audioStreamsManager.onRemoteAvailability(i4, z2, mediaFactory2, this) == c0ay) {
                return c0ay;
            }
            if (!this.$available$inlined) {
            }
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1(HeraHostSharedImpl heraHostSharedImpl, InterfaceC09350Kg interfaceC09350Kg, HeraHostSharedImpl heraHostSharedImpl2, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0$inline_fun = heraHostSharedImpl;
        this.this$0 = heraHostSharedImpl2;
        this.$remoteId$inlined = i;
        this.$available$inlined = z;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1(this.this$0$inline_fun, interfaceC09350Kg, this.this$0, this.$remoteId$inlined, this.$available$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C4D0 c4d0, InterfaceC09350Kg interfaceC09350Kg) {
        return ((HeraHostSharedImpl$onRemoteAvailability$$inlined$runOnQueue$1) create(c4d0, interfaceC09350Kg)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(obj);
            JobQueue jobQueue = this.this$0$inline_fun.queue;
            C03211 c03211 = new C03211(null, this.this$0, this.$remoteId$inlined, this.$available$inlined);
            this.label = 1;
            if (jobQueue.A00(this, c03211) == c0ay) {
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
