package p000X;

import java.util.List;

/* renamed from: X.ADg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21225ADg implements InterfaceC21880Abz {
    public int A00;
    public int A01;
    public CM9 A02;
    public BOE A03;
    public CLC A04;
    public Integer A05;
    public Integer A06;
    public String A07;
    public List A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21225ADg) {
                C21225ADg c21225ADg = (C21225ADg) obj;
                if (!C24750yX.areEqual(this.A03, c21225ADg.A03) || this.A05 != c21225ADg.A05 || this.A02 != c21225ADg.A02 || !C24750yX.areEqual(this.A07, c21225ADg.A07) || this.A09 != c21225ADg.A09 || !C24750yX.areEqual(this.A08, c21225ADg.A08) || this.A0A != c21225ADg.A0A || this.A0B != c21225ADg.A0B || this.A0C != c21225ADg.A0C || this.A00 != c21225ADg.A00 || this.A01 != c21225ADg.A01 || !C24750yX.areEqual(this.A06, c21225ADg.A06) || this.A04 != c21225ADg.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = C2N6.A04(this.A06, (((C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A07, (((C2N6.A03(this.A03) * 31) + AbstractC165647oU.A09(this.A05)) * 31) + AbstractC165647oU.A08(this.A02)), this.A09)), this.A0A), this.A0B), this.A0C) * 31) + this.A00) * 31) + this.A01);
        CLC clc = this.A04;
        return (iA04 * 31) + (clc != null ? clc.ordinal() : -1);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CoplayDrawerPluginViewState{appInfo=");
        sbA0k.append(this.A03);
        sbA0k.append(", ctaButtonState=");
        sbA0k.append(AbstractC202459iz.A00(this.A05));
        sbA0k.append(", difficulty=");
        sbA0k.append(this.A02);
        sbA0k.append(", genre=");
        sbA0k.append(this.A07);
        sbA0k.append(", hasEnoughPlayers=");
        sbA0k.append(this.A09);
        sbA0k.append(", ineligibleParticipants=");
        sbA0k.append(this.A08);
        sbA0k.append(", isDmaGamingConsentUndecided=");
        sbA0k.append(this.A0A);
        sbA0k.append(", isDmaGamingNotConsented=");
        sbA0k.append(this.A0B);
        sbA0k.append(AbstractC36434HSp.A00(65));
        sbA0k.append(this.A0C);
        sbA0k.append(", maxPlayerCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", minPlayerCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", minRoundLength=");
        sbA0k.append(this.A06);
        sbA0k.append(", screenType=");
        return AbstractC165637oT.A0v(this.A04, sbA0k);
    }
}
