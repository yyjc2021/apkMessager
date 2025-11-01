package p000X;

import android.R;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

/* renamed from: X.2yj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65952yj extends TextView {
    public C3MY A00;

    public C65952yj(Context context) {
        super(context);
        setTextColor(context.getColor(R.color.white));
        AbstractC165617oR.A11(this, context.getColor(R.color.darker_gray));
        setTextSize(11.0f);
        setEllipsize(TextUtils.TruncateAt.END);
        setMaxLines(1);
        this.A00 = new C3MY();
    }

    public final void A00(boolean z) {
        C3MY c3my;
        StringBuilder sbA00;
        String str;
        if (z) {
            c3my = this.A00;
            sbA00 = AnonymousClass001.A0k();
            C3MY.A01(c3my, sbA00);
            str = " (p90 dur)=";
        } else {
            setMaxLines(3);
            c3my = this.A00;
            sbA00 = C3MY.A00(c3my);
            C3MY.A02(c3my, sbA00);
            str = " (90th %tile duration)=";
        }
        sbA00.append(str);
        ArrayList arrayList = c3my.A0A;
        double size = ((arrayList.size() - 1) * 0.9d) + 1.0d;
        double d = size % 1.0d;
        int i = (int) (size - d);
        Object obj = arrayList.get(i - 1);
        C24750yX.A0C(obj);
        int iA01 = AnonymousClass001.A01(obj);
        double dA01 = 0.0d;
        if (d != 0.0d && i < arrayList.size()) {
            dA01 = (AnonymousClass001.A01(arrayList.get(i)) - iA01) * d;
        }
        NumberFormat numberFormat = NumberFormat.getInstance(Locale.US);
        numberFormat.setMaximumFractionDigits(2);
        String str2 = numberFormat.format((iA01 + dA01) / 1000.0d);
        C24750yX.A0C(str2);
        sbA00.append(str2);
        setText(AnonymousClass001.A0g(sbA00, 's'));
    }
}
