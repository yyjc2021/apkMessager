package p000X;

import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.math.BigInteger;

/* loaded from: classes10.dex */
public final class RIN implements InterfaceC55891Rrs {
    public final /* synthetic */ C54688RIm A00;

    public RIN(C54688RIm c54688RIm) {
        this.A00 = c54688RIm;
    }

    @Override // p000X.InterfaceC55891Rrs
    public long Aks() {
        return (this.A00.A08 * 1000000) / r0.A0A.A00;
    }

    @Override // p000X.InterfaceC55891Rrs
    public C53740Qa6 BCb(long j) {
        C54688RIm c54688RIm = this.A00;
        long j2 = c54688RIm.A04;
        BigInteger bigIntegerValueOf = BigInteger.valueOf((c54688RIm.A0A.A00 * j) / 1000000);
        long j3 = c54688RIm.A03;
        C53745QaB c53745QaB = new C53745QaB(j, Math.max(j2, Math.min((j2 + bigIntegerValueOf.multiply(BigInteger.valueOf(j3 - j2)).divide(BigInteger.valueOf(c54688RIm.A08)).longValue()) - LocationComponentOptions.STALE_STATE_DELAY_MS, j3 - 1)));
        return new C53740Qa6(c53745QaB, c53745QaB);
    }

    @Override // p000X.InterfaceC55891Rrs
    public boolean Bb5() {
        return true;
    }
}
