package com.facebook.rsys.codecavatarstatesync.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165637oT;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C18P;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class CodecAvatarModelConfigurationModel {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(2);
    public static long sMcfTypeId;
    public final String modelDatasConfig;
    public final Boolean useAudioMixer;
    public final String videoModel;

    public CodecAvatarModelConfigurationModel(String str, String str2, Boolean bool) {
        this.videoModel = str;
        this.modelDatasConfig = str2;
        this.useAudioMixer = bool;
    }

    public static native CodecAvatarModelConfigurationModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof CodecAvatarModelConfigurationModel) {
                CodecAvatarModelConfigurationModel codecAvatarModelConfigurationModel = (CodecAvatarModelConfigurationModel) obj;
                String str = this.videoModel;
                String str2 = codecAvatarModelConfigurationModel.videoModel;
                if (str != null ? str.equals(str2) : str2 == null) {
                    String str3 = this.modelDatasConfig;
                    String str4 = codecAvatarModelConfigurationModel.modelDatasConfig;
                    if (str3 == null) {
                        if (str4 != null) {
                            return false;
                        }
                    } else if (str3.equals(str4)) {
                    }
                    Boolean bool = this.useAudioMixer;
                    Boolean bool2 = codecAvatarModelConfigurationModel.useAudioMixer;
                    if (bool == null) {
                        if (bool2 != null) {
                            return false;
                        }
                    } else if (bool.equals(bool2)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((527 + C18P.A05(this.videoModel)) * 31) + C18P.A05(this.modelDatasConfig)) * 31) + AbstractC93734aB.A02(this.useAudioMixer);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CodecAvatarModelConfigurationModel{videoModel=");
        sbA0k.append(this.videoModel);
        sbA0k.append(",modelDatasConfig=");
        sbA0k.append(this.modelDatasConfig);
        sbA0k.append(",useAudioMixer=");
        return AbstractC165637oT.A0v(this.useAudioMixer, sbA0k);
    }
}
