package p000X;

/* renamed from: X.389, reason: invalid class name */
/* loaded from: classes2.dex */
public final class AnonymousClass389 extends C3A3 {
    public Integer A00;

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof AnonymousClass389) && C24750yX.areEqual(this.A00, ((AnonymousClass389) obj).A00));
    }

    public int hashCode() {
        Integer num = this.A00;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FallbackToOriginalURL(bestAllowlistedSide=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
