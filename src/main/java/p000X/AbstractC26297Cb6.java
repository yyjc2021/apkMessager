package p000X;

import com.facebook.messaging.business.marketingmessaging.optinbottomsheet.MarketingMessagesStatusManagerBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.Cb6 */
/* loaded from: classes6.dex */
public abstract class AbstractC26297Cb6 {
    public static final void A00(C0X0 c0x0, E6M e6m, ThreadKey threadKey, ThreadSummary threadSummary, boolean z) {
        AbstractC93754aD.A1K(c0x0, threadKey);
        if (C0A8.A01(c0x0)) {
            MarketingMessagesStatusManagerBottomSheetFragment marketingMessagesStatusManagerBottomSheetFragment = new MarketingMessagesStatusManagerBottomSheetFragment();
            marketingMessagesStatusManagerBottomSheetFragment.A00 = e6m;
            marketingMessagesStatusManagerBottomSheetFragment.A01 = threadKey;
            marketingMessagesStatusManagerBottomSheetFragment.A02 = threadSummary;
            marketingMessagesStatusManagerBottomSheetFragment.A03 = z;
            String string = AbstractC165617oR.A0j(threadKey).toString();
            String strA0r = AbstractC165617oR.A0r(threadKey.A02);
            if (string == null || strA0r == null) {
                return;
            }
            marketingMessagesStatusManagerBottomSheetFragment.A0x(c0x0, "MarketingMessagesStatusManagerBottomSheetFragment");
        }
    }
}
