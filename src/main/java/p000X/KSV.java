package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.payments.p2m.attachreceipt.p089ui.AttachReceiptCopyButtonView;

/* loaded from: classes8.dex */
public final class KSV implements Runnable {
    public static final String __redex_internal_original_name = "BankItemViewHolder$2";
    public final /* synthetic */ C37608Hth A00;

    public KSV(C37608Hth c37608Hth) {
        this.A00 = c37608Hth;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37608Hth c37608Hth = this.A00;
        CallerContext callerContext = C37608Hth.A09;
        C37503Hry c37503Hry = c37608Hth.A02;
        C37608Hth c37608Hth2 = c37503Hry.A02;
        if (c37608Hth2 != null) {
            FbUserSession fbUserSession = c37503Hry.A00;
            C24750yX.A0G(fbUserSession, 0);
            AttachReceiptCopyButtonView attachReceiptCopyButtonView = c37608Hth2.A04;
            attachReceiptCopyButtonView.A0U(AbstractC93734aB.A0B(attachReceiptCopyButtonView), fbUserSession, false);
            c37608Hth2.A00.removeCallbacks(c37608Hth2.A08);
        }
        c37503Hry.A02 = null;
    }
}
