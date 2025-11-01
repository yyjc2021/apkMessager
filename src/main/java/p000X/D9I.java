package p000X;

import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowLogger;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes6.dex */
public final class D9I {
    public Long A00;
    public final C273418w A02 = AbstractC22354AkF.A0B();
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public static final int A00(Integer num) {
        return num.intValue() != 1 ? 766130369 : 766120745;
    }

    public static final Long A01(D9I d9i, Integer num) {
        int i = 766120930;
        switch (num.intValue()) {
            case 2:
                i = 766121014;
                break;
            case 3:
                i = 766121706;
                break;
            case 4:
                i = 766127047;
                break;
            case 5:
                i = 766117617;
                break;
            case 6:
                i = 766127578;
                break;
            case 7:
                i = 766117854;
                break;
            case 8:
                i = 766128147;
                break;
            case 9:
                i = 766128266;
                break;
            case 10:
                i = 766120745;
                break;
            case 11:
                i = 766118214;
                break;
            case 12:
                i = 766123018;
                break;
        }
        return Long.valueOf(AbstractC93744aC.A0O(d9i.A02).generateNewFlowId(i));
    }

    public final void A02() {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A02).flowEndCancel(l.longValue(), CancelReason.USER_CANCELLED);
        }
    }

    public final void A03() {
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1A(this.A02, l.longValue());
        }
    }

    public final void A04(Integer num, Integer num2) {
        String strA00;
        C18O.A1K(num, 0, num2);
        Long lA01 = A01(this, num);
        this.A00 = lA01;
        if (lA01 != null) {
            long jLongValue = lA01.longValue();
            UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(this.A02);
            switch (num2.intValue()) {
                case 2:
                    strA00 = AnonymousClass000.A00(166);
                    break;
                case 3:
                    strA00 = "EB_UPSELL";
                    break;
                case 4:
                    strA00 = "ENABLING_MEDIA_EXP";
                    break;
                case 5:
                    strA00 = "ENABLING_MESSAGE_EXP";
                    break;
                case 6:
                    strA00 = "LOW_DISKSPACE_WARNING";
                    break;
                case 7:
                    strA00 = "SETTINGS";
                    break;
                case 8:
                    strA00 = "TRIGGER_EXPIRATION";
                    break;
                case 9:
                    strA00 = "TRIGGER_EXPIRATION_DISABLE";
                    break;
                case 10:
                    strA00 = "TRIGGER_EXPIRATION_ELIGIBILITY";
                    break;
                case 11:
                    strA00 = "SOFT_BLOCK_FULLSCREEN_OPTED_OUT_USER";
                    break;
                case 12:
                    strA00 = "SOFT_BLOCK_ME_REONBOARD_NEW_DEVICE";
                    break;
                case 13:
                    strA00 = "INTERNAL_SETTINGS";
                    break;
                case 14:
                    strA00 = "STATE_SYNC";
                    break;
                case 15:
                    strA00 = "EB_STATUS";
                    break;
                case 16:
                    strA00 = "APP_JOB";
                    break;
                case 17:
                    strA00 = "LOCK_BOX_STORE_OPT_OUT_FLAG";
                    break;
                case 18:
                    strA00 = "LOCK_BOX_STORE_TRIGGERED_FLAG";
                    break;
                case 19:
                    strA00 = "LOCK_BOX_RETRIEVE_OPT_OUT_FLAG";
                    break;
                default:
                    strA00 = "LOCK_BOX_RETRIEVE_TRIGGERED_FLAG";
                    break;
            }
            AbstractC22355AkG.A1T(userFlowLoggerA0O, strA00, jLongValue, false);
            A08("ENTRY_POINT", strA00);
        }
    }

    public final void A05(Integer num, String str) {
        C24750yX.A0G(num, 0);
        C273418w.A0C(this.A01).markerPoint(A00(num), str);
    }

    public final void A06(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A02).flowEndFail(l.longValue(), str, null);
        }
    }

    @NeverInline
    public final void A07(String str) {
        Long l = this.A00;
        if (l != null) {
            AbstractC22360AkL.A1C(this.A02, str, l.longValue());
        }
    }

    public final void A08(String str, String str2) {
        C24750yX.A0G(str2, 1);
        Long l = this.A00;
        if (l != null) {
            AbstractC93744aC.A0O(this.A02).flowAnnotateWithCrucialData(l.longValue(), str, str2);
        }
    }
}
