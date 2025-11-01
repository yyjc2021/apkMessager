package p000X;

import android.view.View;

/* renamed from: X.Ga6, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC34476Ga6 implements View.OnClickListener {
    public final /* synthetic */ C35023GjG A00;

    public ViewOnClickListenerC34476Ga6(C35023GjG c35023GjG) {
        this.A00 = c35023GjG;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(774830544);
        C35023GjG c35023GjG = this.A00;
        if (c35023GjG.A0A != null) {
            C0M4 c0m4 = c35023GjG.A04;
            if (AbstractC93734aB.A0I(c0m4).hasCallbacks(c35023GjG.A0A)) {
                AbstractC93734aB.A0I(c0m4).removeCallbacks(c35023GjG.A0A);
            }
        }
        c35023GjG.A01.setVisibility(8);
        EWA ewa = c35023GjG.A07.A00;
        C35021GjE c35021GjE = ewa.A09;
        if (c35021GjE != null) {
            int size = c35021GjE.A02.A04.size();
            c35021GjE.A00 = size;
            c35021GjE.A03.setPosition(0, size);
        }
        ewa.A0N = true;
        EWA.A03(ewa);
        ((GQH) c35023GjG.A06.get()).A02(C0RG.A0u, c35023GjG.A09.A08);
        C0DX.A0B(1425376397, iA05);
    }
}
