package com.meta.cal;

import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;

/* loaded from: classes5.dex */
public abstract class AudioSession {

    public final class CppProxy extends AudioSession {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public final AtomicBoolean destroyed = AbstractC93744aC.A10();
        public final long nativeRef;

        public CppProxy(long j) {
            if (j == 0) {
                throw AnonymousClass001.A0T("nativeRef is zero");
            }
            this.nativeRef = j;
        }

        private native void nativeDestroy(long j);

        private native void native_complete(long j);

        private native IoConfig native_getIoConfig(long j);

        private native void native_submitAudioFileForProcessing(long j, String str);

        private native void native_submitAudioForProcessing(long j, byte[] bArr);

        public void _djinni_private_destroy() {
            if (this.destroyed.getAndSet(true)) {
                return;
            }
            nativeDestroy(this.nativeRef);
        }

        @Override // com.meta.cal.AudioSession
        public void complete() {
            native_complete(this.nativeRef);
        }

        public void finalize() {
            int iA03 = C0DX.A03(2042558685);
            _djinni_private_destroy();
            C0DX.A09(-903175210, iA03);
        }

        @Override // com.meta.cal.AudioSession
        public IoConfig getIoConfig() {
            return native_getIoConfig(this.nativeRef);
        }

        @Override // com.meta.cal.AudioSession
        public void submitAudioFileForProcessing(String str) {
            native_submitAudioFileForProcessing(this.nativeRef, str);
        }

        @Override // com.meta.cal.AudioSession
        public void submitAudioForProcessing(byte[] bArr) {
            native_submitAudioForProcessing(this.nativeRef, bArr);
        }
    }

    public abstract void complete();

    public abstract IoConfig getIoConfig();

    public abstract void submitAudioFileForProcessing(String str);

    public abstract void submitAudioForProcessing(byte[] bArr);
}
