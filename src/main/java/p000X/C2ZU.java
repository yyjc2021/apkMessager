package p000X;

/* renamed from: X.2ZU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2ZU implements C4F8 {
    public final EnumC34131dQ A00;

    public /* synthetic */ C2ZU(EnumC34131dQ enumC34131dQ) {
        this.A00 = enumC34131dQ;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C2ZU) && this.A00 == ((C2ZU) obj).A00;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        EnumC34131dQ enumC34131dQ = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MdsIcon(iconName=");
        return AnonymousClass001.A0a(enumC34131dQ, sbA0k);
    }
}
