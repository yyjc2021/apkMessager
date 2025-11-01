package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.JZg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40951JZg {
    public String A00 = "";
    public String A03 = "";
    public String A02 = "";
    public String A04 = "";
    public String A06 = "";
    public String A05 = "";
    public String A01 = "";

    public C40951JZg() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40951JZg) {
                C40951JZg c40951JZg = (C40951JZg) obj;
                if (!C24750yX.areEqual(this.A00, c40951JZg.A00) || !C24750yX.areEqual(this.A03, c40951JZg.A03) || !C24750yX.areEqual(this.A02, c40951JZg.A02) || !C24750yX.areEqual(this.A04, c40951JZg.A04) || !C24750yX.areEqual(this.A06, c40951JZg.A06) || !C24750yX.areEqual(this.A05, c40951JZg.A05) || !C24750yX.areEqual(this.A01, c40951JZg.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A02, AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A00)))))));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FxClientCacheLoggingConfig(cacheAccessEvent=");
        sbA0k.append(this.A00);
        sbA0k.append(", cacheWriteEvent=");
        sbA0k.append(this.A03);
        sbA0k.append(", cacheEvictionEvent=");
        sbA0k.append(this.A02);
        sbA0k.append(", fetchAttemptEvent=");
        sbA0k.append(this.A04);
        sbA0k.append(", fetchSuccessfulEvent=");
        sbA0k.append(this.A06);
        sbA0k.append(", fetchFailureEvent=");
        sbA0k.append(this.A05);
        sbA0k.append(", cacheAccuracyLoggingEvent=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
