package p000X;

/* renamed from: X.7ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159947ed implements InterfaceC44494Kxb {
    public String A00;

    @Override // p000X.InterfaceC44494Kxb
    public String AgR() {
        return "timestamp_placeholder";
    }

    @Override // p000X.InterfaceC44494Kxb
    public boolean Ar2() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C159947ed) && C24750yX.areEqual(this.A00, ((C159947ed) obj).A00));
    }

    public int hashCode() {
        String str = this.A00;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return AbstractC93764aE.A0b("TimestampPlaceholderSectionContent(placeholder=", this.A00);
    }
}
