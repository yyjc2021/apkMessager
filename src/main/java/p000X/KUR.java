package p000X;

import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.composer.OneLineComposerView;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final class KUR implements Runnable {
    public static final String __redex_internal_original_name = "SAYTStateTracker$2$1";
    public final /* synthetic */ RunnableC43112KYi A00;
    public final /* synthetic */ SuggestedReplyOpenTopSheetParams A01;

    public KUR(RunnableC43112KYi runnableC43112KYi, SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams) {
        this.A00 = runnableC43112KYi;
        this.A01 = suggestedReplyOpenTopSheetParams;
    }

    @Override // java.lang.Runnable
    public void run() {
        C137556cT c137556cT;
        C7T8 c7t8;
        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = this.A01;
        if (suggestedReplyOpenTopSheetParams != null) {
            RunnableC43112KYi runnableC43112KYi = this.A00;
            C136686aw c136686aw = (C136686aw) runnableC43112KYi.A02;
            C137556cT c137556cT2 = ((OneLineComposerView) c136686aw.A00).A0k;
            if ((c137556cT2 == null || (c7t8 = (C7T8) c137556cT2.A04.get("biim_suggest_as_you_type")) == null || !c7t8.A04) && (c137556cT = ((OneLineComposerView) c136686aw.A00).A0k) != null) {
                Collection collectionValues = c137556cT.A04.values();
                C24750yX.A0C(collectionValues);
                if (!collectionValues.isEmpty()) {
                    Iterator it = collectionValues.iterator();
                    while (it.hasNext()) {
                        if (((C7T8) it.next()).A04) {
                        }
                    }
                }
            }
            runnableC43112KYi.A03.CgE(suggestedReplyOpenTopSheetParams, "biim_suggest_as_you_type");
            return;
        }
        this.A00.A03.BSc("biim_suggest_as_you_type");
    }
}
