package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import com.facebook.simplejni.NativeHolder;
import p000X.AbstractC51288OpV;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public abstract class CodecavatarstatesyncApi {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(3);

    public final class CProxy extends CodecavatarstatesyncApi {
        public static long sMcfTypeId;
        public final NativeHolder mNativeHolder;

        static {
            AbstractC51288OpV.A00();
        }

        public CProxy(NativeHolder nativeHolder) {
            this.mNativeHolder = nativeHolder;
        }

        public static native CodecavatarstatesyncApi createFromMcfType(McfReference mcfReference);

        private native boolean nativeEquals(Object obj);

        public static native long nativeGetMcfTypeId();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof CodecavatarstatesyncApi)) {
                return false;
            }
            return nativeEquals(obj);
        }

        public native int hashCode();

        @Override // com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi
        public native void initializeCodecAvatar(CodecAvatarModelConfigurationModel codecAvatarModelConfigurationModel);

        @Override // com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi
        public native void sendImuData(byte[] bArr);

        @Override // com.facebook.rsys.codecavatarstatesync.gen.CodecavatarstatesyncApi
        public native void setCodecAvatarMode(int i);
    }

    public abstract void initializeCodecAvatar(CodecAvatarModelConfigurationModel codecAvatarModelConfigurationModel);

    public abstract void sendImuData(byte[] bArr);

    public abstract void setCodecAvatarMode(int i);
}
