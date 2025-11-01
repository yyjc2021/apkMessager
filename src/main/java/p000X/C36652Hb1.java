package p000X;

import java.util.List;

/* renamed from: X.Hb1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36652Hb1 {
    public final InterfaceC89304El A00;
    public final Object A01;
    public final List A02;

    public C36652Hb1(InterfaceC89304El interfaceC89304El, Object obj, List list) {
        this.A00 = interfaceC89304El;
        this.A01 = obj;
        this.A02 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C36652Hb1) {
                C36652Hb1 c36652Hb1 = (C36652Hb1) obj;
                if (!C24750yX.areEqual(this.A00, c36652Hb1.A00) || !C24750yX.areEqual(this.A01, c36652Hb1.A01) || !C24750yX.areEqual(this.A02, c36652Hb1.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((AnonymousClass001.A00(this.A00) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AbstractC93734aB.A02(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ResolveResult(resolvedNode=");
        sbA0k.append(this.A00);
        sbA0k.append(", resolvedState=");
        sbA0k.append(this.A01);
        sbA0k.append(", appliedStateUpdates=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}
