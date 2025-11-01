package p000X;

/* loaded from: classes11.dex */
public final class S9I extends SZD {
    public EnumC56750SUk A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof S9I) && this.A00 == ((S9I) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Error(errorCode=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
