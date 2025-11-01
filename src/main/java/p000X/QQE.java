package p000X;

import android.util.Pair;
import java.util.Arrays;
import java.util.Locale;

/* loaded from: classes10.dex */
public final class QQE {
    public int A00;
    public int A01;
    public long A04;
    public long A05;
    public Pair A06;
    public boolean A08;
    public boolean A09;
    public final C139526g2 A0A;
    public final String A0B;
    public String A07 = "";
    public long A03 = Long.MAX_VALUE;
    public long A02 = -1;

    public QQE(C139526g2 c139526g2, String str) {
        this.A0A = c139526g2;
        this.A0B = str;
        Pair pairCreate = Pair.create(-1L, -1L);
        C24750yX.A0C(pairCreate);
        this.A06 = pairCreate;
    }

    public final void A00() {
        C02M.A05("VideoRequestEvent.onException", 1302693198);
        try {
            this.A08 = true;
            C02M.A00(-1792054685);
        } catch (Throwable th) {
            C02M.A00(-431435807);
            throw th;
        }
    }

    public String toString() {
        return C18N.A0x(Locale.US, "isKeyCached=%s, networkRequests=%d, mCacheRequests=%d, mRequestedRange=[%d,%d], mDynamicRange=%s", Arrays.copyOf(new Object[]{Boolean.valueOf(this.A09), Integer.valueOf(this.A01), Integer.valueOf(this.A00), Long.valueOf(this.A05), Long.valueOf(this.A04), Pair.create(Long.valueOf(this.A03), Long.valueOf(this.A02))}, 6));
    }
}
