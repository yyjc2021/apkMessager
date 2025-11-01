package p000X;

import android.R;
import android.content.res.ColorStateList;
import androidx.appcompat.widget.AppCompatCheckBox;

/* renamed from: X.Hox, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37374Hox extends AppCompatCheckBox {
    public static final int[][] A02 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList A00;
    public boolean A01;

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1262754598);
        super.onAttachedToWindow();
        if (this.A01 && getButtonTintList() == null) {
            this.A01 = true;
            ColorStateList colorStateList = this.A00;
            if (colorStateList == null) {
                int[][] iArr = A02;
                int iA01 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f04023d);
                int iA012 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f04024f);
                int iA013 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f040246);
                colorStateList = new ColorStateList(iArr, new int[]{AbstractC135836Yl.A00(1.0f, iA012, iA01), AbstractC135836Yl.A00(0.54f, iA012, iA013), AbstractC135836Yl.A00(0.38f, iA012, iA013), AbstractC135836Yl.A00(0.38f, iA012, iA013)});
                this.A00 = colorStateList;
            }
            setButtonTintList(colorStateList);
        }
        C0DX.A0C(1972891852, iA06);
    }
}
