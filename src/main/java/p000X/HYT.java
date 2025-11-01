package p000X;

/* loaded from: classes8.dex */
public final class HYT {
    public final HYS A00;
    public final HYS A01;

    public HYT(HYS hys, HYS hys2) {
        C24750yX.A0G(hys, 1);
        this.A00 = hys;
        this.A01 = hys2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof HYT) {
                HYT hyt = (HYT) obj;
                if (!C24750yX.areEqual(this.A00, hyt.A00) || !C24750yX.areEqual(this.A01, hyt.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A00) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Snapshot(sessionCacheSnapshot=");
        sbA0k.append(this.A00);
        sbA0k.append(", sessionlessCacheSnapshot=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
