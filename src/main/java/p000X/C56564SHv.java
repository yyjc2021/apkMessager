package p000X;

/* renamed from: X.SHv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56564SHv extends C0JW implements U8T {

    /* renamed from: $t */
    public final int f3326$t;
    public final long A00;
    public final long A01;
    public final String A02;
    public final String A03;

    public C56564SHv(String str, String str2, int i, long j, long j2) {
        this.f3326$t = i;
        if (i != 0) {
            this.A01 = j;
            this.A03 = str;
            this.A00 = j2;
        } else {
            this.A00 = j;
            this.A03 = str;
            this.A01 = j2;
        }
        this.A02 = str2;
    }

    @Override // p000X.U8T
    public long BD4() {
        return this.f3326$t != 0 ? this.A01 : this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0036 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean equals(Object obj) {
        C56564SHv c56564SHv;
        long j;
        long j2;
        int i;
        switch (this.f3326$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C56564SHv)) {
                    return false;
                }
                c56564SHv = (C56564SHv) obj;
                if (c56564SHv.f3326$t != 0 || this.A00 != c56564SHv.A00 || !C24750yX.areEqual(this.A03, c56564SHv.A03)) {
                    return false;
                }
                j = this.A01;
                j2 = c56564SHv.A01;
                return j == j2 && C24750yX.areEqual(this.A02, c56564SHv.A02);
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                if (obj instanceof C56564SHv) {
                    return false;
                }
                c56564SHv = (C56564SHv) obj;
                if (c56564SHv.f3326$t != i || this.A01 != c56564SHv.A01 || !C24750yX.areEqual(this.A03, c56564SHv.A03)) {
                    return false;
                }
                j = this.A00;
                j2 = c56564SHv.A00;
                if (j == j2) {
                    return false;
                }
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C56564SHv)) {
                    return false;
                }
                C56564SHv c56564SHv2 = (C56564SHv) obj;
                return c56564SHv2.f3326$t == 2 && this.A01 == c56564SHv2.A01 && C24750yX.areEqual(this.A02, c56564SHv2.A02) && C24750yX.areEqual(this.A03, c56564SHv2.A03) && this.A00 == c56564SHv2.A00;
            default:
                if (this == obj) {
                    return true;
                }
                i = 3;
                if (obj instanceof C56564SHv) {
                }
                break;
        }
    }

    public int hashCode() {
        int iA04;
        int iA05;
        int iA042;
        long j;
        switch (this.f3326$t) {
            case 0:
                iA042 = AnonymousClass001.A04(this.A03, AnonymousClass002.A00(this.A00));
                j = this.A01;
                iA04 = AnonymousClass002.A01(j, iA042);
                iA05 = C18P.A05(this.A02);
                break;
            case 1:
            default:
                iA042 = AnonymousClass001.A04(this.A03, AnonymousClass002.A00(this.A01));
                j = this.A00;
                iA04 = AnonymousClass002.A01(j, iA042);
                iA05 = C18P.A05(this.A02);
                break;
            case 2:
                iA04 = AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AnonymousClass002.A00(this.A01)));
                long j2 = this.A00;
                iA05 = (int) (j2 ^ (j2 >>> 32));
                break;
        }
        return iA04 + iA05;
    }

    public String toString() {
        long j;
        String str;
        int i = this.f3326$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        switch (i) {
            case 0:
                sbA0k.append("MDCoreBumpThreadDelta(sequenceId=");
                AbstractC56225RyY.A17(this.A00, sbA0k);
                sbA0k.append(this.A03);
                sbA0k.append(AbstractC22351AkC.A00(220));
                j = this.A01;
                sbA0k.append(j);
                str = ", offlineThreadingId=";
                sbA0k.append(str);
                sbA0k.append(this.A02);
                break;
            case 1:
                sbA0k.append("MDCoreThreadMuteSettingsDelta(sequenceId=");
                AbstractC56225RyY.A17(this.A01, sbA0k);
                sbA0k.append(this.A03);
                sbA0k.append(", muteUntilTimestamp=");
                j = this.A00;
                sbA0k.append(j);
                str = ", offlineThreadingId=";
                sbA0k.append(str);
                sbA0k.append(this.A02);
                break;
            case 2:
                sbA0k.append("MDCoreThreadNameChangeDelta(sequenceId=");
                AbstractC56225RyY.A17(this.A01, sbA0k);
                sbA0k.append(this.A02);
                sbA0k.append(AbstractC165597oP.A00(60));
                sbA0k.append(this.A03);
                sbA0k.append(AbstractC22351AkC.A00(91));
                sbA0k.append(this.A00);
                break;
            default:
                sbA0k.append("MDCoreThreadReadStatusDelta(sequenceId=");
                AbstractC56225RyY.A17(this.A01, sbA0k);
                sbA0k.append(this.A03);
                sbA0k.append(AbstractC22351AkC.A00(215));
                sbA0k.append(this.A00);
                str = ", mutationId=";
                sbA0k.append(str);
                sbA0k.append(this.A02);
                break;
        }
        return C18P.A0o(sbA0k);
    }

    public C56564SHv(long j, String str, String str2, long j2, int i) {
        this.f3326$t = 2;
        this.A01 = j;
        this.A02 = str;
        this.A03 = str2;
        this.A00 = j2;
    }
}
