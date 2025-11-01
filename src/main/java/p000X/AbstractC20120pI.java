package p000X;

import android.os.Build;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.List;

/* renamed from: X.0pI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20120pI {
    public static String A00() {
        List<Build.Partition> fingerprintedPartitions = Build.getFingerprintedPartitions();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        boolean z = true;
        for (Build.Partition partition : fingerprintedPartitions) {
            if (!z) {
                sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            }
            sbA0k.append(partition.getName());
            sbA0k.append('|');
            sbA0k.append(partition.getFingerprint());
            z = false;
        }
        return sbA0k.toString();
    }
}
