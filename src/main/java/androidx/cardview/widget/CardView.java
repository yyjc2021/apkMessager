package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$style.C01942;
import p000X.AbstractC125415vL;
import p000X.AbstractC125435vN;
import p000X.C125405vK;
import p000X.C125425vM;
import p000X.InterfaceC161107ga;

/* loaded from: classes4.dex */
public class CardView extends FrameLayout {
    public static final int[] A05 = {R.attr.colorBackground};
    public boolean A00;
    public boolean A01;
    public final Rect A02;
    public final Rect A03;
    public final InterfaceC161107ga A04;

    public CardView(Context context) {
        this(context, null);
    }

    public void A01(float f) {
        C125425vM c125425vM = (C125425vM) ((C125405vK) this.A04).A00;
        if (f != c125425vM.A01) {
            c125425vM.A01 = f;
            C125425vM.A00(null, c125425vM);
            c125425vM.invalidateSelf();
        }
    }

    public void A02(int i) {
        InterfaceC161107ga interfaceC161107ga = this.A04;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i);
        C125425vM c125425vM = (C125425vM) ((C125405vK) interfaceC161107ga).A00;
        if (colorStateListValueOf == null) {
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        c125425vM.A02 = colorStateListValueOf;
        c125425vM.A08.setColor(colorStateListValueOf.getColorForState(c125425vM.getState(), c125425vM.A02.getDefaultColor()));
        c125425vM.invalidateSelf();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i) {
        super.setMinimumHeight(i);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i) {
        super.setMinimumWidth(i);
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int i, int i2, int i3, int i4) {
    }

    public CardView(Context context, AttributeSet attributeSet, int i) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i);
        Rect rect = new Rect();
        this.A02 = rect;
        this.A03 = new Rect();
        C125405vK c125405vK = new C125405vK(this);
        this.A04 = c125405vK;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC125415vL.A00, i, C01942._name_removed__res_0x7f1f00ea);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(A05);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(getResources().getColor(fArr[2] > 0.5f ? C01872._name_removed__res_0x7f180003 : C01872._name_removed__res_0x7f18008e));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.A00 = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.A01 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        C125425vM c125425vM = new C125425vM(colorStateListValueOf, dimension);
        c125405vK.A00 = c125425vM;
        CardView cardView = c125405vK.A01;
        cardView.setBackgroundDrawable(c125425vM);
        cardView.setClipToOutline(true);
        cardView.setElevation(dimension2);
        AbstractC125435vN.A00(c125405vK, dimension3);
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f04015a);
    }
}
