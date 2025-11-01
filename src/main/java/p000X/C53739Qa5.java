package p000X;

import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qa5, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53739Qa5 {
    public final List A00;
    public static final C53739Qa5 A02 = new C53739Qa5(AbstractC16250gj.A1H("January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"));
    public static final C53739Qa5 A01 = new C53739Qa5(AbstractC16250gj.A1H("Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"));

    public C53739Qa5(List list) {
        this.A00 = list;
        if (list.size() != 12) {
            throw AnonymousClass001.A0L("Month names must contain exactly 12 elements");
        }
        Iterator it = AbstractC16250gj.A1J(list).iterator();
        while (it.hasNext()) {
            int iA00 = ((AbstractC09700Me) it).A00();
            if (AbstractC50863Ofy.A0d(this.A00, iA00).length() <= 0) {
                throw AnonymousClass001.A0L("A month name can not be empty");
            }
            for (int i = 0; i < iA00; i++) {
                if (C24750yX.areEqual(this.A00.get(iA00), this.A00.get(i))) {
                    throw C18O.A0S("Month names must be unique, but '", C18N.A0w(this.A00, iA00), "' was repeated");
                }
            }
        }
    }

    public boolean equals(Object obj) {
        return (obj instanceof C53739Qa5) && C24750yX.areEqual(this.A00, ((C53739Qa5) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", "MonthNames(", ")", this.A00, C55259ReB.A00, -1);
    }
}
