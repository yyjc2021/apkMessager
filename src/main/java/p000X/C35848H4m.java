package p000X;

import com.facebook.location.platform.api.Location;
import java.io.Serializable;
import java.util.Arrays;

/* renamed from: X.H4m */
/* loaded from: classes7.dex */
public final class C35848H4m implements InterfaceC36431HSl, Serializable, Cloneable {
    public Long accuracyMillimeters;
    public Long altitudeAccuracyMillimeters;
    public Long altitudeMillimeters;
    public Long bearingDegrees;
    public Long latitude;
    public Long longitude;
    public Long speedMillimetersPerSecond;
    public Long timestampMilliseconds;
    public static final C58942lE A04 = new C58942lE(Location.LATITUDE, HIL.A00(18), (byte) 10, 1);
    public static final C58942lE A05 = ECK.A11("longitude", HIL.A00(19), (byte) 10);
    public static final C58942lE A07 = ECK.A12("timestampMilliseconds", HIL.A00(20), (byte) 10);
    public static final C58942lE A00 = ECH.A0X("accuracyMillimeters", (byte) 10);
    public static final C58942lE A06 = new C58942lE("speedMillimetersPerSecond", HIL.A00(21), (byte) 10, 5);
    public static final C58942lE A02 = new C58942lE("altitudeMillimeters", HIL.A00(22), (byte) 10, 6);
    public static final C58942lE A01 = ECH.A0a("altitudeAccuracyMillimeters", (byte) 10);
    public static final C58942lE A03 = ECK.A0x("bearingDegrees", (byte) 10);

    public static void A00(C35848H4m c35848H4m) {
        if (c35848H4m.latitude == null) {
            throw FEj.A02(c35848H4m, "Required field 'latitude' was not present! Struct: ");
        }
        if (c35848H4m.longitude == null) {
            throw FEj.A02(c35848H4m, "Required field 'longitude' was not present! Struct: ");
        }
        if (c35848H4m.timestampMilliseconds == null) {
            throw FEj.A02(c35848H4m, "Required field 'timestampMilliseconds' was not present! Struct: ");
        }
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        return GTE.A01(this, i, z);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        A00(this);
        abstractC30253EFc.A0r();
        if (this.latitude != null) {
            abstractC30253EFc.A0y(A04);
            C18Q.A0T(abstractC30253EFc, this.latitude);
        }
        if (this.longitude != null) {
            abstractC30253EFc.A0y(A05);
            C18Q.A0T(abstractC30253EFc, this.longitude);
        }
        if (this.timestampMilliseconds != null) {
            abstractC30253EFc.A0y(A07);
            C18Q.A0T(abstractC30253EFc, this.timestampMilliseconds);
        }
        if (this.accuracyMillimeters != null) {
            abstractC30253EFc.A0y(A00);
            C18Q.A0T(abstractC30253EFc, this.accuracyMillimeters);
        }
        if (this.speedMillimetersPerSecond != null) {
            abstractC30253EFc.A0y(A06);
            C18Q.A0T(abstractC30253EFc, this.speedMillimetersPerSecond);
        }
        if (this.altitudeMillimeters != null) {
            abstractC30253EFc.A0y(A02);
            C18Q.A0T(abstractC30253EFc, this.altitudeMillimeters);
        }
        if (this.altitudeAccuracyMillimeters != null) {
            abstractC30253EFc.A0y(A01);
            C18Q.A0T(abstractC30253EFc, this.altitudeAccuracyMillimeters);
        }
        if (this.bearingDegrees != null) {
            abstractC30253EFc.A0y(A03);
            C18Q.A0T(abstractC30253EFc, this.bearingDegrees);
        }
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (this != obj) {
                if (obj instanceof C35848H4m) {
                    C35848H4m c35848H4m = (C35848H4m) obj;
                    Long l = this.latitude;
                    boolean zA1S = AnonymousClass001.A1S(l);
                    Long l2 = c35848H4m.latitude;
                    if (GTE.A0B(l, l2, zA1S, AnonymousClass001.A1S(l2))) {
                        Long l3 = this.longitude;
                        boolean zA1S2 = AnonymousClass001.A1S(l3);
                        Long l4 = c35848H4m.longitude;
                        if (GTE.A0B(l3, l4, zA1S2, AnonymousClass001.A1S(l4))) {
                            Long l5 = this.timestampMilliseconds;
                            boolean zA1S3 = AnonymousClass001.A1S(l5);
                            Long l6 = c35848H4m.timestampMilliseconds;
                            if (GTE.A0B(l5, l6, zA1S3, AnonymousClass001.A1S(l6))) {
                                Long l7 = this.accuracyMillimeters;
                                boolean zA1S4 = AnonymousClass001.A1S(l7);
                                Long l8 = c35848H4m.accuracyMillimeters;
                                if (GTE.A0B(l7, l8, zA1S4, AnonymousClass001.A1S(l8))) {
                                    Long l9 = this.speedMillimetersPerSecond;
                                    boolean zA1S5 = AnonymousClass001.A1S(l9);
                                    Long l10 = c35848H4m.speedMillimetersPerSecond;
                                    if (GTE.A0B(l9, l10, zA1S5, AnonymousClass001.A1S(l10))) {
                                        Long l11 = this.altitudeMillimeters;
                                        boolean zA1S6 = AnonymousClass001.A1S(l11);
                                        Long l12 = c35848H4m.altitudeMillimeters;
                                        if (GTE.A0B(l11, l12, zA1S6, AnonymousClass001.A1S(l12))) {
                                            Long l13 = this.altitudeAccuracyMillimeters;
                                            boolean zA1S7 = AnonymousClass001.A1S(l13);
                                            Long l14 = c35848H4m.altitudeAccuracyMillimeters;
                                            if (GTE.A0B(l13, l14, zA1S7, AnonymousClass001.A1S(l14))) {
                                                Long l15 = this.bearingDegrees;
                                                boolean zA1S8 = AnonymousClass001.A1S(l15);
                                                Long l16 = c35848H4m.bearingDegrees;
                                                if (!GTE.A0B(l15, l16, zA1S8, AnonymousClass001.A1S(l16))) {
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Arrays.deepHashCode(new Object[]{this.latitude, this.longitude, this.timestampMilliseconds, this.accuracyMillimeters, this.speedMillimetersPerSecond, this.altitudeMillimeters, this.altitudeAccuracyMillimeters, this.bearingDegrees});
    }

    public String toString() {
        return GTE.A00(this);
    }
}
