package com.facebook.imagepipeline.memory;

import android.os.SharedMemory;
import android.system.ErrnoException;
import p000X.AnonymousClass456;
import p000X.C18N;
import p000X.C18O;
import p000X.C2AW;
import p000X.C4GQ;
import p000X.C72593Vf;
import p000X.InterfaceC876946j;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class AshmemMemoryChunkPool extends C4GQ {
    public AshmemMemoryChunkPool(AnonymousClass456 anonymousClass456, C2AW c2aw, InterfaceC876946j interfaceC876946j) {
        super(anonymousClass456, c2aw, interfaceC876946j);
    }

    @Override // p000X.AbstractC89634Gc
    public /* bridge */ /* synthetic */ Object A03(int i) throws ErrnoException {
        C72593Vf c72593Vf = new C72593Vf();
        C18N.A1T(C18O.A1T(i));
        try {
            SharedMemory sharedMemoryCreate = SharedMemory.create("AshmemMemoryChunk", i);
            c72593Vf.A01 = sharedMemoryCreate;
            c72593Vf.A02 = sharedMemoryCreate.mapReadWrite();
            c72593Vf.A00 = System.identityHashCode(c72593Vf);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c72593Vf;
        } catch (ErrnoException e) {
            throw C18N.A0r("Fail to create AshmemMemory", e);
        }
    }
}
