package p000X;

import android.content.Intent;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.Executor;

/* loaded from: classes7.dex */
public final class G9R {
    public final C273418w A01 = C273318u.A00(99649);
    public final C273418w A00 = C273518x.A00(68129);

    public final void A00(Intent intent, FbUserSession fbUserSession, HQ0 hq0, Executor executor) {
        C24750yX.A0G(executor, 2);
        Uri data = intent.getData();
        C179708cY c179708cY = (C179708cY) C273418w.A0D(this.A00);
        if (data == null) {
            c179708cY.A0C("error_connection");
            ((C179708cY) C273418w.A0D(this.A00)).A02();
            hq0.DAY(EnumC32447FKp.A02);
        } else {
            if (C179708cY.A00(c179708cY).isMarkerOn(947008942)) {
                C179708cY.A00(c179708cY).markerPoint(947008942, "retrieving_channel_metadata_started");
            }
            C1E6.A0E(new C30430EMt(4, hq0, fbUserSession, hq0, fbUserSession, this), ((G7r) C273418w.A0D(this.A01)).A00(data, fbUserSession), executor);
        }
    }
}
