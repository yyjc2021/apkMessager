package com.facebook.proxygen;

import com.facebook.proxygen.utils.Preconditions;
import p000X.C0RU;

/* loaded from: classes2.dex */
public class NativeHandleImpl implements NativeHandle {
    public long mNativeHandle;

    @Override // com.facebook.proxygen.NativeHandle
    public long getNativeHandle() {
        return this.mNativeHandle;
    }

    @Override // com.facebook.proxygen.NativeHandle
    public void setNativeHandle(long j) {
        if (this.mNativeHandle == 0 || j == 0) {
            this.mNativeHandle = j;
        } else {
            Preconditions.checkState(false);
            throw C0RU.createAndThrow();
        }
    }
}
