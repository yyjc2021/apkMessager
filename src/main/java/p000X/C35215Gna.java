package p000X;

import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheet;
import com.facebook.messaging.communitymessaging.pausechat.fragment.PauseChatBottomSheetParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.mutators.DeleteThreadDialogFragment;

/* renamed from: X.Gna */
/* loaded from: classes7.dex */
public final class C35215Gna implements HNI {
    public final /* synthetic */ ThreadSummary A00;
    public final /* synthetic */ DeleteThreadDialogFragment A01;

    public C35215Gna(ThreadSummary threadSummary, DeleteThreadDialogFragment deleteThreadDialogFragment) {
        this.A01 = deleteThreadDialogFragment;
        this.A00 = threadSummary;
    }

    @Override // p000X.HNI
    public final void CH7() {
        C26331Cbi c26331Cbi = PauseChatBottomSheet.A05;
        C0X0 parentFragmentManager = this.A01.getParentFragmentManager();
        ThreadSummary threadSummary = this.A00;
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        String str = threadSummary.A1s;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = threadSummary.A0g;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        String strA0g = C18O.A0g(threadKey);
        long j = threadSummary.A06;
        PauseChatBottomSheetParams pauseChatBottomSheetParams = new PauseChatBottomSheetParams(threadKeyA0b, str, strA0g, "delete_chat_options", j);
        PauseChatBottomSheet pauseChatBottomSheet = new PauseChatBottomSheet();
        AbstractC22362AkN.A19(pauseChatBottomSheet, "bottom_sheet_params", pauseChatBottomSheetParams);
        pauseChatBottomSheet.A0x(parentFragmentManager, "PauseChatBottomSheet");
        AbstractC165627oS.A0a().A03(new CommunityMessagingLoggerModel(null, null, strA0g, String.valueOf(j), C18O.A0g(threadKeyA0b), null, "pause_chat_button", "delete_chat_options", "pause_chat_initiated", null, null, null));
    }
}
