package p000X;

import android.view.View;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogButton;
import com.facebook.iorg.common.upsell.server.ZeroSmartUpsellButton;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* renamed from: X.P0j */
/* loaded from: classes10.dex */
public final class C51751P0j extends AbstractViewOnClickListenerC54166QxV {
    public final /* synthetic */ ZeroSmartUpsellButton A00;
    public final /* synthetic */ C51745P0c A01;

    public C51751P0j(ZeroSmartUpsellButton zeroSmartUpsellButton, C51755P0n c51755P0n, C51745P0c c51745P0c, QP1 qp1, QGS qgs, QGT qgt) {
        this.A01 = c51745P0c;
        this.A00 = zeroSmartUpsellButton;
        super.A00 = c51755P0n;
        this.A02 = qgs;
        super.A01 = qp1;
        this.A03 = qgt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractViewOnClickListenerC54166QxV, android.view.View.OnClickListener
    public void onClick(View view) {
        View viewFindViewById;
        int iA05 = C0DX.A05(2104297250);
        UpsellDialogButton upsellDialogButton = (UpsellDialogButton) view;
        upsellDialogButton.A01.setVisibility(8);
        upsellDialogButton.A00.setVisibility(0);
        view.setEnabled(false);
        View view2 = ((QZQ) this.A01).A01.mView;
        if (view2 != null && (viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b17f3)) != null) {
            viewFindViewById.setEnabled(false);
        }
        super.onClick(view);
        C0DX.A0B(-1546397198, iA05);
    }
}
