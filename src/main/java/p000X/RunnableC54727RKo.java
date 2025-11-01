package p000X;

import com.facebook.maps.ttrc.common.MapboxTTRC;

/* renamed from: X.RKo */
/* loaded from: classes10.dex */
public final class RunnableC54727RKo implements Runnable {
    public static final String __redex_internal_original_name = "MapboxTTRC$1";

    @Override // java.lang.Runnable
    public void run() {
        synchronized (MapboxTTRC.class) {
            C4D5 c4d5 = MapboxTTRC.sTTRCTrace;
            if (c4d5 != null) {
                c4d5.DD5("midgard_data_done");
            }
        }
    }
}
