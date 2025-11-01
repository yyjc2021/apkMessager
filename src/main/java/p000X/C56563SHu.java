package p000X;

/* renamed from: X.SHu, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56563SHu extends C0JW implements U8T {

    /* renamed from: $t */
    public final int f3325$t;
    public final long A00;
    public final String A01;
    public final String A02;

    public C56563SHu(long j, String str, int i, String str2) {
        this.f3325$t = i;
        switch (i) {
            case 0:
            case 3:
            case 5:
                break;
            case 1:
            case 2:
            case 4:
            default:
                C24750yX.A0G(str2, 3);
                break;
        }
        this.A00 = j;
        this.A02 = str;
        this.A01 = str2;
    }

    public static void A00(C56563SHu c56563SHu, String str, StringBuilder sb) {
        sb.append(str);
        sb.append(c56563SHu.A00);
        sb.append(", threadId=");
        sb.append(c56563SHu.A02);
    }

    @Override // p000X.U8T
    public long BD4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f3325$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                i = 1;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                i = 3;
                break;
            case 4:
                if (this == obj) {
                    return true;
                }
                i = 4;
                break;
            default:
                if (this == obj) {
                    return true;
                }
                i = 5;
                break;
        }
        if (!(obj instanceof C56563SHu)) {
            return false;
        }
        C56563SHu c56563SHu = (C56563SHu) obj;
        return c56563SHu.f3325$t == i && this.A00 == c56563SHu.A00 && C24750yX.areEqual(this.A02, c56563SHu.A02) && C24750yX.areEqual(this.A01, c56563SHu.A01);
    }

    public int hashCode() {
        int iHashCode;
        int i = this.f3325$t;
        int iA04 = AnonymousClass001.A04(this.A02, C18O.A00(this.A00) * 31);
        String str = this.A01;
        switch (i) {
            case 3:
            default:
                if (str == null) {
                    iHashCode = 0;
                    break;
                }
            case 1:
            case 2:
            case 4:
                iHashCode = str.hashCode();
                break;
        }
        return iA04 + iHashCode;
    }

    public String toString() {
        String strA00;
        int i = this.f3325$t;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        switch (i) {
            case 0:
                A00(this, "MDCoreDeleteThreadDelta(sequenceId=", sbA0k);
                strA00 = ", offlineThreadingId=";
                break;
            case 1:
                A00(this, "MDCoreJoinRequestApprovalSettingDelta(sequenceId=", sbA0k);
                strA00 = ECE.A00(228);
                break;
            case 2:
                A00(this, "MDCoreParticipantUpdateModeDelta(sequenceId=", sbA0k);
                strA00 = ", participantUpdateMode=";
                break;
            case 3:
                A00(this, "MDCoreThreadEmojiChangeDelta(sequenceId=", sbA0k);
                strA00 = ", customEmoji=";
                break;
            case 4:
                A00(this, "MDCoreToggleJoinApprovalSettingDelta(sequenceId=", sbA0k);
                strA00 = ", approvalMode=";
                break;
            default:
                A00(this, "MDCoreUpdateDisappearingSettingDelta(sequenceId=", sbA0k);
                strA00 = ", disappearingSettingTtl=";
                break;
        }
        sbA0k.append(strA00);
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
