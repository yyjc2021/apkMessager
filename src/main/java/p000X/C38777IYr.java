package p000X;

import android.view.View;
import android.widget.CompoundButton;
import com.facebook.orca.R;

/* renamed from: X.IYr */
/* loaded from: classes8.dex */
public final class C38777IYr extends AbstractViewOnClickListenerC38781IZb {
    public final /* synthetic */ IZK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C38777IYr(View view, IZK izk) {
        super(AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b08ab), izk);
        this.A00 = izk;
        izk.A08.A04.add(this);
        C2KC.A01(super.A00, C0RG.A06);
        A00(this);
    }

    public static void A00(C38777IYr c38777IYr) {
        PeY peY = c38777IYr.A00.A08.A00;
        CompoundButton compoundButton = (CompoundButton) ((AbstractViewOnClickListenerC38781IZb) c38777IYr).A00;
        PeY peY2 = PeY.A04;
        compoundButton.setChecked(C18O.A1W(peY, peY2));
        C0AH.A0G(compoundButton, compoundButton.getResources().getString(peY == peY2 ? 2132027210 : 2132027209));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA05 = C0DX.A05(-948481493);
        JY3 jy3 = this.A00.A08;
        PeY peY = jy3.A00;
        PeY peY2 = PeY.A04;
        if (peY == peY2) {
            peY2 = PeY.A03;
        }
        jy3.A00 = peY2;
        for (InterfaceC44105KrB interfaceC44105KrB : jy3.A04) {
            if (interfaceC44105KrB instanceof IZZ) {
                C41793Jng c41793Jng = ((IZZ) interfaceC44105KrB).A00;
                if (c41793Jng.A0n) {
                    C41793Jng.A01(c41793Jng);
                }
            } else if (interfaceC44105KrB instanceof C38777IYr) {
                A00((C38777IYr) interfaceC44105KrB);
            } else if (interfaceC44105KrB instanceof IZV) {
                IZK izk = ((IZV) interfaceC44105KrB).A00;
                IZK.A00(izk, izk.A06(), KD2.A00(((AbstractC41979JtA) izk).A05));
            }
        }
        C0DX.A0B(633406878, iA05);
    }
}
