package com.facebook.simplejni;

import java.util.concurrent.atomic.AtomicReference;
import p000X.C1GT;
import p000X.C1QG;
import p000X.C1QH;
import p000X.C20050pB;
import p000X.C4Bs;

/* loaded from: classes2.dex */
public class NativeHolder {
    public final Destructor mDestructor;
    public final long mNativePointer;

    public class Destructor extends C4Bs {
        public long mNativeDestructorFunctionPointer;
        public long mNativePointer;

        static {
            C20050pB.loadLibrary("simplejni");
        }

        public Destructor(Object obj, long j, long j2) {
            AtomicReference atomicReference;
            C4Bs c4Bs;
            super(obj, C1QG.A02);
            C1QH c1qh = C1QG.A01;
            do {
                atomicReference = c1qh.A00;
                c4Bs = (C4Bs) atomicReference.get();
                this.A00 = c4Bs;
            } while (!C1GT.A00(atomicReference, c4Bs, this));
            this.mNativePointer = j;
            this.mNativeDestructorFunctionPointer = j2;
        }

        public static native void deleteNative(long j, long j2);

        @Override // p000X.C4Bs
        public void destruct() {
            long j = this.mNativePointer;
            if (j != 0) {
                deleteNative(j, this.mNativeDestructorFunctionPointer);
                this.mNativePointer = 0L;
            }
        }
    }

    static {
        C20050pB.loadLibrary("simplejni");
    }

    public NativeHolder(long j, long j2) {
        this.mNativePointer = j;
        this.mDestructor = new Destructor(this, j, j2);
    }
}
