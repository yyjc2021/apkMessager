package com.google.common.util.concurrent;

import p000X.C4H6;

/* loaded from: classes2.dex */
public final class SettableFuture extends C4H6 {
    public static SettableFuture create() {
        return new SettableFuture();
    }

    @Override // p000X.AbstractC62992t9
    public boolean set(Object value) {
        return super.set(value);
    }

    @Override // p000X.AbstractC62992t9
    public boolean setException(Throwable throwable) {
        return super.setException(throwable);
    }

    @Override // p000X.AbstractC62992t9
    public boolean setFuture(ListenableFuture future) {
        return super.setFuture(future);
    }
}
