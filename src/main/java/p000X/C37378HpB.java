package p000X;

import android.R;
import android.content.res.ColorStateList;

/* renamed from: X.HpB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37378HpB extends C37340HoD {
    public static final int[][] A02 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList A00;
    public boolean A01;

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-699965372);
        super.onAttachedToWindow();
        if (this.A01 && getButtonTintList() == null) {
            this.A01 = true;
            ColorStateList colorStateList = this.A00;
            if (colorStateList == null) {
                int iA01 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f04023d);
                int iA012 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f040246);
                int iA013 = AbstractC41120JcV.A01(this, com.facebook.orca.R.attr._name_removed__res_0x7f04024f);
                colorStateList = new ColorStateList(A02, new int[]{AbstractC135836Yl.A00(1.0f, iA013, iA01), AbstractC135836Yl.A00(0.54f, iA013, iA012), AbstractC135836Yl.A00(0.38f, iA013, iA012), AbstractC135836Yl.A00(0.38f, iA013, iA012)});
                this.A00 = colorStateList;
            }
            setButtonTintList(colorStateList);
        }
        C0DX.A0C(-1503073769, iA06);
    }
}
