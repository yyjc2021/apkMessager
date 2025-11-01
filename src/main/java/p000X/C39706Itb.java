package p000X;

/* renamed from: X.Itb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39706Itb extends J1K {
    public EnumC39789Iuw A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C39706Itb) && this.A00 == ((C39706Itb) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Connected(linkType=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
