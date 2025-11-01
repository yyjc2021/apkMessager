package p000X;

/* renamed from: X.Ip9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39445Ip9 extends AbstractC40101J0q {
    public final String A00;

    public C39445Ip9(String str) {
        C24750yX.A0G(str, 1);
        this.A00 = str;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39445Ip9) && C24750yX.areEqual(this.A00, ((C39445Ip9) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("OpenBrowser(link=", this.A00);
    }
}
