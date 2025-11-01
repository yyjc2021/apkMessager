package p000X;

import com.facebook.locationsharing.core.models.Location;
import java.util.Iterator;

/* renamed from: X.NqN */
/* loaded from: classes9.dex */
public final class C49546NqN implements OWR {
    public final /* synthetic */ C46176Lsl A00;

    public C49546NqN(C46176Lsl c46176Lsl) {
        this.A00 = c46176Lsl;
    }

    @Override // p000X.OWR
    public void C3G(MM9 mm9) {
        Iterator it = ((AbstractC40987JaH) this.A00).A00.iterator();
        while (it.hasNext()) {
            ((HRT) it.next()).onError(mm9);
        }
    }

    @Override // p000X.OWR
    public void CDB(C48673NGf c48673NGf) {
        try {
            Location locationA00 = AbstractC47206MeF.A00(c48673NGf);
            Iterator it = ((AbstractC40987JaH) this.A00).A00.iterator();
            while (it.hasNext()) {
                ((InterfaceC36417HRx) it.next()).onSuccess(locationA00);
            }
        } catch (J00 e) {
            Iterator it2 = ((AbstractC40987JaH) this.A00).A00.iterator();
            while (it2.hasNext()) {
                ((HRT) it2.next()).onError(e);
            }
        }
    }
}
