package p000X;

import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JH7 {
    public static final FeedbackSuggestionPreviewState A00(ImagineGeneratedMedia imagineGeneratedMedia, float f) {
        C24750yX.A0G(imagineGeneratedMedia, 0);
        Integer num = imagineGeneratedMedia.A00 == EnumC39826IvX.A07 ? C0RG.A0C : C0RG.A01;
        String str = imagineGeneratedMedia.A0F;
        String str2 = imagineGeneratedMedia.A08;
        String str3 = imagineGeneratedMedia.A0C;
        String str4 = imagineGeneratedMedia.A0D;
        Integer num2 = f < 1.0f ? C0RG.A00 : C0RG.A01;
        C18P.A1I(str, str2);
        FeedbackMedia feedbackMedia = new FeedbackMedia();
        feedbackMedia.A02 = str;
        feedbackMedia.A01 = str2;
        feedbackMedia.A03 = str3;
        feedbackMedia.A04 = str4;
        feedbackMedia.A00 = num2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new FeedbackSuggestionPreviewState(feedbackMedia, num, null);
    }
}
