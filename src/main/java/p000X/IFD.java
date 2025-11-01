package p000X;

/* loaded from: classes8.dex */
public final class IFD extends C0JW {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    public IFD() {
        this.A00 = null;
        this.A02 = null;
        this.A03 = null;
        this.A04 = null;
        this.A05 = null;
        this.A06 = null;
        this.A01 = null;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof IFD) {
                IFD ifd = (IFD) obj;
                if (!C24750yX.areEqual(this.A00, ifd.A00) || !C24750yX.areEqual(this.A02, ifd.A02) || !C24750yX.areEqual(this.A03, ifd.A03) || !C24750yX.areEqual(this.A04, ifd.A04) || !C24750yX.areEqual(this.A05, ifd.A05) || !C24750yX.areEqual(this.A06, ifd.A06) || !C24750yX.areEqual(this.A01, ifd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC36435HSq.A0C(((((((((C18P.A05(this.A00) * 31) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31, C18P.A05(this.A06)) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MinimumVersions(minimumFoAAppVersion=");
        sbA0k.append(this.A00);
        sbA0k.append(", minimumMwaVersion=");
        sbA0k.append(this.A02);
        sbA0k.append(", minimumPalomaFirmwareVersion=");
        sbA0k.append(this.A03);
        sbA0k.append(", minimumPalomaFirmwareVersionForWifiDirect=");
        sbA0k.append(this.A04);
        sbA0k.append(", minimumSupernovaFirmwareVersion=");
        sbA0k.append(this.A05);
        sbA0k.append(", minimumSupernovaFirmwareVersionForWifiDirect=");
        sbA0k.append(this.A06);
        AbstractC36440HSv.A1S(sbA0k, ", minimumHypernovaGlassesFirmwareVersion=");
        sbA0k.append(", minimumHypernovaGlassesFirmwareForWifiDirect=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }

    public IFD(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.A00 = str;
        this.A02 = str2;
        this.A03 = str3;
        this.A04 = str4;
        this.A05 = str5;
        this.A06 = str6;
        this.A01 = str7;
    }
}
