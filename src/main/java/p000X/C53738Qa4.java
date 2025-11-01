package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qa4, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53738Qa4 {
    public final List A00;
    public static final C53738Qa4 A02 = new C53738Qa4(AbstractC16250gj.A1H("Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"));
    public static final C53738Qa4 A01 = new C53738Qa4(AbstractC16250gj.A1H("Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"));

    public C53738Qa4(List list) {
        this.A00 = list;
        if (list.size() != 7) {
            throw AnonymousClass001.A0L("Day of week names must contain exactly 7 elements");
        }
        Iterator it = AbstractC16250gj.A1J(list).iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            if (AbstractC50863Ofy.A0d(this.A00, iA00).length() <= 0) {
                throw AnonymousClass001.A0L("A day-of-week name can not be empty");
            }
            for (int i = 0; i < iA00; i++) {
                if (C24750yX.areEqual(this.A00.get(iA00), this.A00.get(i))) {
                    throw C18O.A0S("Day-of-week names must be unique, but '", C18N.A0w(this.A00, iA00), "' was repeated");
                }
            }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C53738Qa4) && C24750yX.areEqual(this.A00, ((C53738Qa4) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", "DayOfWeekNames(", ")", this.A00, C55258ReA.A00, -1);
    }
}
