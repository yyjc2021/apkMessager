package p000X;

/* renamed from: X.Skv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57308Skv {
    public long A00;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C57308Skv) {
                long j = this.A00;
                long j2 = ((C57308Skv) obj).A00;
                long j3 = TVs.A01;
                if (j == j2) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        long j = this.A00;
        long j2 = TVs.A01;
        return AbstractC22358AkJ.A03(j);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("RippleConfiguration(color=");
        AbstractC56225RyY.A18(this.A00, sbA0k);
        sbA0k.append(", rippleAlpha=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
