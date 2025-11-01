package p000X;

/* renamed from: X.AzO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23230AzO extends CP9 {
    public final Exception A00;

    public C23230AzO(Exception exc) {
        this.A00 = exc;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C23230AzO) && C24750yX.areEqual(this.A00, ((C23230AzO) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(AbstractC56223RyW.A00(6));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
