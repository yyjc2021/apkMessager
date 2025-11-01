package p000X;

import android.content.Context;
import com.google.common.collect.ImmutableList;

/* renamed from: X.HAt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35999HAt implements Runnable {
    public static final String __redex_internal_original_name = "MessagingSearchEditHistoryFragment$dbHelperCallbacks$1$onAllRecentSearchesFetched$1";
    public final /* synthetic */ EVm A00;

    public RunnableC35999HAt(EVm eVm) {
        this.A00 = eVm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C35403GrT c35403GrT;
        EVm eVm = this.A00;
        Context context = eVm.getContext();
        if (context == null || (c35403GrT = (C35403GrT) AbstractC272018e.A07(context, 98622)) == null) {
            return;
        }
        EL0 el0 = EVm.A0J;
        ImmutableList immutableListDFf = ((C35344GqQ) C273418w.A0D(eVm.A0A)).DFf(null, eVm.A04);
        C24750yX.A0C(immutableListDFf);
        eVm.A03 = AbstractC33283Fmx.A00(c35403GrT, immutableListDFf);
        EVm.A02(eVm);
    }
}
