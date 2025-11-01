package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.collect.ImmutableMap;
import java.util.Arrays;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.8MC */
/* loaded from: classes5.dex */
public final class C8MC {
    public static volatile Integer A0E;
    public static volatile Integer A0F;
    public final long A00;
    public final long A01;
    public final long A02;
    public final C8MA A03;
    public final ImmutableMap A04;
    public final Integer A05;
    public final Integer A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final String A0B;
    public final Set A0C;
    public final byte[] A0D;

    /* JADX WARN: Multi-variable type inference failed */
    public C8MC(C8M9 c8m9) {
        ImmutableMap immutableMap = c8m9.A04;
        String str = "capabilities";
        ImmutableMap immutableMap2 = immutableMap;
        if (immutableMap != null) {
            this.A04 = immutableMap;
            this.A05 = c8m9.A05;
            this.A07 = c8m9.A07;
            C8MA c8ma = c8m9.A03;
            str = "endpointInfo";
            immutableMap2 = c8ma;
            if (c8ma != 0) {
                this.A03 = c8ma;
                this.A08 = c8m9.A08;
                this.A09 = c8m9.A09;
                this.A00 = c8m9.A00;
                this.A01 = c8m9.A01;
                this.A02 = c8m9.A02;
                this.A0D = c8m9.A0D;
                this.A06 = c8m9.A06;
                this.A0A = c8m9.A0A;
                this.A0B = c8m9.A0B;
                this.A0C = Collections.unmodifiableSet(c8m9.A0C);
                return;
            }
        }
        C2N6.A07(immutableMap2, str);
        throw C0RU.createAndThrow();
    }

    private Integer A00() {
        if (this.A0C.contains("coworkerStatus")) {
            return this.A05;
        }
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = C0RG.A00;
                }
            }
        }
        return A0E;
    }

    public Integer A01() {
        if (this.A0C.contains("participantSource")) {
            return this.A06;
        }
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = C0RG.A00;
                }
            }
        }
        return A0F;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C8MC) {
                C8MC c8mc = (C8MC) obj;
                if (!C24750yX.areEqual(this.A04, c8mc.A04) || A00() != c8mc.A00() || !C24750yX.areEqual(this.A07, c8mc.A07) || !C24750yX.areEqual(this.A03, c8mc.A03) || !C24750yX.areEqual(this.A08, c8mc.A08) || !C24750yX.areEqual(this.A09, c8mc.A09) || this.A00 != c8mc.A00 || this.A01 != c8mc.A01 || this.A02 != c8mc.A02 || !C24750yX.areEqual(this.A0D, c8mc.A0D) || A01() != c8mc.A01() || !C24750yX.areEqual(this.A0A, c8mc.A0A) || !C24750yX.areEqual(this.A0B, c8mc.A0B)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A0D, C2N6.A01(C2N6.A01(C2N6.A01(C2N6.A04(this.A09, C2N6.A04(this.A08, C2N6.A04(this.A03, C2N6.A04(this.A07, (C2N6.A03(this.A04) * 31) + AbstractC165647oU.A09(A00()))))), this.A00), this.A01), this.A02));
        Integer numA01 = A01();
        return C2N6.A04(this.A0B, C2N6.A04(this.A0A, (iA04 * 31) + (numA01 != null ? numA01.intValue() : -1)));
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append("FbWebrtcConferenceParticipantInfo{capabilities=");
        sb.append(this.A04);
        sb.append(", coworkerStatus=");
        Integer numA00 = A00();
        if (numA00 != null) {
            switch (numA00.intValue()) {
                case 1:
                    str = "COWORKER";
                    break;
                case 2:
                    str = "FOREIGN_USER";
                    break;
                case 3:
                    str = "LIMITED_USER";
                    break;
                case 4:
                    str = "LIMITED_OR_VC_ONLY";
                    break;
                default:
                    str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sb.append(str);
        sb.append(", displayName=");
        sb.append(this.A07);
        sb.append(", endpointInfo=");
        sb.append(this.A03);
        sb.append(", firstName=");
        sb.append(this.A08);
        sb.append(", fullName=");
        sb.append(this.A09);
        sb.append(", lastConnectedTime=");
        sb.append(this.A00);
        sb.append(", lastDominantSpeakerTime=");
        sb.append(this.A01);
        sb.append(", lastUpdateTime=");
        sb.append(this.A02);
        sb.append(", participantIdentityKey=");
        sb.append(Arrays.toString(this.A0D));
        sb.append(", participantSource=");
        sb.append(C8MD.A00(A01()));
        sb.append(", profilePictureUri=");
        sb.append(this.A0A);
        sb.append(", workCompanyName=");
        sb.append(this.A0B);
        sb.append("}");
        return sb.toString();
    }
}
