package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.search.messages.bottomsheet.SyncingChatHistoryBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* renamed from: X.HCt */
/* loaded from: classes7.dex */
public final class RunnableC36051HCt implements Runnable {
    public static final String __redex_internal_original_name = "SyncingChatHistoryBottomsheetFragment$onViewCreated$runnable$1";
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ SyncingChatHistoryBottomsheetFragment A01;

    public RunnableC36051HCt(FbUserSession fbUserSession, SyncingChatHistoryBottomsheetFragment syncingChatHistoryBottomsheetFragment) {
        this.A01 = syncingChatHistoryBottomsheetFragment;
        this.A00 = fbUserSession;
    }

    @Override // java.lang.Runnable
    public void run() {
        SyncingChatHistoryBottomsheetFragment syncingChatHistoryBottomsheetFragment = this.A01;
        C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
        if (syncingChatHistoryBottomsheetFragment.A00 <= syncingChatHistoryBottomsheetFragment.A01) {
            AbstractC272018e.A05(68036);
            C41331rM.A08(this.A00, syncingChatHistoryBottomsheetFragment.A06);
            LithoView lithoView = syncingChatHistoryBottomsheetFragment.A02;
            if (lithoView == null) {
                C24750yX.A0O("contentView");
                throw C0RU.createAndThrow();
            }
            lithoView.A11(SyncingChatHistoryBottomsheetFragment.A06(syncingChatHistoryBottomsheetFragment));
        }
        syncingChatHistoryBottomsheetFragment.A04.postDelayed(this, 2000L);
    }
}
