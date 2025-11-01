package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Layout;
import android.util.AttributeSet;
import p000X.AbstractC1072351x;
import p000X.C0DX;
import p000X.HZO;

/* loaded from: classes8.dex */
public class DialogTitle extends HZO {
    public DialogTitle(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // p000X.HZO, android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        int lineCount;
        int iA06 = C0DX.A06(-1298431475);
        super.onMeasure(i, i2);
        Layout layout = getLayout();
        if (layout != null && (lineCount = layout.getLineCount()) > 0 && layout.getEllipsisCount(lineCount - 1) > 0) {
            setSingleLine(false);
            setMaxLines(2);
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, AbstractC1072351x.A0N, R.attr.textAppearanceMedium, R.style.TextAppearance.Medium);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                setTextSize(0, dimensionPixelSize);
            }
            typedArrayObtainStyledAttributes.recycle();
            super.onMeasure(i, i2);
        }
        C0DX.A0C(-927110089, iA06);
    }

    public DialogTitle(Context context) {
        super(context);
    }

    public DialogTitle(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.textViewStyle);
    }
}
