package p000X;

/* renamed from: X.7Jc, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C7Jc extends C0JW implements InterfaceC161597hN {
    public C5W0 A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C7Jc) && C24750yX.areEqual(this.A00, ((C7Jc) obj).A00));
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ProfileMention(selectedUser=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
