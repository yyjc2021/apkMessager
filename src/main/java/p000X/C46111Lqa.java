package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.Lqa */
/* loaded from: classes9.dex */
public final class C46111Lqa extends C0JW {
    public boolean A01 = true;
    public EnumC46654MKg A00 = null;

    public C46111Lqa() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C46111Lqa A00(EnumC46654MKg enumC46654MKg, boolean z) {
        C46111Lqa c46111Lqa = new C46111Lqa();
        c46111Lqa.A01 = z;
        c46111Lqa.A00 = enumC46654MKg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46111Lqa;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46111Lqa) {
                C46111Lqa c46111Lqa = (C46111Lqa) obj;
                if (this.A01 != c46111Lqa.A01 || this.A00 != c46111Lqa.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A06(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RedirectResult(isFallback=");
        sbA0k.append(this.A01);
        sbA0k.append(", reason=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
