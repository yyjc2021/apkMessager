package p000X;

import android.os.Bundle;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyBadSuggestionReasonsBottomSheet;
import com.facebook.messaging.business.plugins.suggestedreply.bottomsheet.SuggestedReplyControlBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes8.dex */
public final class JVE {
    public final /* synthetic */ SuggestedReplyControlBottomSheet A00;

    public JVE(SuggestedReplyControlBottomSheet suggestedReplyControlBottomSheet) {
        this.A00 = suggestedReplyControlBottomSheet;
    }

    public void A00(boolean z, Integer num) {
        SuggestedReplyControlBottomSheet suggestedReplyControlBottomSheet = this.A00;
        suggestedReplyControlBottomSheet.A0z();
        Integer num2 = C0RG.A01;
        CHG chg = MigBottomSheetDialogFragment.A00;
        if (num != num2) {
            C0OO.A01(suggestedReplyControlBottomSheet.A02, "mSuggestedReplyListItemActionHandler must be not null");
            suggestedReplyControlBottomSheet.A02.ByN(z, num);
            return;
        }
        if (suggestedReplyControlBottomSheet.A00 != null) {
            InterfaceC44436Kwe interfaceC44436Kwe = suggestedReplyControlBottomSheet.A02;
            JXV jxv = suggestedReplyControlBottomSheet.A01;
            Bundle bundleA0G = C18N.A0G();
            SuggestedReplyBadSuggestionReasonsBottomSheet suggestedReplyBadSuggestionReasonsBottomSheet = new SuggestedReplyBadSuggestionReasonsBottomSheet();
            suggestedReplyBadSuggestionReasonsBottomSheet.setArguments(bundleA0G);
            suggestedReplyBadSuggestionReasonsBottomSheet.A01 = interfaceC44436Kwe;
            suggestedReplyBadSuggestionReasonsBottomSheet.A00 = jxv;
            suggestedReplyBadSuggestionReasonsBottomSheet.overrideColorScheme = suggestedReplyControlBottomSheet.A1U();
            suggestedReplyBadSuggestionReasonsBottomSheet.A0x(suggestedReplyControlBottomSheet.A00, "SuggestedReplyBadSuggestionReasonsBottomSheet");
        }
    }
}
