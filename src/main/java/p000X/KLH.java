package p000X;

/* loaded from: classes8.dex */
public final class KLH implements OXL {
    public final int A00;
    public final EnumC44931LCz A01;
    public final boolean A02;

    public KLH(EnumC44931LCz enumC44931LCz, int i, boolean z) {
        C24750yX.A0G(enumC44931LCz, 1);
        this.A01 = enumC44931LCz;
        this.A02 = z;
        this.A00 = i;
    }

    @Override // p000X.OXL
    public EnumC44931LCz B1X() {
        return this.A01;
    }

    @Override // p000X.OXL
    public boolean BDs() {
        return this.A02;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KLH) {
                KLH klh = (KLH) obj;
                if (this.A01 != klh.A01 || this.A02 != klh.A02 || this.A00 != klh.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A01(C18N.A06(this.A01) * 31, this.A02) + this.A00) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImageUploadConfig(namespace=");
        sbA0k.append(this.A01);
        AbstractC36440HSv.A1S(sbA0k, AbstractC44809L6o.A00(169));
        sbA0k.append(", shouldEnableDedupPolicy=");
        sbA0k.append(this.A02);
        sbA0k.append(", bitmapQuality=");
        sbA0k.append(this.A00);
        sbA0k.append(", extraHeaders=");
        return AnonymousClass001.A0a(null, sbA0k);
    }

    public KLH() {
        this(EnumC44931LCz.A0Q, 100, false);
    }
}
