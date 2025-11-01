package p000X;

import java.util.List;

/* loaded from: classes5.dex */
public final class AFP implements InterfaceC21884Ac3 {
    public final int A00;
    public final int A01;
    public final int A02;
    public final long A03;
    public final long A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final String A09;
    public final String A0A;
    public final List A0B;
    public final List A0C;
    public final List A0D;

    public AFP(String str, String str2, String str3, String str4, String str5, String str6, List list, List list2, List list3, int i, int i2, int i3, long j, long j2) {
        this.A08 = str;
        this.A0A = str2;
        this.A09 = str3;
        this.A05 = str4;
        this.A00 = i;
        this.A0B = list;
        this.A0C = list2;
        this.A0D = list3;
        this.A03 = j;
        this.A04 = j2;
        this.A02 = i2;
        this.A06 = str5;
        this.A01 = i3;
        this.A07 = str6;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AFP) {
                AFP afp = (AFP) obj;
                if (!C24750yX.areEqual(this.A08, afp.A08) || !C24750yX.areEqual(this.A0A, afp.A0A) || !C24750yX.areEqual(this.A09, afp.A09) || !C24750yX.areEqual(this.A05, afp.A05) || this.A00 != afp.A00 || !C24750yX.areEqual(this.A0B, afp.A0B) || !C24750yX.areEqual(this.A0C, afp.A0C) || !C24750yX.areEqual(this.A0D, afp.A0D) || this.A03 != afp.A03 || this.A04 != afp.A04 || this.A02 != afp.A02 || !C24750yX.areEqual(this.A06, afp.A06) || this.A01 != afp.A01 || !C24750yX.areEqual(this.A07, afp.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A07, (AnonymousClass001.A04(this.A06, (AnonymousClass002.A01(this.A04, AnonymousClass002.A01(this.A03, (((((((((AnonymousClass001.A04(this.A09, (AbstractC93734aB.A03(this.A08) + C18P.A05(this.A0A)) * 31) + C18P.A05(this.A05)) * 31) + this.A00) * 31) + AnonymousClass001.A00(this.A0B)) * 31) + AnonymousClass001.A00(this.A0C)) * 31) + AbstractC93734aB.A02(this.A0D)) * 31)) + this.A02) * 31) + this.A01) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CameraAnalyticsInfo(oneCameraActiveSessionID=");
        sbA0k.append(this.A08);
        sbA0k.append(", productSessionID=");
        sbA0k.append(this.A0A);
        sbA0k.append(", productName=");
        sbA0k.append(this.A09);
        sbA0k.append(ECE.A00(36));
        sbA0k.append(this.A05);
        sbA0k.append(", cameraFacing=");
        sbA0k.append(this.A00);
        sbA0k.append(", effectIDs=");
        sbA0k.append(this.A0B);
        sbA0k.append(", effectInstanceIDs=");
        sbA0k.append(this.A0C);
        sbA0k.append(", effectSessionIDs=");
        sbA0k.append(this.A0D);
        sbA0k.append(", availableMemoryMb=");
        sbA0k.append(this.A03);
        sbA0k.append(", totalMemoryMb=");
        sbA0k.append(this.A04);
        sbA0k.append(", photoCaptureType=");
        sbA0k.append(this.A02);
        sbA0k.append(", isCameraColdStart=");
        sbA0k.append(this.A06);
        sbA0k.append(", cameraType=");
        sbA0k.append(this.A01);
        sbA0k.append(", isPowerSaveMode=");
        sbA0k.append(this.A07);
        return C18P.A0o(sbA0k);
    }
}
