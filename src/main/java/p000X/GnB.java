package p000X;

import com.facebook.messaging.search.lists.model.FTSMessageIndexProgress;
import com.facebook.messaging.search.messages.bottomsheet.SyncingChatHistoryBottomsheetFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* loaded from: classes7.dex */
public final class GnB implements InterfaceC75823dg {

    /* renamed from: $t */
    public final int f1877$t;
    public final Object A00;

    public GnB(Object obj, int i) {
        this.f1877$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75823dg
    public final void Bwh(FTSMessageIndexProgress fTSMessageIndexProgress) {
        switch (this.f1877$t) {
            case 0:
                C24750yX.A0G(fTSMessageIndexProgress, 0);
                ((C30237EEj) this.A00).A0T = AbstractC165627oS.A1W(fTSMessageIndexProgress.A01, fTSMessageIndexProgress.A00);
                break;
            case 1:
                C24750yX.A0G(fTSMessageIndexProgress, 0);
                SyncingChatHistoryBottomsheetFragment syncingChatHistoryBottomsheetFragment = (SyncingChatHistoryBottomsheetFragment) this.A00;
                float f = fTSMessageIndexProgress.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                syncingChatHistoryBottomsheetFragment.A00 = f;
                int i = fTSMessageIndexProgress.A01;
                if (i > 0) {
                    syncingChatHistoryBottomsheetFragment.A01 = i;
                    break;
                }
                break;
            default:
                C24750yX.A0G(fTSMessageIndexProgress, 0);
                if (fTSMessageIndexProgress.A01 > fTSMessageIndexProgress.A00) {
                    ((EWF) this.A00).A06 = C0RG.A00;
                }
                EWF ewf = (EWF) this.A00;
                ewf.A0F.A06(new RunnableC36005HAz(ewf));
                break;
        }
    }
}
