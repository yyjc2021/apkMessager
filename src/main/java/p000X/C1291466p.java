package p000X;

import android.util.Base64;
import java.util.Arrays;

/* renamed from: X.66p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1291466p extends C0JW {
    public int A00;
    public int A01;
    public final int A02;
    public final int A03;
    public final long A04;
    public final long A05;
    public final Boolean A06;
    public final Integer A07;
    public final Integer A08;
    public final Long A09;
    public final Long A0A;
    public final Long A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final String A0K;
    public final String A0L;
    public final boolean A0M;
    public final boolean A0N;
    public final byte[] A0O;
    public final byte[] A0P;
    public final byte[] A0Q;
    public final byte[] A0R;

    public C1291466p(Boolean bool, Integer num, Integer num2, Long l, Long l2, Long l3, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, int i, int i2, int i3, int i4, long j, long j2, boolean z, boolean z2) {
        this.A05 = j;
        this.A0Q = bArr;
        this.A0O = bArr2;
        this.A0P = bArr3;
        this.A0A = l;
        this.A0C = str;
        this.A07 = num;
        this.A0R = bArr4;
        this.A0K = str2;
        this.A0J = str3;
        this.A0I = str4;
        this.A0B = l2;
        this.A02 = i;
        this.A0F = str5;
        this.A03 = i2;
        this.A04 = j2;
        this.A0N = z;
        this.A0G = str6;
        this.A0H = str7;
        this.A06 = bool;
        this.A08 = num2;
        this.A0D = str8;
        this.A09 = l3;
        this.A0E = str9;
        this.A0L = str10;
        this.A0M = z2;
        this.A01 = i3;
        this.A00 = i4;
    }

    public final boolean A00() {
        int i = this.A03;
        return i == AbstractC1291666r.A00(C0RG.A0u) || i == AbstractC1291666r.A00(C0RG.A0j);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1291466p) {
                C1291466p c1291466p = (C1291466p) obj;
                if (this.A05 != c1291466p.A05 || !C24750yX.areEqual(this.A0Q, c1291466p.A0Q) || !C24750yX.areEqual(this.A0O, c1291466p.A0O) || !C24750yX.areEqual(this.A0P, c1291466p.A0P) || !C24750yX.areEqual(this.A0A, c1291466p.A0A) || !C24750yX.areEqual(this.A0C, c1291466p.A0C) || !C24750yX.areEqual(this.A07, c1291466p.A07) || !C24750yX.areEqual(this.A0R, c1291466p.A0R) || !C24750yX.areEqual(this.A0K, c1291466p.A0K) || !C24750yX.areEqual(this.A0J, c1291466p.A0J) || !C24750yX.areEqual(this.A0I, c1291466p.A0I) || !C24750yX.areEqual(this.A0B, c1291466p.A0B) || this.A02 != c1291466p.A02 || !C24750yX.areEqual(this.A0F, c1291466p.A0F) || this.A03 != c1291466p.A03 || this.A04 != c1291466p.A04 || this.A0N != c1291466p.A0N || !C24750yX.areEqual(this.A0G, c1291466p.A0G) || !C24750yX.areEqual(this.A0H, c1291466p.A0H) || !C24750yX.areEqual(this.A06, c1291466p.A06) || !C24750yX.areEqual(this.A08, c1291466p.A08) || !C24750yX.areEqual(this.A0D, c1291466p.A0D) || !C24750yX.areEqual(this.A09, c1291466p.A09) || !C24750yX.areEqual(this.A0E, c1291466p.A0E) || !C24750yX.areEqual(this.A0L, c1291466p.A0L) || this.A0M != c1291466p.A0M || this.A01 != c1291466p.A01 || this.A00 != c1291466p.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA00 = AnonymousClass002.A00(this.A05);
        byte[] bArr = this.A0Q;
        int iHashCode = (iA00 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.A0O;
        int iHashCode2 = (iHashCode + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
        byte[] bArr3 = this.A0P;
        int iHashCode3 = (((((((iHashCode2 + (bArr3 == null ? 0 : Arrays.hashCode(bArr3))) * 31) + AnonymousClass001.A00(this.A0A)) * 31) + C18P.A05(this.A0C)) * 31) + AnonymousClass001.A00(this.A07)) * 31;
        byte[] bArr4 = this.A0R;
        return ((AbstractC56782gY.A01((((((((((((AnonymousClass001.A04(this.A0H, (AbstractC56782gY.A01(AnonymousClass002.A01(this.A04, (((((((((((((((iHashCode3 + (bArr4 == null ? 0 : Arrays.hashCode(bArr4))) * 31) + C18P.A05(this.A0K)) * 31) + C18P.A05(this.A0J)) * 31) + C18P.A05(this.A0I)) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + this.A02) * 31) + C18P.A05(this.A0F)) * 31) + this.A03) * 31), this.A0N) + C18P.A05(this.A0G)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A08)) * 31) + C18P.A05(this.A0D)) * 31) + AnonymousClass001.A00(this.A09)) * 31) + C18P.A05(this.A0E)) * 31) + AbstractC93734aB.A04(this.A0L)) * 31, this.A0M) + this.A01) * 31) + this.A00;
    }

    public String toString() {
        String strEncodeToString;
        String strEncodeToString2;
        String strEncodeToString3;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("messagePk: ");
        sbA0k.append(this.A05);
        sbA0k.append(", plainTextHash: ");
        byte[] bArr = this.A0Q;
        String strEncodeToString4 = null;
        if (bArr != null) {
            strEncodeToString = Base64.encodeToString(bArr, 11);
            C24750yX.A0C(strEncodeToString);
        } else {
            strEncodeToString = null;
        }
        sbA0k.append(strEncodeToString);
        sbA0k.append(", fileEncSha256: ");
        byte[] bArr2 = this.A0O;
        if (bArr2 != null) {
            strEncodeToString2 = Base64.encodeToString(bArr2, 11);
            C24750yX.A0C(strEncodeToString2);
        } else {
            strEncodeToString2 = null;
        }
        sbA0k.append(strEncodeToString2);
        sbA0k.append(", mediaKey: ");
        byte[] bArr3 = this.A0P;
        if (bArr3 != null) {
            strEncodeToString3 = Base64.encodeToString(bArr3, 11);
            C24750yX.A0C(strEncodeToString3);
        } else {
            strEncodeToString3 = null;
        }
        sbA0k.append(strEncodeToString3);
        sbA0k.append(", mediaKeyTimestamp: ");
        sbA0k.append(this.A0A);
        sbA0k.append(", directPath: ");
        sbA0k.append(this.A0C);
        sbA0k.append(", mediaType: ");
        sbA0k.append(this.A07);
        sbA0k.append(", sideCar: ");
        byte[] bArr4 = this.A0R;
        if (bArr4 != null) {
            strEncodeToString4 = Base64.encodeToString(bArr4, 11);
            C24750yX.A0C(strEncodeToString4);
        }
        sbA0k.append(strEncodeToString4);
        sbA0k.append(", scanLengths: ");
        sbA0k.append(this.A0K);
        sbA0k.append(", receiverFetchId: ");
        sbA0k.append(this.A0J);
        sbA0k.append(", receiverFetchCdnUrl: ");
        sbA0k.append(this.A0I);
        sbA0k.append(", receiverFetchCdnUrlExpirationTimestamp: ");
        sbA0k.append(this.A0B);
        sbA0k.append(", contentType: ");
        sbA0k.append(this.A02);
        sbA0k.append(", mimeType: ");
        sbA0k.append(this.A0F);
        sbA0k.append(", mcdAttachmentType: ");
        sbA0k.append(this.A03);
        sbA0k.append(", messageAgeMs: ");
        sbA0k.append(this.A04);
        sbA0k.append(", isLegacyAttachment: ");
        sbA0k.append(this.A0N);
        sbA0k.append(", persistedPath: ");
        sbA0k.append(this.A0G);
        sbA0k.append(", persistentId: ");
        sbA0k.append(this.A0H);
        sbA0k.append(", hasCutoverMessage: ");
        sbA0k.append(this.A06);
        sbA0k.append(", xmaContentType: ");
        sbA0k.append(this.A08);
        sbA0k.append(", legacyAttachmentCdnUri: ");
        sbA0k.append(this.A0D);
        sbA0k.append(", legacyAttachmentCdnUriExpirationTimestampMs: ");
        sbA0k.append(this.A09);
        sbA0k.append(", legacyAttachmentFallbackUri: ");
        sbA0k.append(this.A0E);
        sbA0k.append(", stickerCdnUrl: ");
        sbA0k.append(this.A0L);
        sbA0k.append(", isDeviceBackupEligible: ");
        sbA0k.append(this.A0M);
        sbA0k.append(", scanRangeLength: ");
        sbA0k.append(this.A01);
        sbA0k.append(", scanNumber: ");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(", ", sbA0k);
    }
}
