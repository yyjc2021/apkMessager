package p000X;

import com.google.android.material.datepicker.CalendarConstraints;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KIg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42709KIg implements InterfaceC44478KxK {
    @Override // p000X.InterfaceC44478KxK
    public int As9() {
        return 1;
    }

    @Override // p000X.InterfaceC44478KxK
    public boolean BcS(List list, long j) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CalendarConstraints.DateValidator dateValidator = (CalendarConstraints.DateValidator) it.next();
            if (dateValidator != null && dateValidator.BcR(j)) {
                return true;
            }
        }
        return false;
    }
}
