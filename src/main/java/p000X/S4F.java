package p000X;

/* loaded from: classes11.dex */
public final class S4F extends QMI {
    public InterfaceC60084U7b A00;

    @Override // p000X.QMI
    public int A00(EnumC56738STv enumC56738STv, int i) {
        return this.A00.A87(enumC56738STv, 0, i);
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S4F) && C24750yX.areEqual(this.A00, ((S4F) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HorizontalCrossAxisAlignment(horizontal=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
