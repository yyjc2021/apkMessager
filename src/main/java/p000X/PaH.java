package p000X;

import android.view.MotionEvent;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class PaH extends PaO {
    public float A00;
    public int A01;
    public long A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.PaO, p000X.QQ6
    public boolean A04(int i) {
        return this.A01 > 1 && !this.A03 && ((QQ6) this).A00 < this.A02 && super.A04(i);
    }

    @Override // p000X.PaO, p000X.QQ6
    public boolean A05(MotionEvent motionEvent) {
        super.A05(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked == 1) {
            boolean zOnMultiFingerTap = A04(4) ? ((InterfaceC55764Ro8) this.A06).onMultiFingerTap(this, this.A01) : false;
            A06();
            return zOnMultiFingerTap;
        }
        if (actionMasked != 2) {
            if (actionMasked == 5) {
                if (this.A04) {
                    this.A03 = true;
                }
                this.A01 = ((PaO) this).A04.size();
                return false;
            }
            if (actionMasked == 6) {
                this.A04 = true;
            }
        } else if (!this.A03) {
            Iterator itA11 = AnonymousClass001.A11(((PaO) this).A03);
            while (true) {
                if (!itA11.hasNext()) {
                    z = false;
                    break;
                }
                C52659Pr7 c52659Pr7 = (C52659Pr7) itA11.next();
                float fA01 = AbstractC165607oQ.A01(c52659Pr7.A00, c52659Pr7.A03);
                float fA012 = AbstractC165607oQ.A01(c52659Pr7.A02, c52659Pr7.A04);
                float f = this.A00;
                boolean z2 = fA01 > f || fA012 > f;
                this.A03 = z2;
                if (z2) {
                    break;
                }
            }
            this.A03 = z;
            return false;
        }
        return false;
    }
}
