package p000X;

/* loaded from: classes8.dex */
public final class KPW implements InterfaceC44197Ksf {
    public C41746Jmr A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KPW) && C24750yX.areEqual(this.A00, ((KPW) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ShowErrorPopUp(errorInfo=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
