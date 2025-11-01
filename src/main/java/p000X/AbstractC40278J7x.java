package p000X;

import com.google.android.material.datepicker.SingleDateSelector;
import java.util.Iterator;

/* renamed from: X.J7x, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40278J7x {
    public void A00() {
        if (!(this instanceof C39310Imi)) {
            ((C39309Imh) this).A00.A02.setEnabled(false);
            return;
        }
        Iterator it = ((AbstractC37435Hqb) ((C39310Imi) this).A00).A00.iterator();
        while (it.hasNext()) {
            ((AbstractC40278J7x) it.next()).A00();
        }
    }

    public void A01(Object obj) {
        if (this instanceof C39310Imi) {
            Iterator it = ((AbstractC37435Hqb) ((C39310Imi) this).A00).A00.iterator();
            while (it.hasNext()) {
                ((AbstractC40278J7x) it.next()).A01(obj);
            }
        } else {
            C37434Hqa c37434Hqa = ((C39309Imh) this).A00;
            C37434Hqa.A07(c37434Hqa);
            c37434Hqa.A02.setEnabled(AnonymousClass001.A1S(((SingleDateSelector) c37434Hqa.A03).A00));
        }
    }
}
