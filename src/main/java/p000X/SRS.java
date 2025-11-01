package p000X;

import android.util.Log;
import java.util.HashMap;
import java.util.UUID;

/* loaded from: classes11.dex */
public final class SRS extends AbstractC58556TRv {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    public SRS() {
        UUID uuidRandomUUID = UUID.randomUUID();
        int leastSignificantBits = (int) (uuidRandomUUID.getLeastSignificantBits() & 2147483647L);
        if (leastSignificantBits == 0 && (leastSignificantBits = (int) (uuidRandomUUID.getMostSignificantBits() & 2147483647L)) == 0) {
            Log.e("GAv4", "UUID.randomUUID() returned 0.");
            leastSignificantBits = Integer.MAX_VALUE;
        }
        this.A00 = leastSignificantBits;
        this.A06 = false;
    }

    public final String toString() {
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("screenName", this.A02);
        mapA0w.put("interstitial", Boolean.valueOf(this.A05));
        mapA0w.put("automatic", Boolean.valueOf(this.A06));
        mapA0w.put("screenId", Integer.valueOf(this.A00));
        mapA0w.put("referrerScreenId", Integer.valueOf(this.A01));
        mapA0w.put("referrerScreenName", this.A03);
        return AbstractC58556TRv.A01("referrerUri", this.A04, mapA0w);
    }
}
