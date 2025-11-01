package p000X;

import android.view.View;
import com.facebook.iorg.common.upsell.p017ui.UpsellDialogButton;
import redex.C$StoreFenceHelper;

/* renamed from: X.P0h */
/* loaded from: classes10.dex */
public final class C51750P0h extends AbstractViewOnClickListenerC54166QxV {
    public final /* synthetic */ C51746P0d A00;

    public C51750P0h(C51755P0n c51755P0n, C51746P0d c51746P0d, QP1 qp1, QGS qgs, QGT qgt) {
        this.A00 = c51746P0d;
        super.A00 = c51755P0n;
        this.A02 = qgs;
        this.A01 = qp1;
        this.A03 = qgt;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.AbstractViewOnClickListenerC54166QxV, android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(1100087526);
        UpsellDialogButton upsellDialogButton = (UpsellDialogButton) view;
        upsellDialogButton.A01.setVisibility(8);
        upsellDialogButton.A00.setVisibility(0);
        view.setEnabled(false);
        super.onClick(view);
        C0DX.A0B(-264148449, iA05);
    }
}
