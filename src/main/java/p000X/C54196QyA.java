package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;

@Deprecated
/* renamed from: X.QyA, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54196QyA implements InterfaceC164057lV {
    public String A00;
    public String A01;

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ byte[] BP2() {
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ C132756Mc BP3() {
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // p000X.InterfaceC164057lV
    public void Chk(C132536Lg c132536Lg) {
        Integer numA03;
        Integer numA032;
        Integer numA033;
        Integer numA034;
        String str = this.A00;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS") && (numA03 = C1TD.A03(this.A01)) != null) {
                    c132536Lg.A0T = numA03;
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS") && (numA032 = C1TD.A03(this.A01)) != null) {
                    c132536Lg.A0S = numA032;
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER") && (numA033 = C1TD.A03(this.A01)) != null) {
                    c132536Lg.A0U = numA033;
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    c132536Lg.A06 = this.A01;
                    break;
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    c132536Lg.A0D = this.A01;
                    break;
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    c132536Lg.A0G = this.A01;
                    break;
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    c132536Lg.A0B = this.A01;
                    break;
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER") && (numA034 = C1TD.A03(this.A01)) != null) {
                    c132536Lg.A0J = numA034;
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    c132536Lg.A05 = this.A01;
                    break;
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    c132536Lg.A07 = this.A01;
                    break;
                }
                break;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54196QyA c54196QyA = (C54196QyA) obj;
                if (!this.A00.equals(c54196QyA.A00) || !this.A01.equals(c54196QyA.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A00, 527));
    }

    public String toString() {
        return AbstractC10760Rg.A0x("VC: ", this.A00, InbandTelemetryBweEstimate.KEY_VALUE_SEPARATOR, this.A01);
    }
}
