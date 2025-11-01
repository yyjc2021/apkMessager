package p000X;

/* renamed from: X.MDc, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46521MDc extends MN7 {
    public String A00;

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof MN7) && this.A00.equals(((C46521MDc) ((MN7) obj)).A00));
    }

    public final int hashCode() {
        return (this.A00.hashCode() ^ 1000003) * 1000003;
    }

    public final String toString() {
        String str = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("IntegrityTokenRequest{nonce=");
        sbA0k.append(str);
        sbA0k.append(", cloudProjectNumber=");
        return AbstractC165637oT.A0v(null, sbA0k);
    }
}
