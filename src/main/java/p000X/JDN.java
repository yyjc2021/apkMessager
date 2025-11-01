package p000X;

import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.meta.metaai.imagine.model.ImagineSource;

/* loaded from: classes8.dex */
public abstract class JDN {
    public static final MsgrGenAiImagineIntentFeature A00(ImagineSource imagineSource) {
        int iA03 = AbstractC22359AkK.A03(imagineSource);
        if (iA03 == 49) {
            return MsgrGenAiImagineIntentFeature.A03;
        }
        if (iA03 == 32 || iA03 == 37 || iA03 == 69) {
            return MsgrGenAiImagineIntentFeature.A02;
        }
        return null;
    }
}
