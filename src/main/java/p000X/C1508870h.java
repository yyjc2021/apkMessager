package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1508870h implements InterfaceC21900AcK {
    public final ImmutableList A00;
    public final boolean A01;

    @NeverInline
    public C1508870h(C70P c70p) {
        this.A01 = c70p.A01;
        ImmutableList immutableList = c70p.A00;
        if (immutableList != null) {
            this.A00 = immutableList;
        } else {
            C2N6.A07(immutableList, "mediaDrawerItems");
            throw C0RU.createAndThrow();
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1508870h) {
                C1508870h c1508870h = (C1508870h) obj;
                if (this.A01 != c1508870h.A01 || !C24750yX.areEqual(this.A00, c1508870h.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A05(this.A01));
    }
}
