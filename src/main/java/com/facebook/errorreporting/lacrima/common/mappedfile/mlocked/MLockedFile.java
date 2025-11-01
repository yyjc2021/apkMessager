package com.facebook.errorreporting.lacrima.common.mappedfile.mlocked;

import java.nio.ByteBuffer;
import p000X.C20670qJ;

/* loaded from: classes.dex */
public class MLockedFile extends C20670qJ {
    public static volatile boolean sLibraryLoaded;

    public static native void mlockBuffer(ByteBuffer byteBuffer);

    public static native void munlockBuffer(ByteBuffer byteBuffer);

    @Override // p000X.C20670qJ
    public void mlockBuffer() {
        if (sLibraryLoaded) {
            mlockBuffer(this.A00);
        }
    }
}
