package p000X;

import android.view.View;

/* loaded from: classes5.dex */
public final class A7f implements View.OnClickListener {
    public final View.OnClickListener A00;
    public final /* synthetic */ C176198Kj A01;

    public A7f(View.OnClickListener onClickListener, C176198Kj c176198Kj) {
        this.A01 = c176198Kj;
        this.A00 = onClickListener;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA09 = AbstractC165627oS.A09(view, 1368209800);
        C176198Kj c176198Kj = this.A01;
        View.OnClickListener onClickListener = this.A00;
        C273418w.A0G(c176198Kj.A09);
        if (!c176198Kj.A03 && onClickListener != null) {
            onClickListener.onClick(view);
        }
        C0DX.A0B(-1471024702, iA09);
    }
}
