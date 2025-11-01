package p000X;

/* renamed from: X.Nq7, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49531Nq7 implements OZU {
    public C58462jc A00;

    @Override // p000X.OZU
    public JT1 A9b() {
        return null;
    }

    @Override // p000X.OZU
    public C58462jc AAB() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C49531Nq7) && C24750yX.areEqual(this.A00, ((C49531Nq7) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        C58462jc c58462jc = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NativeTemplatesRootAction(fragment=");
        return AnonymousClass001.A0a(c58462jc, sbA0k);
    }
}
