package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.3O3, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C3O3 implements OTO {
    public final C56062et A00 = (C56062et) C272118f.A01(131188);

    @Override // p000X.OTO
    public ImmutableMap ApC(Context context) {
        String strJoin;
        C56062et c56062et = this.A00;
        synchronized (c56062et) {
            strJoin = !((C1SY) c56062et.A00.get()).A04 ? TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, c56062et.A01) : TextUtils.join(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, c56062et.A02);
        }
        return ImmutableMap.m424of((Object) "latest_navigations", (Object) strJoin);
    }
}
