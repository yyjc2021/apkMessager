package p000X;

import android.os.Bundle;
import com.facebook.rtc.interfaces.LinkLogMetadata;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class G6s {
    public final LinkLogMetadata A00(Bundle bundle) {
        String string = null;
        String string2 = null;
        String string3 = null;
        long j = 0;
        if (bundle != null) {
            j = bundle.getLong("perf_touch_up_mono_time_ms", 0L);
            string3 = bundle.getString("perf_touch_up_endpoint", "");
            if ("".equals(string3)) {
                string3 = null;
            }
            string = bundle.getString("fb_app_id", "");
            if ("".equals(string)) {
                string = null;
            }
            string2 = bundle.getString("fb_app_version", "");
            if ("".equals(string2)) {
                string2 = null;
            }
        }
        LinkLogMetadata linkLogMetadata = new LinkLogMetadata();
        linkLogMetadata.A01 = string;
        linkLogMetadata.A02 = string2;
        linkLogMetadata.A03 = null;
        linkLogMetadata.A04 = null;
        linkLogMetadata.A05 = string3;
        linkLogMetadata.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return linkLogMetadata;
    }
}
