package p000X;

import android.os.SystemClock;
import com.facebook.video.util.EventLogger;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.6Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132166Ju implements InterfaceC55707Rn8 {
    public final long A00 = SystemClock.elapsedRealtime();
    public final EventLogger A01;
    public final Map A02;
    public final boolean A03;

    public C132166Ju(EventLogger eventLogger, Map map, boolean z) {
        this.A01 = eventLogger;
        this.A02 = map;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC55707Rn8
    public void BfW(String str, String str2, Map map) {
        EventLogger eventLogger;
        if (!this.A03 || (eventLogger = this.A01) == null) {
            return;
        }
        synchronized (this) {
            map.putAll(this.A02);
            AnonymousClass001.A1B("ms_since_reference_point", SystemClock.elapsedRealtime() - this.A00, map);
            AnonymousClass001.A1B("time_ms", SystemClock.elapsedRealtime(), map);
            map.put("component", str2);
            map.put("component_event", str);
        }
        eventLogger.logEvent("fbvp_playback_debug", C24750yX.A03(new JSONObject(map)));
    }
}
