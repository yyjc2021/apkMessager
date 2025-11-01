package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.text.style.TextAppearanceSpan;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class HV3 implements InterfaceC89164Ds {
    public final int A00;
    public final int A01;
    public final int A02;
    public final Context A03;

    public HV3(Context context, int i, int i2, int i3) {
        this.A03 = context;
        this.A02 = i;
        this.A01 = i2;
        this.A00 = i3;
    }

    @Override // p000X.InterfaceC89164Ds
    public List ALt(JTX jtx) {
        C24750yX.A0G(jtx, 0);
        String string = jtx.A02.toString().subSequence(jtx.A01, jtx.A00).toString();
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (string.charAt(i2) == '\n') {
                i++;
            }
        }
        Context context = this.A03;
        DisplayMetrics displayMetricsA08 = C18O.A08(context);
        C24750yX.A0C(displayMetricsA08);
        C39427Ior c39427Ior = new C39427Ior();
        ((AbstractC42158Jyd) c39427Ior).A01 = -16777216;
        ((AbstractC42158Jyd) c39427Ior).A00 = TypedValue.applyDimension(2, 20.0f, displayMetricsA08);
        c39427Ior.A02 = i;
        c39427Ior.A03 = AbstractC36435HSq.A0W();
        c39427Ior.A04 = AbstractC36435HSq.A0a();
        c39427Ior.A00 = TypedValue.applyDimension(1, 4.0f, displayMetricsA08);
        c39427Ior.A01 = 4.0f;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int i3 = this.A02;
        ((AbstractC42158Jyd) c39427Ior).A01 = i3;
        Paint paint = ((AbstractC42158Jyd) c39427Ior).A02;
        if (paint != null) {
            paint.setColor(i3);
        }
        ((AbstractC42158Jyd) c39427Ior).A00 = TypedValue.applyDimension(1, 12.0f, C18O.A08(context));
        return AbstractC16250gj.A1H(new TextAppearanceSpan(context, jtx.A04 ? this.A01 : this.A00), c39427Ior);
    }
}
