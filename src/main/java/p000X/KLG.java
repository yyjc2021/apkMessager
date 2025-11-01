package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KLG implements OXL {
    public EnumC44931LCz A00 = EnumC44931LCz.A0Q;

    public KLG() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.OXL
    public EnumC44931LCz B1X() {
        return this.A00;
    }

    @Override // p000X.OXL
    public boolean BDs() {
        return false;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof KLG) && this.A00 == ((KLG) obj).A00);
    }

    public int hashCode() {
        int iA06 = C18N.A06(this.A00);
        int iA00 = AbstractC56782gY.A00();
        return (((iA06 + iA00) * 31) + iA00) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoUploadConfig(namespace=");
        sbA0k.append(this.A00);
        boolean zA1b = AbstractC36440HSv.A1b(", shouldEnableDedupPolicy=", sbA0k);
        sbA0k.append(", setIsStreamingEnabled=");
        sbA0k.append(zA1b);
        sbA0k.append(", extraHeaders=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
