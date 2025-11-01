package p000X;

import android.view.ViewGroup;

/* renamed from: X.6Y0 */
/* loaded from: classes4.dex */
public final class C6Y0 {
    public ViewGroup A00;
    public C40191pC A01;
    public C6YN A02;
    public C46805MQv A03;
    public C7QH A04;

    public static final void A00(C6Y0 c6y0) {
        C6Y2 c6y2;
        ViewGroup viewGroup;
        int i;
        C6Y2 c6y22;
        C6Y2 c6y23;
        C7QH c7qh = c6y0.A04;
        C46805MQv c46805MQv = c6y0.A03;
        if (c7qh != null) {
            if (c46805MQv == null) {
                C6YN c6yn = c6y0.A02;
                if (c6yn != null && (c6y23 = c6yn.A00.A02) != null) {
                    c6y23.A08.remove("legacy-banner-arbiter");
                    C6Y2.A02(c6y23);
                }
                if (c6y0.A03 == null) {
                    return;
                }
                viewGroup = c6y0.A00;
                C24750yX.A0F(viewGroup);
                i = 8;
            } else if (c7qh.A00 < c46805MQv.A00) {
                ViewGroup viewGroup2 = c6y0.A00;
                C24750yX.A0F(viewGroup2);
                viewGroup2.setVisibility(8);
                C6YN c6yn2 = c6y0.A02;
                if (c6yn2 == null || c6y0.A04 == null || (c6y2 = c6yn2.A00.A02) == null) {
                    return;
                } else {
                    c6y2.A08.remove("legacy-banner-arbiter");
                }
            } else {
                C6YN c6yn3 = c6y0.A02;
                if (c6yn3 != null && (c6y22 = c6yn3.A00.A02) != null) {
                    c6y22.A08.add("legacy-banner-arbiter");
                    C6Y2.A02(c6y22);
                }
                if (c6y0.A03 == null) {
                    return;
                }
                viewGroup = c6y0.A00;
                C24750yX.A0F(viewGroup);
                i = 0;
            }
            viewGroup.setVisibility(i);
            return;
        }
        if (c46805MQv == null) {
            return;
        }
        ViewGroup viewGroup3 = c6y0.A00;
        C24750yX.A0F(viewGroup3);
        viewGroup3.setVisibility(0);
        C6YN c6yn4 = c6y0.A02;
        if (c6yn4 == null || c6y0.A04 == null || (c6y2 = c6yn4.A00.A02) == null) {
            return;
        } else {
            c6y2.A08.add("legacy-banner-arbiter");
        }
        C6Y2.A02(c6y2);
    }
}
