package p000X;

/* renamed from: X.LEt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44968LEt {
    public final InterfaceC50496OVj A00;

    public C44968LEt(InterfaceC50496OVj interfaceC50496OVj) {
        this.A00 = interfaceC50496OVj;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C44968LEt) && C24750yX.areEqual(this.A00, ((C44968LEt) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("BackButtonUpdated(backButtonOverride=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
