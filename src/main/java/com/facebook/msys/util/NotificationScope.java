package com.facebook.msys.util;

import com.facebook.simplejni.NativeHolder;
import p000X.C30861Py;
import p000X.InterfaceC89124Do;

/* loaded from: classes2.dex */
public final class NotificationScope implements InterfaceC89124Do {
    public final McfReferenceHolder mMcfReference = new McfReferenceHolder();
    public final NativeHolder mNativeHolder = initNativeHolder(this);

    static {
        C30861Py.A00();
    }

    public static native NativeHolder initNativeHolder(NotificationScope notificationScope);

    @Override // p000X.InterfaceC89124Do
    public long getNativeReference() {
        return this.mMcfReference.nativeReference;
    }
}
