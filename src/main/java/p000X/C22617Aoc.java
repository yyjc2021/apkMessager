package p000X;

import android.content.res.Resources;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;

/* renamed from: X.Aoc */
/* loaded from: classes6.dex */
public final class C22617Aoc implements HPE {

    /* renamed from: $t */
    public final int f992$t;
    public final Object A00;

    public C22617Aoc(Object obj, int i) {
        this.f992$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HPE
    public void CYx() {
        switch (this.f992$t) {
            case 0:
                FhG fhG = ((EGJ) this.A00).A0c;
                if (fhG != null) {
                    fhG.A04();
                    break;
                }
                break;
            case 1:
                C27561Cxa c27561Cxa = (C27561Cxa) this.A00;
                if (!c27561Cxa.A04.A00()) {
                    if (!c27561Cxa.A0I) {
                        c27561Cxa.A0I = true;
                        c27561Cxa.A0G.invoke();
                        break;
                    } else {
                        c27561Cxa.A01(null);
                        break;
                    }
                }
                break;
            default:
                C23331B4a c23331B4a = (C23331B4a) this.A00;
                if (!c23331B4a.A0E.A00()) {
                    if (!c23331B4a.A0A) {
                        c23331B4a.A0A = true;
                        C23331B4a.A02(c23331B4a);
                        break;
                    } else {
                        C23331B4a.A01(c23331B4a);
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.HPE
    public void CYz() throws Resources.NotFoundException {
        MontageMetadata montageMetadata;
        switch (this.f992$t) {
            case 0:
                EGJ egj = (EGJ) this.A00;
                if (egj.A1j()) {
                    ((HXO) egj.A1c.get()).A00(AbstractC76793hO.A00(225));
                    egj.A1d();
                    return;
                }
                MontageCard montageCard = egj.A0T;
                if (montageCard == null || (montageMetadata = montageCard.A0A) == null || !montageMetadata.A0P) {
                    return;
                }
                egj.A22.CIM(C0RG.A01);
                return;
            case 1:
                C27561Cxa c27561Cxa = (C27561Cxa) this.A00;
                if (c27561Cxa.A04.A00() || !c27561Cxa.A0I) {
                    return;
                }
                c27561Cxa.A0I = false;
                c27561Cxa.A0G.invoke();
                return;
            default:
                C23331B4a c23331B4a = (C23331B4a) this.A00;
                if (c23331B4a.A0E.A00() || !c23331B4a.A0A) {
                    return;
                }
                c23331B4a.A0A = false;
                C81433qH c81433qH = c23331B4a.A04;
                if (c81433qH == null) {
                    C24750yX.A0O("notesLogger");
                    throw C0RU.createAndThrow();
                }
                C81433qH.A06(c81433qH, 27, 1);
                C23331B4a.A02(c23331B4a);
                return;
        }
    }
}
