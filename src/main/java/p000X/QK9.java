package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.base.Ascii;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QK9 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;

    public static QK9 A00(String str) {
        AbstractC116205dI.A05(str.startsWith("Format:"));
        String[] strArrSplit = TextUtils.split(str.substring(7), InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        int i = 0;
        int iA09 = -1;
        int iA092 = -1;
        int iA093 = -1;
        int iA094 = -1;
        int iA095 = -1;
        while (true) {
            int length = strArrSplit.length;
            if (i >= length) {
                if (iA092 == -1 || iA093 == -1 || iA095 == -1) {
                    return null;
                }
                QK9 qk9 = new QK9();
                qk9.A01 = iA09;
                qk9.A03 = iA092;
                qk9.A00 = iA093;
                qk9.A04 = iA094;
                qk9.A05 = iA095;
                qk9.A02 = length;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return qk9;
            }
            String lowerCase = Ascii.toLowerCase(AbstractC50865Og0.A0z(strArrSplit, i));
            switch (lowerCase.hashCode()) {
                case 100571:
                    iA093 = AbstractC50866Og1.A09("end", lowerCase, iA093, i);
                    break;
                case 3556653:
                    iA095 = AbstractC50866Og1.A09("text", lowerCase, iA095, i);
                    break;
                case 102749521:
                    iA09 = AbstractC50866Og1.A09("layer", lowerCase, iA09, i);
                    break;
                case 109757538:
                    iA092 = AbstractC50866Og1.A09("start", lowerCase, iA092, i);
                    break;
                case 109780401:
                    iA094 = AbstractC50866Og1.A09("style", lowerCase, iA094, i);
                    break;
            }
            i++;
        }
    }
}
