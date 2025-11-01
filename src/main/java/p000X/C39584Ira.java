package p000X;

/* renamed from: X.Ira, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39584Ira extends J18 {
    public final C41765JnA A00;

    public C39584Ira(C41765JnA c41765JnA) {
        C24750yX.A0G(c41765JnA, 1);
        this.A00 = c41765JnA;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39584Ira) && C24750yX.areEqual(this.A00, ((C39584Ira) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Data(data=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
