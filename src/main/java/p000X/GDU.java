package p000X;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes7.dex */
public final class GDU {
    public final ImmutableList A00;
    public final boolean A01;
    public final ImmutableSet A02;
    public final Set A03;

    public GDU(ImmutableList immutableList, ImmutableSet immutableSet, Set set, boolean z) {
        C2N6.A07(immutableList, "dataSourceConfigurations");
        this.A00 = immutableList;
        this.A02 = immutableSet;
        this.A01 = z;
        this.A03 = Collections.unmodifiableSet(set);
    }

    private ImmutableSet A00() {
        if (this.A03.contains("selectedUsersFbIds")) {
            return this.A02;
        }
        synchronized (this) {
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GDU) {
                GDU gdu = (GDU) obj;
                if (!C24750yX.areEqual(this.A00, gdu.A00) || !C24750yX.areEqual(A00(), gdu.A00()) || this.A01 != gdu.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(A00(), (C2N6.A03(this.A00) * 31) - 1), this.A01);
    }
}
