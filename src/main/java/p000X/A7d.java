package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class A7d implements View.OnClickListener {
    public View.OnClickListener A00 = null;

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA09 = AbstractC165627oS.A09(view, -527075286);
        View.OnClickListener onClickListener = this.A00;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        C0DX.A0B(1729902123, iA09);
    }
}
