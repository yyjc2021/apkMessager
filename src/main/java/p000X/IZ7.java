package p000X;

import android.os.CountDownTimer;
import com.facebook.resources.p103ui.FbTextView;

/* loaded from: classes8.dex */
public final class IZ7 extends AbstractC41979JtA {
    public CountDownTimer A00;
    public JQB A01;
    public J8Q A02;
    public InterfaceC90164Io A03;
    public FbTextView A04;
    public boolean A05;

    @Override // p000X.AbstractC41979JtA
    public void A0C() {
        super.A0C();
        FbTextView fbTextView = this.A04;
        if (fbTextView != null) {
            fbTextView.setVisibility(0);
            this.A00.start();
        }
    }
}
