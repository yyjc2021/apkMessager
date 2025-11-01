package p000X;

/* renamed from: X.Jmw */
/* loaded from: classes8.dex */
public final class C41751Jmw {
    public final Integer A00;
    public final boolean A01;
    public final boolean A02;

    public C41751Jmw(Integer num, boolean z, boolean z2) {
        C24750yX.A0G(num, 4);
        this.A02 = z;
        this.A01 = z2;
        this.A00 = num;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41751Jmw) {
                C41751Jmw c41751Jmw = (C41751Jmw) obj;
                if (this.A02 != c41751Jmw.A02 || this.A01 != c41751Jmw.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A00() * 31, this.A02), this.A01) + JHY.A00(this.A00).hashCode() + 0;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC165647oU.A1K(sbA0k, "WriteWithAIUIConfig(forceDarkMode=");
        sbA0k.append(", isPillVisible=");
        sbA0k.append(this.A02);
        sbA0k.append(", isComposerVisible=");
        sbA0k.append(this.A01);
        sbA0k.append(", nuxIllustrationType=");
        return AbstractC22360AkL.A0t(JHY.A00(this.A00), sbA0k);
    }

    public C41751Jmw() {
        this(C0RG.A00, true, true);
    }
}
