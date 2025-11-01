package p000X;

import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.Location;
import com.facebook.proxygen.LigerSamplePolicy;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.util.Map;

/* renamed from: X.KAd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42505KAd implements InterfaceC44517Kxz {
    public FbUserSession A00;
    public C119525kH A01;
    public C42504KAc A02;
    public Map A03;
    public Map A04;
    public volatile Location A05;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A00(EnumC39764IuX enumC39764IuX, Location location, long j) {
        long jElapsedRealtime = location != null ? location.A04 : SystemClock.elapsedRealtime();
        long j2 = jElapsedRealtime + j;
        if (location != null) {
            System.currentTimeMillis();
        }
        Map map = this.A03;
        if (map.containsKey(enumC39764IuX)) {
            Object obj = map.get(enumC39764IuX);
            C24750yX.A0F(obj);
            if (jElapsedRealtime >= AnonymousClass001.A07(obj)) {
                Map map2 = this.A04;
                if (map2.containsKey(enumC39764IuX)) {
                    Object obj2 = map2.get(enumC39764IuX);
                    C24750yX.A0F(obj2);
                    ((Number) obj2).longValue();
                }
                if (location != null && this.A05 != null) {
                    AbstractC22357AkI.A1P(this.A05);
                }
                this.A01.A00(new C42331K3k(enumC39764IuX, this, 4));
            }
        }
        this.A04.put(enumC39764IuX, Long.valueOf(jElapsedRealtime));
        AnonymousClass001.A1B(enumC39764IuX, j2, map);
        if (location != null) {
            this.A05 = location;
        }
    }

    @Override // p000X.InterfaceC44517Kxz
    public void ACr(FbUserSession fbUserSession, Location location) {
        A00(EnumC39764IuX.A02, location, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    @Override // p000X.InterfaceC44517Kxz
    public void ACs(FbUserSession fbUserSession, Location location) {
        A00(EnumC39764IuX.A03, location, LocationComponentOptions.STALE_STATE_DELAY_MS);
    }

    @Override // p000X.InterfaceC44517Kxz
    public void ACt(FbUserSession fbUserSession) {
        A00(EnumC39764IuX.A04, null, 10000L);
    }
}
