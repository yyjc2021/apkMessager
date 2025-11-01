package p000X;

import android.view.MotionEvent;
import android.view.View;

/* renamed from: X.J8h, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40286J8h {
    public View A00;
    public InterfaceC44629Kzn A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;

    public final void A00() {
        if (!this.A02 || this.A05) {
            return;
        }
        if (!this.A03) {
            this.A05 = true;
            this.A02 = false;
            InterfaceC44629Kzn interfaceC44629Kzn = this.A01;
            if (interfaceC44629Kzn != null) {
                interfaceC44629Kzn.CS0(this.A00, 1);
            }
        }
        this.A03 = false;
    }

    public final void A01(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 || motionEvent.getAction() == 2) {
            if (!this.A05) {
                this.A02 = false;
                this.A03 = true;
                return;
            } else {
                this.A04 = false;
                this.A02 = false;
                this.A05 = false;
                return;
            }
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && !this.A02 && this.A04 && !this.A05) {
            this.A05 = true;
            InterfaceC44629Kzn interfaceC44629Kzn = this.A01;
            if (interfaceC44629Kzn != null) {
                interfaceC44629Kzn.CS0(this.A00, 1);
            }
        }
    }
}
