package p000X;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.SMb, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56626SMb extends CustomFrameLayout {
    public static final C865641e A08 = C865641e.A03(150.0d, 12.0d);
    public View A00;
    public TextView A01;
    public TAY A02;
    public C113475Ty A03;
    public C113465Tw A04;
    public SettableFuture A05;
    public Integer A06;
    public boolean A07;

    public final void A0U(Integer num) {
        boolean z;
        View view;
        int i;
        View view2;
        int i2;
        if (this.A06 != num) {
            this.A06 = num;
            if (this.A07) {
                int iIntValue = num.intValue();
                z = true;
                if (iIntValue == 1) {
                    view2 = this.A00;
                    i2 = C01892.orca_blue_nux_bubble_left;
                } else if (iIntValue != 0) {
                    if (iIntValue == 2) {
                        view = this.A00;
                        i = C01892.orca_blue_nux_bubble_bottom;
                    }
                    z = false;
                } else {
                    view2 = this.A00;
                    i2 = C01892.orca_blue_nux_bubble_right;
                }
                view2.setBackgroundResource(i2);
            } else {
                view = this.A00;
                i = C01892.orca_blue_nux_bubble;
            }
            view.setBackgroundResource(i);
            z = false;
        } else {
            z = false;
        }
        Resources resources = getResources();
        int dimensionPixelSize = (int) (resources.getDisplayMetrics().widthPixels * 0.85f);
        if (z) {
            dimensionPixelSize = (dimensionPixelSize - resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190085)) + resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190079);
        }
        this.A01.setMaxWidth(Math.min(dimensionPixelSize, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190042)));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        View view;
        float f;
        float f2;
        TAY tay;
        int iA06 = C0DX.A06(1348346492);
        super.onSizeChanged(i, i2, i3, i4);
        Integer num = this.A06;
        if (num == C0RG.A00) {
            view = this.A00;
            f2 = i;
        } else {
            if (num != C0RG.A01) {
                if (num == C0RG.A0C) {
                    view = this.A00;
                    view.setPivotX(i / 2);
                    f = i2;
                    view.setPivotY(f);
                }
                tay = this.A02;
                if (tay != null) {
                    SAB.A00(tay.A00);
                }
                C0DX.A0C(-923517871, iA06);
            }
            view = this.A00;
            f2 = 0.0f;
        }
        view.setPivotX(f2);
        f = i2 / 2;
        view.setPivotY(f);
        tay = this.A02;
        if (tay != null) {
        }
        C0DX.A0C(-923517871, iA06);
    }
}
