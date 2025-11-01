package com.meta.metaai.aistudio.immersivethread.videoplayer;

import java.io.IOException;
import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.C40139J2d;
import p000X.InterfaceC09530Lf;

/* renamed from: com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveAudioPlayer$setMediaFromFileDescriptor$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes8.dex */
public final class C0497x4dae33c8 extends AbstractC24390xg implements CoroutineExceptionHandler {
    public final /* synthetic */ C40139J2d $mediaFileDescriptor$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0497x4dae33c8(C27r c27r, C40139J2d c40139J2d) {
        super(c27r);
        this.$mediaFileDescriptor$inlined = c40139J2d;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) throws IOException {
        C18960nH.A0H("ImmersiveAudioPlayer", th.getMessage(), th);
        C40139J2d c40139J2d = this.$mediaFileDescriptor$inlined;
        if (c40139J2d != null) {
            c40139J2d.A00.close();
        }
    }
}
