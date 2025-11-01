package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.widget.EditText;
import com.facebook.payments.p093ui.DollarIconEditText;

/* loaded from: classes8.dex */
public abstract class HTK extends EditText {
    public static Paint A04(DollarIconEditText dollarIconEditText) {
        dollarIconEditText.A01 = null;
        dollarIconEditText.A02 = "USD";
        dollarIconEditText.A03 = TKS.A00("USD");
        dollarIconEditText.A00 = 0.4f;
        return new Paint();
    }

    public static void A05(Context context, AttributeSet attributeSet, HTK htk) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A1A);
        AbstractC36439HSu.A0v(context, typedArrayObtainStyledAttributes, htk, 3);
        AbstractC36439HSu.A0y(context, typedArrayObtainStyledAttributes, htk, 1);
        AbstractC36439HSu.A0x(context, typedArrayObtainStyledAttributes, htk, 2);
        AbstractC36439HSu.A0w(context, typedArrayObtainStyledAttributes, htk);
        typedArrayObtainStyledAttributes.recycle();
    }
}
