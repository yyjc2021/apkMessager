package com.facebook.messaging.audio.statusbar;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C22429AlT;
import p000X.C82493sB;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.messaging.audio.statusbar.AudioMessageStatusBarFragmentController$startObservingVoiceSessionStatus$1", m489f = "AudioMessageStatusBarFragmentController.kt", i = {}, m490l = {54}, m491m = "invokeSuspend", n = {}, s = {})
/* renamed from: com.facebook.messaging.audio.statusbar.AudioMessageStatusBarFragmentController$startObservingVoiceSessionStatus$1 */
/* loaded from: classes6.dex */
public final class C0126xfeb50d82 extends C0NU implements Function2 {
    public int label;
    public final /* synthetic */ C82493sB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0126xfeb50d82(C82493sB c82493sB, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c82493sB;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return new C0126xfeb50d82(this.this$0, interfaceC09350Kg);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C0126xfeb50d82(this.this$0, (InterfaceC09350Kg) obj2).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            Lifecycle lifecycle = this.this$0.A02.getLifecycle();
            Lifecycle.State state = Lifecycle.State.STARTED;
            C22429AlT c22429AlT = new C22429AlT(this.this$0, null, 21);
            this.label = 1;
            if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state, c22429AlT, this) == c0ay) {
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
