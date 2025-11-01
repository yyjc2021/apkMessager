package com.facebook.rsys.videoinput.api.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.rsys.execution.gen.TaskExecutor;
import com.facebook.rsys.media.gen.StreamInfo;
import com.facebook.rsys.util.future.RsysFuture;
import com.facebook.simplejni.NativeHolder;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC204709nY;
import p000X.C187158rI;
import p000X.C191458zp;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public abstract class VideoInputApi {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(77);

    public final class CProxy extends VideoInputApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC204709nY.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native VideoInputApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        private native void requestVideoInputStream(StreamInfo streamInfo, RsysFuture rsysFuture, TaskExecutor taskExecutor);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof VideoInputApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.videoinput.api.gen.VideoInputApi
        public ListenableFuture requestVideoInputStream(StreamInfo streamInfo) {
            RsysFuture rsysFuture = new RsysFuture();
            requestVideoInputStream(streamInfo, rsysFuture, new C191458zp(2));
            return rsysFuture;
        }
    }

    public abstract ListenableFuture requestVideoInputStream(StreamInfo streamInfo);
}
