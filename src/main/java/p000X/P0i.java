package p000X;

import android.view.View;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogButton;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P0i extends AbstractViewOnClickListenerC54166QxV {
    public final /* synthetic */ P0X A00;

    public P0i(C51755P0n c51755P0n, P0X p0x, QP1 qp1, QGS qgs, QGT qgt) {
        this.A00 = p0x;
        super.A00 = c51755P0n;
        this.A02 = qgs;
        this.A01 = qp1;
        this.A03 = qgt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractViewOnClickListenerC54166QxV, android.view.View.OnClickListener
    public void onClick(View view) {
        View viewFindViewById;
        int iA05 = C0DX.A05(1948138615);
        UpsellDialogButton upsellDialogButton = (UpsellDialogButton) view;
        upsellDialogButton.A01.setVisibility(8);
        upsellDialogButton.A00.setVisibility(0);
        view.setEnabled(false);
        View view2 = ((QZQ) this.A00).A01.mView;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b17f3)) != null) {
            viewFindViewById.setEnabled(false);
        }
        super.onClick(view);
        C0DX.A0B(173567412, iA05);
    }
}
