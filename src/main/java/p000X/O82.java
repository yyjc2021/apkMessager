package p000X;

import android.location.Location;
import com.google.common.base.Preconditions;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public final class O82 implements Runnable {
    public static final String __redex_internal_original_name = "MockStaticMpkFbLocationManager$schedule$1";
    public final /* synthetic */ C46173Lsi A00;

    public O82(C46173Lsi c46173Lsi) {
        this.A00 = c46173Lsi;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C46173Lsi c46173Lsi = this.A00;
        if (c46173Lsi.A04.get()) {
            Location location = new Location((String) null);
            location.setLatitude(37.484998d);
            location.setLongitude(-122.148209d);
            location.setProvider("MockStaticMpkFbLocationManager");
            location.setAccuracy(1.0f);
            long jNow = c46173Lsi.A01.now();
            Preconditions.checkArgument(AnonymousClass001.A1N((jNow > 0L ? 1 : (jNow == 0L ? 0 : -1))));
            location.setTime(jNow);
            c46173Lsi.A0J(new C48673NGf(location));
            long j = c46173Lsi.A00;
            if (j >= 0) {
                c46173Lsi.A03 = c46173Lsi.A02.schedule(new O82(c46173Lsi), j, TimeUnit.MILLISECONDS);
            }
        }
    }
}
