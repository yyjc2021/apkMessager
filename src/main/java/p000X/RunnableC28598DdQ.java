package p000X;

import com.facebook.messaging.encryptedbackups.restoreflow.bottomsheet.comprehension.EbRestoreComprehensionBottomSheetFragment;

/* renamed from: X.DdQ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28598DdQ implements Runnable {
    public static final String __redex_internal_original_name = "EbRestoreComprehensionBottomSheetController$checkChatHasBeenActive$1$1$1";
    public final /* synthetic */ C26863Ckn A00;

    public RunnableC28598DdQ(C26863Ckn c26863Ckn) {
        this.A00 = c26863Ckn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0X0 c0x0BjJ = this.A00.A00.A02.BjJ();
        if (c0x0BjJ != null) {
            String strA00 = C18M.A00(708);
            if (c0x0BjJ.A0a(strA00) == null) {
                new EbRestoreComprehensionBottomSheetFragment().A0t(c0x0BjJ, strA00);
            }
        }
    }
}
