package p000X;

import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.MediaEditParams;

/* loaded from: classes8.dex */
public abstract class JH5 {
    public static final EnumC40059IzZ A00(ImagineEditParams imagineEditParams) {
        Integer num;
        C24750yX.A0G(imagineEditParams, 0);
        MediaEditParams mediaEditParams = imagineEditParams.A04;
        if (mediaEditParams != null && (num = mediaEditParams.A02) != C0RG.A00) {
            if (num == C0RG.A01) {
                return EnumC40059IzZ.GENERATED_MEMU;
            }
            Boolean bool = mediaEditParams.A01;
            if (!AbstractC22359AkK.A1Y(bool) && C18O.A1Y(bool, false)) {
                return EnumC40059IzZ.UPLOADED;
            }
        }
        return EnumC40059IzZ.GENERATED;
    }
}
