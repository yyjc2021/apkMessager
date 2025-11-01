package p000X;

import android.view.View;
import android.widget.CompoundButton;
import com.facebook.orca.R;

/* loaded from: classes8.dex */
public final class IYs extends AbstractViewOnClickListenerC38781IZb implements InterfaceC44105KrB, InterfaceC44295KuG {
    public final /* synthetic */ IZK A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IYs(View view, IZK izk) {
        super(AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0d0e), izk);
        this.A00 = izk;
        izk.A07.A02.add(this);
        izk.A08.A04.add(this);
        C2KC.A01(super.A00, C0RG.A06);
        A00(this);
    }

    public static void A00(IYs iYs) {
        CompoundButton compoundButton = (CompoundButton) ((AbstractViewOnClickListenerC38781IZb) iYs).A00;
        JY3 jy3 = iYs.A00.A08;
        compoundButton.setChecked(jy3.A02);
        C0AH.A0G(compoundButton, compoundButton.getResources().getString(jy3.A02 ? 2132027216 : 2132027215));
    }

    @Override // p000X.InterfaceC44295KuG
    public void Bsi() {
        IZK izk = this.A00;
        IZK.A01(izk, izk.A06(), KD2.A00(((AbstractC41979JtA) izk).A05));
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0046  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) {
        int iA05 = C0DX.A05(-1413819293);
        JY3 jy3 = this.A00.A08;
        jy3.A02 = !jy3.A02;
        for (InterfaceC44105KrB interfaceC44105KrB : jy3.A04) {
            if (interfaceC44105KrB instanceof IZZ) {
                C41793Jng c41793Jng = ((IZZ) interfaceC44105KrB).A00;
                if (c41793Jng.A0n) {
                    R7L r7l = c41793Jng.A07;
                    if (R7L.A00(r7l).BXJ()) {
                        JY3 jy32 = c41793Jng.A0W;
                        if (jy32 != null) {
                            float f = !jy32.A02 ? 0.0f : 1.0f;
                            R7L.A00(r7l).Cys(f);
                        }
                    }
                }
            } else if (interfaceC44105KrB instanceof IYs) {
                A00((IYs) interfaceC44105KrB);
            } else if (interfaceC44105KrB instanceof IZV) {
                IZK izk = ((IZV) interfaceC44105KrB).A00;
                IZK.A00(izk, izk.A06(), KD2.A00(((AbstractC41979JtA) izk).A05));
            }
        }
        C0DX.A0B(1855425338, iA05);
    }
}
