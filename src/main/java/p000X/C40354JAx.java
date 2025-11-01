package p000X;

import java.util.UUID;

/* renamed from: X.JAx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40354JAx {
    public C52859Puf A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public UUID A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40354JAx) {
                C40354JAx c40354JAx = (C40354JAx) obj;
                if (!C24750yX.areEqual(this.A0C, c40354JAx.A0C) || !C24750yX.areEqual(this.A00, c40354JAx.A00) || !C24750yX.areEqual(this.A01, c40354JAx.A01) || !C24750yX.areEqual(this.A07, c40354JAx.A07) || !C24750yX.areEqual(this.A06, c40354JAx.A06) || !C24750yX.areEqual(this.A09, c40354JAx.A09) || !C24750yX.areEqual(this.A03, c40354JAx.A03) || !C24750yX.areEqual(this.A04, c40354JAx.A04) || !C24750yX.areEqual(this.A02, c40354JAx.A02) || !C24750yX.areEqual(this.A05, c40354JAx.A05) || !C24750yX.areEqual(this.A08, c40354JAx.A08) || !C24750yX.areEqual(this.A0B, c40354JAx.A0B) || !C24750yX.areEqual(this.A0A, c40354JAx.A0A)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((((((((((((((((((C18N.A06(this.A0C) + AnonymousClass001.A00(this.A00)) * 31) + C18P.A05(this.A01)) * 31) + C18P.A05(this.A07)) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A09)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A08)) * 31) + C18P.A05(this.A0B)) * 31) + AbstractC93734aB.A04(this.A0A);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkedDeviceConfig(serviceUUID=");
        sbA0k.append(this.A0C);
        sbA0k.append(", linkSecurity=");
        sbA0k.append(this.A00);
        sbA0k.append(", BtcAddress=");
        sbA0k.append(this.A01);
        sbA0k.append(", firmwareVersion=");
        sbA0k.append(this.A07);
        sbA0k.append(", deviceSerial=");
        sbA0k.append(this.A06);
        sbA0k.append(", ipAddress=");
        sbA0k.append(this.A09);
        sbA0k.append(", deviceImageAssetURI=");
        sbA0k.append(this.A03);
        sbA0k.append(", deviceModelName=");
        sbA0k.append(this.A04);
        sbA0k.append(", buildFlavor=");
        sbA0k.append(this.A02);
        sbA0k.append(", deviceName=");
        sbA0k.append(this.A05);
        sbA0k.append(", hardwareType=");
        sbA0k.append(this.A08);
        sbA0k.append(", macAddress=");
        sbA0k.append(this.A0B);
        sbA0k.append(", loggingName=");
        return AbstractC22360AkL.A0t(this.A0A, sbA0k);
    }
}
