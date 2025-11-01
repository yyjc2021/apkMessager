package p000X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes11.dex */
public final class S18 {
    public final Context A00 = C18N.A0D();

    public static final void A00(TextView textView, boolean z) {
        C24750yX.A0G(textView, 0);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i = (z ? 3 : 5) | 48;
        if (layoutParams2.gravity != i) {
            layoutParams2.gravity = i;
            textView.setLayoutParams(layoutParams2);
        }
    }

    public final void A01(TextView textView, int i) {
        C24750yX.A0G(textView, 0);
        if (i <= 0) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(AbstractC139756gQ.A00(AbstractC93734aB.A0B(textView), i));
        if (i <= 9) {
            textView.setPadding(0, 0, 0, 0);
        } else {
            int dimensionPixelSize = this.A00.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
            textView.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
        }
    }
}
