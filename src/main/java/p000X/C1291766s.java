package p000X;

import android.util.Base64;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.66s */
/* loaded from: classes4.dex */
public final class C1291766s extends C0JW {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final Integer A04;
    public final String A05;
    public final String A06;
    public final List A07;
    public final boolean A08;
    public final boolean A09;
    public final byte[] A0A;
    public final byte[] A0B;
    public final byte[] A0C;
    public final byte[] A0D;

    public C1291766s(Integer num, String str, String str2, List list, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C24750yX.A0G(bArr, 1);
        C24750yX.A0G(bArr2, 2);
        C24750yX.A0G(bArr3, 3);
        this.A0C = bArr;
        this.A0A = bArr2;
        this.A0B = bArr3;
        this.A03 = j;
        this.A05 = str;
        this.A00 = i;
        this.A0D = bArr4;
        this.A07 = list;
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = num;
        this.A06 = str2;
        this.A09 = z;
        this.A08 = z2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1291766s) {
                C1291766s c1291766s = (C1291766s) obj;
                if (!C24750yX.areEqual(this.A0C, c1291766s.A0C) || !C24750yX.areEqual(this.A0A, c1291766s.A0A) || !C24750yX.areEqual(this.A0B, c1291766s.A0B) || this.A03 != c1291766s.A03 || !C24750yX.areEqual(this.A05, c1291766s.A05) || this.A00 != c1291766s.A00 || !C24750yX.areEqual(this.A0D, c1291766s.A0D) || !C24750yX.areEqual(this.A07, c1291766s.A07) || this.A02 != c1291766s.A02 || this.A01 != c1291766s.A01 || !C24750yX.areEqual(this.A04, c1291766s.A04) || !C24750yX.areEqual(this.A06, c1291766s.A06) || this.A09 != c1291766s.A09 || this.A08 != c1291766s.A08) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (AnonymousClass001.A04(this.A05, AnonymousClass002.A01(this.A03, ((((Arrays.hashCode(this.A0C) * 31) + Arrays.hashCode(this.A0A)) * 31) + Arrays.hashCode(this.A0B)) * 31)) + this.A00) * 31;
        byte[] bArr = this.A0D;
        return AbstractC93734aB.A00(AbstractC56782gY.A01((((((((((((iA04 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31) + AnonymousClass001.A00(this.A07)) * 31) + this.A02) * 31) + this.A01) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC93734aB.A04(this.A06)) * 31, this.A09), this.A08);
    }

    public String toString() {
        String strEncodeToString;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("plainTextHash: ");
        byte[] bArr = this.A0C;
        C24750yX.A0G(bArr, 0);
        String strEncodeToString2 = Base64.encodeToString(bArr, 11);
        C24750yX.A0C(strEncodeToString2);
        sbA0k.append(strEncodeToString2);
        sbA0k.append(", fileEncSha256: ");
        byte[] bArr2 = this.A0A;
        C24750yX.A0G(bArr2, 0);
        String strEncodeToString3 = Base64.encodeToString(bArr2, 11);
        C24750yX.A0C(strEncodeToString3);
        sbA0k.append(strEncodeToString3);
        sbA0k.append(", mediaKey: ");
        byte[] bArr3 = this.A0B;
        C24750yX.A0G(bArr3, 0);
        String strEncodeToString4 = Base64.encodeToString(bArr3, 11);
        C24750yX.A0C(strEncodeToString4);
        sbA0k.append(strEncodeToString4);
        sbA0k.append(", mediaKeyTimestamp: ");
        sbA0k.append(this.A03);
        sbA0k.append(", directPath: ");
        sbA0k.append(this.A05);
        sbA0k.append(", mediaType: ");
        sbA0k.append(this.A00);
        sbA0k.append(", sideCar: ");
        byte[] bArr4 = this.A0D;
        if (bArr4 != null) {
            strEncodeToString = Base64.encodeToString(bArr4, 11);
            C24750yX.A0C(strEncodeToString);
        } else {
            strEncodeToString = null;
        }
        sbA0k.append(strEncodeToString);
        sbA0k.append(", scanLengths: ");
        List list = this.A07;
        sbA0k.append(list != null ? C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null) : null);
        sbA0k.append(", scanRangeLength: ");
        sbA0k.append(this.A02);
        sbA0k.append(", scanNumber: ");
        sbA0k.append(this.A01);
        sbA0k.append(", contentType: ");
        sbA0k.append(this.A04);
        sbA0k.append(", mimeType: ");
        sbA0k.append(this.A06);
        sbA0k.append(", isStreamingDownload: ");
        sbA0k.append(this.A09);
        sbA0k.append(", isDeviceBackupEligible: ");
        sbA0k.append(this.A08);
        return sbA0k.toString();
    }
}
