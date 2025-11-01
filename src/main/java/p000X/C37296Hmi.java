package p000X;

import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;

/* renamed from: X.Hmi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37296Hmi extends FrameLayout {
    public TextView A00;
    public TextView A01;
    public SelfieCaptureLogger A02;
    public InterfaceC44340Kv1 A03;
    public C40242J6f A04;

    public final void A00() {
        K1O k1o = new K1O(this, 4);
        TextView textView = this.A01;
        C24750yX.A0F(textView);
        C40242J6f c40242J6f = this.A04;
        textView.setText(c40242J6f.A07);
        TextView textView2 = this.A00;
        C24750yX.A0F(textView2);
        textView2.setText(c40242J6f.A06);
        TextView textView3 = this.A00;
        C24750yX.A0F(textView3);
        K0A.A02(textView3, this, k1o, 73);
        SelfieCaptureLogger selfieCaptureLogger = this.A02;
        if (selfieCaptureLogger != null) {
            selfieCaptureLogger.logEvent("consent_disclaimer_shown_as_granted");
        }
    }

    public final void A01() {
        TextView textView = this.A01;
        C24750yX.A0F(textView);
        C40242J6f c40242J6f = this.A04;
        textView.setText(c40242J6f.A09);
        TextView textView2 = this.A00;
        C24750yX.A0F(textView2);
        textView2.setText(c40242J6f.A08);
        TextView textView3 = this.A00;
        C24750yX.A0F(textView3);
        K07.A01(textView3, this, 53);
        SelfieCaptureLogger selfieCaptureLogger = this.A02;
        if (selfieCaptureLogger != null) {
            selfieCaptureLogger.logEvent("consent_disclaimer_shown_as_withdrawn");
        }
    }
}
