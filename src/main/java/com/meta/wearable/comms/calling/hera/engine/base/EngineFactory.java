package com.meta.wearable.comms.calling.hera.engine.base;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes8.dex */
public abstract class EngineFactory {

    public final class CppProxy extends EngineFactory {
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AnonymousClass001.A0T("nativeRef is zero");
            }
            this.nativeRef = j;
        }

        public static native Engine create();

        private native void nativeDestroy(long j);

        public void _djinni_private_destroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-232952673);
            _djinni_private_destroy();
            C0DX.A09(2023730976, iA03);
        }
    }

    public static Engine create() {
        return CppProxy.create();
    }
}
