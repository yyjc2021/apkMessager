package com.meta.metaai.aistudio.immersivethread.videoplayer;

import kotlinx.coroutines.CoroutineExceptionHandler;
import p000X.AbstractC24390xg;
import p000X.C18960nH;
import p000X.C27r;
import p000X.InterfaceC09530Lf;

/* renamed from: com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveAudioPlayer$setAudioByUrl$$inlined$CoroutineExceptionHandler$1 */
/* loaded from: classes8.dex */
public final class C0496x48d67eb extends AbstractC24390xg implements CoroutineExceptionHandler {
    public C0496x48d67eb(C27r c27r) {
        super(c27r);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(InterfaceC09530Lf interfaceC09530Lf, Throwable th) {
        C18960nH.A0H("ImmersiveAudioPlayer", th.getMessage(), th);
    }
}
