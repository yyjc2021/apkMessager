package p000X;

import android.text.TextUtils;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.Sju */
/* loaded from: classes11.dex */
public final class C57262Sju {
    public TRs A00;
    public String A01;
    public Set A02;
    public volatile Boolean A03;

    public final Set A00() {
        String str;
        String str2 = (String) AbstractC58317T9i.A00.A00;
        Set set = this.A02;
        if (set != null && (str = this.A01) != null && str.equals(str2)) {
            return set;
        }
        String[] strArrSplit = TextUtils.split(str2, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        for (String str3 : strArrSplit) {
            try {
                AnonymousClass001.A1J(hashSetA0x, Integer.parseInt(str3));
            } catch (NumberFormatException unused) {
            }
        }
        this.A01 = str2;
        this.A02 = hashSetA0x;
        return hashSetA0x;
    }
}
