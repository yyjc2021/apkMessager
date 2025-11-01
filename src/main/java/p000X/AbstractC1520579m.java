package p000X;

import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.List;

/* renamed from: X.79m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC1520579m {
    public static final double A00(double d) {
        return Math.min(Math.max(0.0d, 1.0d), Math.max(Math.min(0.0d, 1.0d), d / 12000.0d));
    }

    public static final WaveformData A01(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (WaveformData) C37991kY.A00().A0N(new AbstractC64452vz<WaveformData>() { // from class: X.7MJ
            }, str);
        } catch (C79333mP | C79393mV | IOException e) {
            C18960nH.A0Q("WaveformDataSpec.Util", e, "Unable to deserialize Waveform Data");
            return null;
        }
    }

    public static final ImmutableList A02(List list, boolean z) {
        C24750yX.A0G(list, 0);
        ImmutableList.Builder builder = ImmutableList.builder();
        int i = 0;
        while (i < list.size()) {
            builder.add((Object) Double.valueOf(((int) (A00(((Number) list.get(i)).doubleValue()) * 1000.0d)) / 1000.0d));
            int i2 = 10;
            if (z) {
                i2 = 1;
            }
            i += i2;
        }
        return C1C4.A01(builder);
    }

    public static final String A03(WaveformData waveformData) {
        String strA0T = null;
        if (waveformData == null) {
            return null;
        }
        try {
            strA0T = C37991kY.A00().A0T(waveformData);
            return strA0T;
        } catch (AbstractC79203mA e) {
            C18960nH.A0Q("WaveformDataSpec.Util", e, "Unable to serialize Waveform Data");
            return strA0T;
        }
    }
}
