package com.facebook.jni;

import p000X.C0M9;
import p000X.C17950lL;

/* loaded from: classes.dex */
public class HybridData {
    public static final HybridData $redex_init_class = null;
    public final Destructor mDestructor = new Destructor(this);

    public class Destructor extends C0M9 {
        public volatile long mNativePointer;

        public static native void deleteNative(long j);

        @Override // p000X.C0M9
        public final void destruct() {
            deleteNative(this.mNativePointer);
            this.mNativePointer = 0L;
        }

        public Destructor(Object obj) {
            super(obj);
        }
    }

    public synchronized void resetNative() {
        this.mDestructor.destruct();
    }

    static {
        C17950lL.loadLibrary("fbjni");
    }

    public boolean isValid() {
        return this.mDestructor.mNativePointer != 0;
    }
}
