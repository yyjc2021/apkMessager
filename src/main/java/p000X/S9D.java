package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S9D extends SZA {
    public C56849SYo A00;

    public S9D(C56849SYo c56849SYo) {
        this.A00 = c56849SYo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S9D) && C24750yX.areEqual(this.A00, ((S9D) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(error=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
