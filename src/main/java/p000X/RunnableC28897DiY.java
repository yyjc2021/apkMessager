package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.communitymessaging.adminassist.adminassistupsell.AdminAssistUnsendMessageUpsellBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DiY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28897DiY implements Runnable {
    public static final String __redex_internal_original_name = "AdminAssistUnsendMessageUpsellBottomSheet$showSuccessSnackBar$1$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ View A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ AdminAssistUnsendMessageUpsellBottomSheet A04;
    public final /* synthetic */ MigColorScheme A05;

    public RunnableC28897DiY(Context context, View view, C273418w c273418w, C273418w c273418w2, AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet, MigColorScheme migColorScheme) {
        this.A01 = view;
        this.A05 = migColorScheme;
        this.A04 = adminAssistUnsendMessageUpsellBottomSheet;
        this.A03 = c273418w;
        this.A00 = context;
        this.A02 = c273418w2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C273418w c273418w = this.A03;
        CHG chg = MigBottomSheetDialogFragment.A00;
        C93834aM c93834aM = (C93834aM) C273418w.A0D(c273418w);
        View view = this.A01;
        MigColorScheme migColorScheme = this.A05;
        AdminAssistUnsendMessageUpsellBottomSheet adminAssistUnsendMessageUpsellBottomSheet = this.A04;
        c93834aM.A01(DFJ.A01(this.A02, this.A00, adminAssistUnsendMessageUpsellBottomSheet, 14), view, migColorScheme, null, AbstractC22354AkF.A0x(adminAssistUnsendMessageUpsellBottomSheet, 2132018060), adminAssistUnsendMessageUpsellBottomSheet.getString(2132018059), 0);
    }
}
