package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C5G extends AbstractC26045CPo {
    public Exception A00 = null;

    public C5G() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5G) && C24750yX.areEqual(this.A00, ((C5G) obj).A00));
    }

    public int hashCode() {
        Exception exc = this.A00;
        if (exc != null) {
            return exc.hashCode();
        }
        return 0;
    }
}
