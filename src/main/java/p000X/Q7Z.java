package p000X;

import com.facebook.smartcapture.flow.IdCaptureConfig;

/* loaded from: classes10.dex */
public abstract class Q7Z {
    public static final String A00(EnumC52163Pdr enumC52163Pdr, IdCaptureConfig idCaptureConfig) {
        String str;
        C24750yX.A0G(idCaptureConfig, 0);
        if (enumC52163Pdr != null) {
            int iOrdinal = enumC52163Pdr.ordinal();
            if (iOrdinal == 0) {
                str = idCaptureConfig.A0F;
            } else if (iOrdinal == 1) {
                str = idCaptureConfig.A0E;
            }
            if (str != null) {
                return str;
            }
            throw AnonymousClass001.A0P("Required path not passed to IdCaptureConfig");
        }
        throw AnonymousClass001.A0q("Unsupported CaptureStage");
    }
}
