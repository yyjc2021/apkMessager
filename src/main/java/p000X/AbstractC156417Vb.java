package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.7Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC156417Vb {
    public static final WaveformData A00(String str) {
        List listA0N = AbstractC18130li.A0N(str, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        Iterator it = listA0N.iterator();
        while (it.hasNext()) {
            Double dA0j = AbstractC18190lo.A0j(AnonymousClass001.A0h(it));
            if (dA0j != null) {
                builder.add((Object) dA0j);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        if (!(!immutableListA01.isEmpty())) {
            return null;
        }
        ImmutableList.m410of();
        return new WaveformData(immutableListA01, (int) (AbstractC1520879p.A00 / 500));
    }
}
