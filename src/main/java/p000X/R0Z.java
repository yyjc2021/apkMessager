package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.math.BigInteger;

/* loaded from: classes10.dex */
public final class R0Z implements InterfaceC164077lX {
    public final /* synthetic */ C54315R0j A00;

    public R0Z(C54315R0j c54315R0j) {
        this.A00 = c54315R0j;
    }

    @Override // p000X.InterfaceC164077lX
    public long Aks() {
        return (this.A00.A08 * 1000000) / r0.A0A.A00;
    }

    @Override // p000X.InterfaceC164077lX
    public C157267Zd BCZ(long j) {
        C54315R0j c54315R0j = this.A00;
        long j2 = c54315R0j.A04;
        BigInteger bigIntegerValueOf = BigInteger.valueOf((c54315R0j.A0A.A00 * j) / 1000000);
        long j3 = c54315R0j.A03;
        C53741Qa7 c53741Qa7 = new C53741Qa7(j, Math.max(j2, Math.min((j2 + bigIntegerValueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(c54315R0j.A08)).longValue()) - LocationComponentOptions.STALE_STATE_DELAY_MS, j3 - 1)));
        return new C157267Zd(c53741Qa7, c53741Qa7);
    }

    @Override // p000X.InterfaceC164077lX
    public boolean Bb5() {
        return true;
    }
}
