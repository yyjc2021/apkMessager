package p000X;

import java.util.List;

/* renamed from: X.IfN */
/* loaded from: classes8.dex */
public final class C39051IfN extends J0S {
    public C46408Lzd A00;
    public List A01;
    public List A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39051IfN) {
                C39051IfN c39051IfN = (C39051IfN) obj;
                if (!C24750yX.areEqual(this.A01, c39051IfN.A01) || !C24750yX.areEqual(this.A02, c39051IfN.A02) || this.A03 != c39051IfN.A03 || !C24750yX.areEqual(this.A00, c39051IfN.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AnonymousClass002.A03(this.A02, C18N.A06(this.A01)), this.A03) + AnonymousClass001.A00(this.A00);
    }
}
