package p000X;

import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.70M, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C70M implements InterfaceC21900AcK {
    public final ImmutableList A00;
    public final ImmutableList A01;
    public final boolean A02;

    public C70M(ImmutableList immutableList, ImmutableList immutableList2, boolean z) {
        if (immutableList == null) {
            C2N6.A07(immutableList, "commands");
            throw C0RU.createAndThrow();
        }
        this.A00 = immutableList;
        this.A01 = immutableList2;
        this.A02 = z;
    }

    @NeverInline
    public static void A00(InterfaceC1518978u interfaceC1518978u) {
        interfaceC1518978u.Cvj(new C70M(ImmutableList.m410of(), ImmutableList.m410of(), false));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C70M) {
                C70M c70m = (C70M) obj;
                if (!C24750yX.areEqual(this.A00, c70m.A00) || !C24750yX.areEqual(this.A01, c70m.A01) || this.A02 != c70m.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A04(this.A01, C2N6.A03(this.A00)), this.A02);
    }
}
