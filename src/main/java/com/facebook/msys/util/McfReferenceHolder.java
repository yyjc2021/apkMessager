package com.facebook.msys.util;

import p000X.C30861Py;
import p000X.InterfaceC89124Do;

/* loaded from: classes2.dex */
public final class McfReferenceHolder implements InterfaceC89124Do {
    public long nativeReference = 0;

    static {
        C30861Py.A00();
    }

    private void setNativeReference(long j) {
        this.nativeReference = j;
    }

    @Override // p000X.InterfaceC89124Do
    public long getNativeReference() {
        return this.nativeReference;
    }
}
