package p000X;

import android.content.Context;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;

/* renamed from: X.JoH */
/* loaded from: classes8.dex */
public abstract class AbstractC41824JoH {
    public static final C41754Jmz A00(ImageAspectRatio imageAspectRatio, ImagineSuggestion imagineSuggestion) {
        C03R c03r;
        String str;
        C24750yX.A0G(imagineSuggestion, 0);
        Integer num = C0RG.A01;
        String str2 = imagineSuggestion.A07;
        if (str2 == null) {
            return null;
        }
        String str3 = imagineSuggestion.A08;
        String str4 = imagineSuggestion.A0B;
        String str5 = imagineSuggestion.A0A;
        EnumC39826IvX enumC39826IvX = EnumC39826IvX.A04;
        int iOrdinal = imageAspectRatio.ordinal();
        if (iOrdinal == 1) {
            c03r = ImagineNetworkService.A0B;
        } else {
            if (iOrdinal != 0) {
                throw C18N.A16();
            }
            c03r = ImagineNetworkService.A0A;
        }
        EnumC40013Iyc enumC40013Iyc = imagineSuggestion.A03 == EnumC39849Ivu.A0B ? EnumC40013Iyc.A04 : EnumC40013Iyc.A02;
        SuggestionsPromptMetadata suggestionsPromptMetadata = imagineSuggestion.A04;
        return new C41754Jmz(null, new ImagineGeneratedMedia(enumC39826IvX, enumC40013Iyc, (suggestionsPromptMetadata == null || (str = suggestionsPromptMetadata.A05) == null) ? null : new PromptSummaryData(str, null, num, null), null, suggestionsPromptMetadata, null, str2, "", str3, null, str4, str5, null, null, null, null, null, imagineSuggestion.A09, AnonymousClass001.A0t(), c03r, imagineSuggestion.A0D, false), num, str3);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(Context context, ImagineCreateParams imagineCreateParams) {
        boolean z;
        C24750yX.A0I(context, imagineCreateParams);
        if (imagineCreateParams.A0Y) {
            z = imagineCreateParams.A05 == ImagineFeature.A07;
        }
        String str = imagineCreateParams.A0N;
        if (str == null || AbstractC18130li.A0Q(str)) {
            return C18N.A0t(context, z ? 2132026597 : 2132026502);
        }
        return str;
    }

    public static final boolean A02(AnonymousClass473 anonymousClass473, ImagineCreateParams imagineCreateParams) {
        boolean zA0Q = C24750yX.A0Q(0, anonymousClass473, imagineCreateParams);
        if (imagineCreateParams.A0X && C42031JuB.A02(anonymousClass473)) {
            return zA0Q;
        }
        return false;
    }
}
