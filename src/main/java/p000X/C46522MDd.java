package p000X;

/* renamed from: X.MDd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46522MDd extends MN8 {
    public String A00;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof MN8) {
            return this.A00.equals(((C46522MDd) ((MN8) obj)).A00);
        }
        return false;
    }

    public final int hashCode() {
        return this.A00.hashCode() ^ 1000003;
    }

    public final String toString() {
        return AbstractC10760Rg.A0k("IntegrityTokenResponse{token=", this.A00, "}");
    }
}
