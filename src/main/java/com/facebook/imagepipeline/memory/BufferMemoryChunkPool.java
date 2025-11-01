package com.facebook.imagepipeline.memory;

import java.nio.ByteBuffer;
import p000X.AnonymousClass456;
import p000X.C18Q;
import p000X.C2AW;
import p000X.C4GQ;
import p000X.C72583Ve;
import p000X.InterfaceC876946j;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class BufferMemoryChunkPool extends C4GQ {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BufferMemoryChunkPool(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        super(anonymousClass456, c2aw, interfaceC876946j);
        C18Q.A0W(anonymousClass456, c2aw, interfaceC876946j);
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A03(int i) {
        C72583Ve c72583Ve = new C72583Ve();
        c72583Ve.A00 = i;
        c72583Ve.A02 = ByteBuffer.allocateDirect(i);
        c72583Ve.A01 = System.identityHashCode(c72583Ve);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72583Ve;
    }
}
