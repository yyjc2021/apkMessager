package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KOJ implements InterfaceC44186KsU {
    public C41900JrL A00;

    public KOJ(C41900JrL c41900JrL) {
        this.A00 = c41900JrL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KOJ) && C24750yX.areEqual(this.A00, ((KOJ) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(errorInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public KOJ() {
        C41900JrL c41900JrL = new C41900JrL();
        c41900JrL.A00 = "";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c41900JrL;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}
