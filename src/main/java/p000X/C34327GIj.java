package p000X;

import android.text.TextUtils;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ProfileRange;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* renamed from: X.GIj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34327GIj {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    /* JADX WARN: Multi-variable type inference failed */
    public static C34327GIj A00(Message message) {
        C34327GIj c34327GIj = new C34327GIj();
        ImmutableList immutableList = message.A16;
        if (immutableList != null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            ArrayList arrayListA0t4 = AnonymousClass001.A0t();
            int size = immutableList.size();
            for (int i = 0; i < size; i++) {
                ProfileRange profileRange = (ProfileRange) immutableList.get(i);
                arrayListA0t.add(String.valueOf(profileRange.offset));
                arrayListA0t2.add(String.valueOf(profileRange.length));
                arrayListA0t3.add(String.valueOf(profileRange.f3531id));
                arrayListA0t4.add(profileRange.type);
            }
            c34327GIj.A02 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t);
            c34327GIj.A01 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t2);
            c34327GIj.A00 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t3);
            c34327GIj.A03 = TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, arrayListA0t4);
        }
        return c34327GIj;
    }
}
