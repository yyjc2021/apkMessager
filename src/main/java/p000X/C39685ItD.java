package p000X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.ItD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39685ItD extends J1H {
    public final List A00;
    public final List A01;

    public C39685ItD(List list) {
        this.A00 = list;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : list) {
            if (obj instanceof KPK) {
                arrayListA0t.add(obj);
            }
        }
        this.A01 = arrayListA0t;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39685ItD) && C24750yX.areEqual(this.A00, ((C39685ItD) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Active(rows=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
