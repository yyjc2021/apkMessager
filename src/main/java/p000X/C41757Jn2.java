package p000X;

import java.util.List;

/* renamed from: X.Jn2, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41757Jn2 {
    public final List A00;
    public final boolean A01;
    public final boolean A02;
    public final boolean A03;

    public C41757Jn2(List list, boolean z, boolean z2, boolean z3) {
        this.A03 = z;
        this.A02 = z2;
        this.A01 = z3;
        this.A00 = list;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41757Jn2) {
                C41757Jn2 c41757Jn2 = (C41757Jn2) obj;
                if (this.A03 != c41757Jn2.A03 || this.A02 != c41757Jn2.A02 || this.A01 != c41757Jn2.A01 || !C24750yX.areEqual(this.A00, c41757Jn2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A03), this.A02), this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("WritePromptsState(isVisible=");
        sbA0k.append(this.A03);
        sbA0k.append(", isLoading=");
        sbA0k.append(this.A02);
        sbA0k.append(", isDisabled=");
        sbA0k.append(this.A01);
        sbA0k.append(", prompts=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C41757Jn2() {
        this(C17700kr.A00, true, true, true);
    }
}
