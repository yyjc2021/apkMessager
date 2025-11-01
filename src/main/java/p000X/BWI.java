package p000X;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes6.dex */
public final class BWI extends C0JW implements InterfaceC21900AcK {
    public final LinkedHashMap A00;
    public final List A01;

    public BWI(LinkedHashMap linkedHashMap) {
        this.A00 = linkedHashMap;
        Collection collectionValues = linkedHashMap.values();
        C24750yX.A0C(collectionValues);
        this.A01 = AbstractC12100Xa.A0m(collectionValues);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof BWI) && C24750yX.areEqual(this.A00, ((BWI) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public BWI() {
        this(C18N.A10());
    }
}
