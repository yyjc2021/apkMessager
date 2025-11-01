package p000X;

import com.facebook.smartcapture.components.ContourView;

/* loaded from: classes8.dex */
public final class KVC implements Runnable {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment$updateTextTip$1";
    public final /* synthetic */ C39017Iep A00;
    public final /* synthetic */ CharSequence A01;

    public KVC(C39017Iep c39017Iep, CharSequence charSequence) {
        this.A00 = c39017Iep;
        this.A01 = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContourView contourView = this.A00.A0A;
        if (contourView != null) {
            contourView.A0A.setText(this.A01);
        }
    }
}
