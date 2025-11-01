package p000X;

import java.util.List;

/* renamed from: X.70u, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70u extends C0JW implements InterfaceC21900AcK {
    public final List A00;

    public C70u(List list) {
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C70u) && C24750yX.areEqual(this.A00, ((C70u) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
