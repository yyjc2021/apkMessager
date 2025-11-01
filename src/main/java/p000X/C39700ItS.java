package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.ItS, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39700ItS extends AbstractC40255J6s {
    public C41746Jmr A00 = new C41746Jmr(null, true);

    public C39700ItS() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39700ItS) && C24750yX.areEqual(this.A00, ((C39700ItS) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(errorInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
