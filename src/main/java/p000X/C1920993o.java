package p000X;

import java.util.List;

/* renamed from: X.93o */
/* loaded from: classes5.dex */
public final class C1920993o {
    public final List A00;

    public C1920993o(List list) {
        C24750yX.A0G(list, 1);
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C1920993o) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC12100Xa.A0b(", ", "WindowLayoutInfo{ DisplayFeatures[", "] }", this.A00, null, -1);
    }
}
