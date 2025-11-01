package com.facebook.imagepipeline.memory;

import p000X.AnonymousClass456;
import p000X.C2AW;
import p000X.C4GQ;
import p000X.InterfaceC876946j;

/* loaded from: classes2.dex */
public class NativeMemoryChunkPool extends C4GQ {
    public NativeMemoryChunkPool(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        super(anonymousClass456, c2aw, interfaceC876946j);
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A03(int i) {
        return new NativeMemoryChunk(i);
    }
}
