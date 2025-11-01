package p000X;

/* renamed from: X.5YZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5YZ extends C4IM {
    public Integer A00;

    @Override // p000X.C4IM
    public Integer A01() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof C5YZ) && C24750yX.areEqual(this.A00, ((C5YZ) obj).A00));
    }

    public int hashCode() {
        Integer num = this.A00;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @Override // p000X.C4IM
    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FallbackToOriginalUrl(bestAllowlistedSize=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
