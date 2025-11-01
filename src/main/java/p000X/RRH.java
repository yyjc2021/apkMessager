package p000X;

import android.widget.TextView;
import com.facebook.smartcapture.docauth.CreditCardScannerResult;

/* loaded from: classes10.dex */
public final class RRH implements Runnable {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment$setCreditCardResult$1";
    public final /* synthetic */ CreditCardScannerResult A00;
    public final /* synthetic */ C39017Iep A01;

    public RRH(CreditCardScannerResult creditCardScannerResult, C39017Iep c39017Iep) {
        this.A01 = c39017Iep;
        this.A00 = creditCardScannerResult;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39017Iep c39017Iep = this.A01;
        TextView textView = c39017Iep.A09;
        C24750yX.A0F(textView);
        textView.setVisibility(0);
        TextView textView2 = c39017Iep.A09;
        C24750yX.A0F(textView2);
        textView2.setText(this.A00.getDisplayFormat());
        TextView textView3 = c39017Iep.A09;
        C24750yX.A0F(textView3);
        textView3.animate().alpha(1.0f).setDuration(300L).start();
    }
}
