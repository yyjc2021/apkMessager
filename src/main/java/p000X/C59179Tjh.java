package p000X;

import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.Tjh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59179Tjh implements InterfaceC36431HSl, Serializable, Cloneable {
    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        abstractC30253EFc.A0r();
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        return obj != null && (this == obj || (obj instanceof C59179Tjh));
    }

    public int hashCode() {
        return Arrays.deepHashCode(C18N.A1Z());
    }

    public String toString() {
        return GTE.A00(this);
    }
}
