package com.facebook.msys.mci;

import com.facebook.simplejni.NativeHolder;
import p000X.C0RU;
import p000X.C1RM;
import p000X.C30861Py;

/* loaded from: classes2.dex */
public class RedactedString {
    public NativeHolder mNativeHolder;

    static {
        C30861Py.A00();
    }

    public RedactedString(String str) {
        if (str != null) {
            this.mNativeHolder = initNativeHolder(str);
        } else {
            C1RM.A00(str);
            throw C0RU.createAndThrow();
        }
    }

    private native boolean equalsNative(Object obj);

    public static native NativeHolder initNativeHolder(String str);

    public static native NativeHolder initNativeHolder(String str, int i);

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof RedactedString)) {
            return false;
        }
        return equalsNative(obj);
    }

    public native String getOriginalString();

    public native int hashCode();

    public native int leakAllowance();

    public native String toString();

    public RedactedString(NativeHolder nativeHolder) {
        this.mNativeHolder = nativeHolder;
    }
}
