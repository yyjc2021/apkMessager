package p000X;

/* renamed from: X.6gv */
/* loaded from: classes4.dex */
public final class C140026gv {
    public Integer A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final long A05;
    public final String A06;
    public final /* synthetic */ C140016gu A07;

    public C140026gv(C140016gu c140016gu, String str) {
        this.A07 = c140016gu;
        this.A06 = str;
        this.A00 = C0RG.A01;
        this.A05 = -1L;
        c140016gu.A0D.add(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x003b, code lost:
    
        if (r5.A01 == false) goto L47;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00() {
        C140016gu c140016gu;
        String strA0Z;
        int iIntValue = this.A00.intValue();
        String str = "CACHE";
        if (iIntValue != 3) {
            if (iIntValue != 2) {
                if (iIntValue != 4) {
                    C140016gu.A08(this.A07, AbstractC10760Rg.A0Z("Unexpected call to addSourceAnnotation in state ", 1 - iIntValue != 0 ? "CACHE_AND_NETWORK_PENDING" : "CACHE_NOT_APPLICABLE_NETWORK_PENDING"));
                }
            }
            this.A07.Bib(AbstractC10760Rg.A0Z("prefetched_data_for_", this.A06), this.A04);
        }
        if (!this.A03 || this.A02) {
            c140016gu = this.A07;
            strA0Z = AbstractC10760Rg.A0Z("ttrc_source_for_", this.A06);
            str = "NETWORK";
        }
        c140016gu.Bia(strA0Z, str);
        this.A07.Bib(AbstractC10760Rg.A0Z("prefetched_data_for_", this.A06), this.A04);
        c140016gu = this.A07;
        strA0Z = AbstractC10760Rg.A0Z("ttrc_source_for_", this.A06);
        c140016gu.Bia(strA0Z, str);
        this.A07.Bib(AbstractC10760Rg.A0Z("prefetched_data_for_", this.A06), this.A04);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x001d, code lost:
    
        if (r5 != p000X.C0RG.A0Y) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(Integer num) {
        C24750yX.A0G(num, 0);
        int iIntValue = this.A00.intValue();
        if (iIntValue != 2) {
            if (iIntValue != 0) {
                if (iIntValue == 1) {
                }
                return false;
            }
            if (num != C0RG.A0C) {
            }
            this.A00 = num;
            return true;
        }
        if (num != C0RG.A0N) {
        }
        this.A00 = num;
        return true;
    }

    public C140026gv(C140016gu c140016gu, String str, long j) {
        this.A07 = c140016gu;
        if (j < 0) {
            C140016gu.A08(c140016gu, AbstractC10760Rg.A0Z("Negative Cache Recency Threshold Entered For Query: ", str));
        }
        c140016gu.A0C.add(str);
        c140016gu.BiZ(AbstractC10760Rg.A0Z("recency_threshold_for_", str), j);
        this.A06 = str;
        this.A00 = C0RG.A00;
        this.A05 = j;
    }
}
