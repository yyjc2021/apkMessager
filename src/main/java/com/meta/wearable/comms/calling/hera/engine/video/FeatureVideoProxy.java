package com.meta.wearable.comms.calling.hera.engine.video;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureVideoProxy {

    public final class CppProxy extends FeatureVideoProxy {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AbstractC50863Ofy.A0p();
            }
            this.nativeRef = j;
        }

        private native void nativeDestroy(long j);

        private native void native_onParticipantVideoUpdated(long j, String str, String str2, boolean z);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-2143166011);
            _djinni_private_destroy();
            C0DX.A09(-506219314, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.video.FeatureVideoProxy
        public void onParticipantVideoUpdated(String str, String str2, boolean z) {
            native_onParticipantVideoUpdated(this.nativeRef, str, str2, z);
        }
    }

    public abstract void onParticipantVideoUpdated(String str, String str2, boolean z);
}
