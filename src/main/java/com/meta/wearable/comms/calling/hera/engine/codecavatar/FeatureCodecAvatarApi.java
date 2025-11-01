package com.meta.wearable.comms.calling.hera.engine.codecavatar;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC50863Ofy;
import p000X.AbstractC93744aC;
import p000X.C0DX;

/* loaded from: classes10.dex */
public abstract class FeatureCodecAvatarApi {

    public final class CppProxy extends FeatureCodecAvatarApi {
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

        private native void native_setCodecAvatarAvailable(long j, String str, boolean z);

        private native void native_setCodecAvatarOn(long j, String str, boolean z);

        private native void native_setCodecAvatarPreviewVideoUri(long j, String str, String str2);

        public void _djinni_private_destroy() {
            if (AbstractC50863Ofy.A1V(this.destroyed)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(-1957759771);
            _djinni_private_destroy();
            C0DX.A09(701722627, iA03);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarApi
        public void setCodecAvatarAvailable(String str, boolean z) {
            native_setCodecAvatarAvailable(this.nativeRef, str, z);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarApi
        public void setCodecAvatarOn(String str, boolean z) {
            native_setCodecAvatarOn(this.nativeRef, str, z);
        }

        @Override // com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarApi
        public void setCodecAvatarPreviewVideoUri(String str, String str2) {
            native_setCodecAvatarPreviewVideoUri(this.nativeRef, str, str2);
        }
    }

    public abstract void setCodecAvatarAvailable(String str, boolean z);

    public abstract void setCodecAvatarOn(String str, boolean z);

    public abstract void setCodecAvatarPreviewVideoUri(String str, String str2);
}
