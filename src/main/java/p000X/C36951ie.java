package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Map;

/* renamed from: X.1ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C36951ie {
    public final C34181dW A01;
    public int A00 = 0;
    public final Map A02 = new C06A(0);

    public C36951ie(C34181dW c34181dW) {
        this.A01 = c34181dW;
    }

    public static final String A00(C36951ie c36951ie) {
        String string;
        C34181dW c34181dW = c36951ie.A01;
        synchronized (c34181dW) {
            string = c34181dW.A01.getString("topic_operation_queue", "");
        }
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String[] strArrSplit = string.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        if (strArrSplit.length <= 1 || TextUtils.isEmpty(strArrSplit[1])) {
            return null;
        }
        return strArrSplit[1];
    }
}
