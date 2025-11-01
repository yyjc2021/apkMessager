package p000X;

import android.view.View;
import com.facebook.xapp.messaging.composer.suggested.event.SuggestedMessageClickEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aqf, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC22733Aqf implements View.OnClickListener {

    /* renamed from: $t */
    public final int f1010$t;
    public final int A00;
    public final Object A01;
    public final String A02;

    public ViewOnClickListenerC22733Aqf(C24932Bnl c24932Bnl, String str, int i) {
        this.f1010$t = 3;
        this.A01 = c24932Bnl;
        this.A02 = str;
        this.A00 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05;
        int i;
        switch (this.f1010$t) {
            case 0:
                EMP emp = (EMP) this.A01;
                String str = this.A02;
                int i2 = this.A00;
                InterfaceC36377HQc interfaceC36377HQc = (InterfaceC36377HQc) emp.A0D.get();
                if (interfaceC36377HQc != null) {
                    interfaceC36377HQc.Cg0(FN5.A03, Integer.valueOf(i2), "", str);
                    return;
                }
                return;
            case 1:
                iA05 = C0DX.A05(-719771996);
                InterfaceC36377HQc interfaceC36377HQc2 = (InterfaceC36377HQc) ((EMP) this.A01).A0D.get();
                if (interfaceC36377HQc2 != null) {
                    interfaceC36377HQc2.Cg0(FN5.A0D, Integer.valueOf(this.A00), "", this.A02);
                }
                i = -1751559449;
                break;
            case 2:
                iA05 = C0DX.A05(694290602);
                InterfaceC36377HQc interfaceC36377HQc3 = (InterfaceC36377HQc) ((EMP) this.A01).A0D.get();
                if (interfaceC36377HQc3 != null) {
                    interfaceC36377HQc3.Cg0(FN5.A0U, Integer.valueOf(this.A00), "", this.A02);
                }
                i = -1282108998;
                break;
            default:
                iA05 = C0DX.A05(-1450170994);
                C24932Bnl c24932Bnl = (C24932Bnl) this.A01;
                List list = C24932Bnl.A04;
                C4H5 c4h5 = c24932Bnl.A00;
                String str2 = this.A02;
                Integer numValueOf = Integer.valueOf(this.A00);
                C24750yX.A0G(str2, 0);
                SuggestedMessageClickEvent suggestedMessageClickEvent = new SuggestedMessageClickEvent();
                suggestedMessageClickEvent.A00 = numValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(suggestedMessageClickEvent);
                C113905Vz c113905Vz = new C113905Vz();
                c113905Vz.A02 = str2;
                c113905Vz.A0A = AbstractC93744aC.A0j();
                c4h5.ARf(AbstractC1519979g.A00(c113905Vz, AbstractC147366u7.A00(C0RG.A01), null));
                i = -382106678;
                break;
        }
        C0DX.A0B(i, iA05);
    }

    public ViewOnClickListenerC22733Aqf(EMP emp, String str, int i, int i2) {
        this.f1010$t = i2;
        if (i2 != 0) {
            this.A01 = emp;
            this.A02 = str;
            this.A00 = i;
        } else {
            this.A01 = emp;
            this.A02 = str;
            this.A00 = i;
        }
    }
}
