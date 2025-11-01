package p000X;

import android.os.Build;
import android.util.TypedValue;
import android.widget.TextView;

/* renamed from: X.Jaa */
/* loaded from: classes8.dex */
public abstract class AbstractC41003Jaa {
    public static void A00(TextView textView, float f, int i) {
        if (Build.VERSION.SDK_INT >= 34) {
            JBM.A00(textView, f, i);
        } else {
            A01(textView, Math.round(TypedValue.applyDimension(i, f, AbstractC36437HSs.A0X(textView))));
        }
    }

    public static void A01(TextView textView, int i) {
        C06D.A00(i);
        if (i != textView.getPaint().getFontMetricsInt(null)) {
            textView.setLineSpacing(i - r0, 1.0f);
        }
    }
}
