package p000X;

import android.util.LruCache;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* renamed from: X.2VK */
/* loaded from: classes2.dex */
public final class C2VK {
    public static final SimpleDateFormat A02 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US);
    public final LruCache A01 = new LruCache(MapboxConstants.ANIMATION_DURATION);
    public final C273418w A00 = C273518x.A00(131160);

    public static final void A00(C2VK c2vk, String str) {
        C2VL c2vl = new Object(((InterfaceC17960lN) c2vk.A00.A00.get()).now(), str) { // from class: X.2VL
            public final long A00;
            public final String A01;

            public C2VL(long j, String str2) {
                C24750yX.A0G(str2, 2);
                this.A00 = j;
                this.A01 = str2;
            }

            public String toString() {
                return AbstractC10760Rg.A0k(C2VK.A02.format(Long.valueOf(this.A00)), ": ", this.A01);
            }
        };
        c2vk.A01.put(c2vl, c2vl);
    }

    public static final void A01(C2VK c2vk, String str, String str2) {
        A00(c2vk, AbstractC10760Rg.A0k("[mqtt]", str, str2 == null ? "" : AbstractC10760Rg.A0Z(": ", str2)));
    }
}
