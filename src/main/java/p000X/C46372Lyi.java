package p000X;

import com.facebook.fig.deprecated.button.FigToggleButton;
import com.facebook.widget.text.BetterTextView;
import java.text.NumberFormat;

/* renamed from: X.Lyi */
/* loaded from: classes9.dex */
public final class C46372Lyi extends M2J {
    public int A00;
    public int A01;
    public int A02;
    public FigToggleButton A03;
    public FigToggleButton A04;
    public C47801MoU A05;
    public BetterTextView A06;
    public NumberFormat A07;

    public static void A00(C46372Lyi c46372Lyi) {
        c46372Lyi.A06.setText(c46372Lyi.A07.format(c46372Lyi.A00));
        c46372Lyi.A03.setChecked(AbstractC165627oS.A1W(c46372Lyi.A00, c46372Lyi.A02));
        c46372Lyi.A04.setChecked(c46372Lyi.A00 < c46372Lyi.A01);
        C47801MoU c47801MoU = c46372Lyi.A05;
        if (c47801MoU != null) {
            c47801MoU.A00.A01.putExtra("extra_quantity", c46372Lyi.A00);
        }
    }
}
