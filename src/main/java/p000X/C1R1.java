package p000X;

import com.facebook.perf.background.BackgroundStartupDetector;

/* renamed from: X.1R1 */
/* loaded from: classes2.dex */
public final class C1R1 {
    public Integer A00 = C0RG.A00;
    public final InterfaceC19400o0 A01;

    public C1R1() {
        C62342s4 c62342s4 = new C62342s4(this, 0);
        this.A01 = c62342s4;
        BackgroundStartupDetector.Companion.A06(c62342s4);
    }

    public static final void A00(C1R1 c1r1, Integer num) {
        Integer num2 = c1r1.A00;
        int iIntValue = num.intValue();
        if (iIntValue == 4) {
            num2 = C0RG.A0Y;
        } else if (iIntValue != 1) {
            if (iIntValue != 2) {
                if (iIntValue == 3 && num2.intValue() == 4) {
                    num2 = C0RG.A0N;
                }
            } else if (num2.intValue() == 4) {
                num2 = C0RG.A0C;
            }
        } else if (num2.intValue() == 0) {
            num2 = C0RG.A01;
        }
        c1r1.A00 = num2;
    }
}
