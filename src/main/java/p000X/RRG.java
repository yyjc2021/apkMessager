package p000X;

import android.widget.TextView;

/* loaded from: classes10.dex */
public final class RRG implements Runnable {
    public static final String __redex_internal_original_name = "NoFaceTrackerChallenge$countdown$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C53481QJg A01;

    public RRG(C53481QJg c53481QJg, int i) {
        this.A01 = c53481QJg;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C52767Pt3 c52767Pt3B25 = this.A01.A03.B25();
        String strValueOf = String.valueOf(5 - this.A00);
        TextView textView = c52767Pt3B25.A00.A04;
        if (textView != null) {
            textView.setText(strValueOf);
        }
    }
}
