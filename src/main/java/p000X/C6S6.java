package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6S6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6S6 {
    public static final C6S6 A00 = new C6S6();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Integer A00(ThreadKey threadKey, C6DJ c6dj) {
        String str;
        if (!threadKey.A1S()) {
            Integer numBPX = c6dj.BPX();
            if (numBPX == null) {
                return null;
            }
            int iIntValue = numBPX.intValue();
            if (iIntValue != 4000) {
                if (iIntValue != 4001) {
                    if (iIntValue != 4002) {
                        if (iIntValue != 4003) {
                            if (iIntValue == 4004) {
                                return C0RG.A0Y;
                            }
                            if (iIntValue == 4005) {
                                return C0RG.A0j;
                            }
                            if (iIntValue != 4006) {
                                if (iIntValue != 4007) {
                                    if (iIntValue != 4008) {
                                        if (iIntValue != 4009) {
                                            return null;
                                        }
                                        return C0RG.A1O;
                                    }
                                    return C0RG.A1G;
                                }
                                return C0RG.A15;
                            }
                            return C0RG.A0u;
                        }
                        return C0RG.A0N;
                    }
                    return C0RG.A0C;
                }
                return C0RG.A01;
            }
            return C0RG.A00;
        }
        String string = ((ECS) c6dj).mResultSet.getString(0, 42);
        if (string == null) {
            return null;
        }
        switch (string.hashCode()) {
            case -1958128989:
                if (!string.equals(AbstractC165597oP.A00(775))) {
                    return null;
                }
                return C0RG.A0u;
            case -1939092664:
                if (!string.equals(AbstractC165597oP.A00(776))) {
                    return null;
                }
                return C0RG.A15;
            case -1827028445:
                if (!string.equals("xma_rtc_missed_audio")) {
                    return null;
                }
                return C0RG.A0C;
            case -1807992120:
                if (!string.equals("xma_rtc_missed_video")) {
                    return null;
                }
                return C0RG.A0N;
            case -1053134080:
                if (!string.equals("xma_rtc_ended_audio")) {
                    return null;
                }
                return C0RG.A00;
            case -1034097755:
                str = "xma_rtc_ended_video";
                if (!string.equals(str)) {
                    return null;
                }
                return C0RG.A01;
            case 173153089:
                if (!string.equals("xma_rtc_ongoing_audio")) {
                    return null;
                }
                return C0RG.A1G;
            case 192189414:
                if (!string.equals("xma_rtc_ongoing_video")) {
                    return null;
                }
                return C0RG.A1O;
            case 1529600005:
                if (!string.equals("xma_rtc_audio")) {
                    return null;
                }
                return C0RG.A00;
            case 1548636330:
                str = "xma_rtc_video";
                if (!string.equals(str)) {
                }
                return C0RG.A01;
            default:
                return null;
        }
    }
}
