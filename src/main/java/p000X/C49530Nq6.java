package p000X;

/* renamed from: X.Nq6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49530Nq6 implements OZU {
    public JT1 A00;

    @Override // p000X.OZU
    public JT1 A9b() {
        return this.A00;
    }

    @Override // p000X.OZU
    public C58462jc AAB() {
        return null;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C49530Nq6) && C24750yX.areEqual(this.A00, ((C49530Nq6) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        JT1 jt1 = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BloksRootAction(parseResult=");
        return AnonymousClass001.A0a(jt1, sbA0k);
    }
}
