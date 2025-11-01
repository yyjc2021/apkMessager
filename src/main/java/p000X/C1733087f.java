package p000X;

import com.google.common.collect.ImmutableList;
import java.util.List;

/* renamed from: X.87f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C1733087f implements InterfaceC163247k8 {
    public List A00;

    @Override // p000X.InterfaceC163247k8
    public ImmutableList BMI(InterfaceC78183kB interfaceC78183kB) {
        return C18N.A0d(this.A00);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        return C24750yX.areEqual(this.A00, ((C1733087f) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }
}
