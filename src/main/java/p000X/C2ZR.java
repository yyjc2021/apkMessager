package p000X;

/* renamed from: X.2ZR, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZR implements C4F8 {
    public final EnumC34141dR A00;

    public boolean equals(Object obj) {
        return (obj instanceof C2ZR) && this.A00 == ((C2ZR) obj).A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        EnumC34141dR enumC34141dR = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MdsButtonIcon(iconName=");
        return AnonymousClass001.A0a(enumC34141dR, sbA0k);
    }
}
