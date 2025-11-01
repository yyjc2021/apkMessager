package p000X;

import android.content.Context;
import java.util.List;
import java.util.Map;

/* renamed from: X.MZd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46983MZd {
    public Context A00;
    public OX8 A01;
    public N0O A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public List A09;
    public List A0A;
    public Map A0B;
    public Map A0C;
    public boolean A0D;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46983MZd) {
                C46983MZd c46983MZd = (C46983MZd) obj;
                if (!C24750yX.areEqual(this.A00, c46983MZd.A00) || !C24750yX.areEqual(this.A02, c46983MZd.A02) || !C24750yX.areEqual(this.A07, c46983MZd.A07) || !C24750yX.areEqual(this.A08, c46983MZd.A08) || !C24750yX.areEqual(this.A03, c46983MZd.A03) || !C24750yX.areEqual(this.A04, c46983MZd.A04) || !C24750yX.areEqual(this.A05, c46983MZd.A05) || !C24750yX.areEqual(this.A0A, c46983MZd.A0A) || !C24750yX.areEqual(this.A06, c46983MZd.A06) || !C24750yX.areEqual(this.A0B, c46983MZd.A0B) || !C24750yX.areEqual(this.A0C, c46983MZd.A0C) || !C24750yX.areEqual(this.A01, c46983MZd.A01) || !C24750yX.areEqual(this.A09, c46983MZd.A09) || this.A0D != c46983MZd.A0D) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(((AnonymousClass002.A03(this.A01, (AnonymousClass002.A03(this.A0B, AnonymousClass001.A04(this.A06, (((((((AnonymousClass001.A04(this.A08, AnonymousClass001.A04(this.A07, AnonymousClass002.A03(this.A02, C18N.A06(this.A00)))) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A0A)) * 31)) + AnonymousClass001.A00(this.A0C)) * 31) * 31) + AnonymousClass001.A00(this.A09)) * 31, this.A0D) * 31;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PttGenerationParams(context=");
        sbA0k.append(this.A00);
        sbA0k.append(", pttManager=");
        sbA0k.append(this.A02);
        sbA0k.append(", paymentType=");
        sbA0k.append(this.A07);
        sbA0k.append(", uplSessionId=");
        sbA0k.append(this.A08);
        sbA0k.append(", authTicketClientId=");
        sbA0k.append(this.A03);
        sbA0k.append(", certificate=");
        sbA0k.append(this.A04);
        sbA0k.append(", encryptionKeyId=");
        sbA0k.append(this.A05);
        sbA0k.append(", encryptionKeyTrustChain=");
        sbA0k.append(this.A0A);
        sbA0k.append(AbstractC22351AkC.A00(209));
        sbA0k.append(this.A06);
        sbA0k.append(AbstractC93724aA.A00(106));
        sbA0k.append(this.A0B);
        sbA0k.append(", sensitiveKeyMap=");
        sbA0k.append(this.A0C);
        sbA0k.append(", pttObserver=");
        sbA0k.append(this.A01);
        sbA0k.append(", authTicketType=");
        sbA0k.append((String) null);
        sbA0k.append(C18M.A00(117));
        sbA0k.append(this.A09);
        sbA0k.append(", enableTrustedDeviceSignal=");
        sbA0k.append(this.A0D);
        sbA0k.append(", extraSigningFingerprints=");
        sbA0k.append((Object) null);
        sbA0k.append(", customSignatureCallback=");
        return AnonymousClass001.A0a(null, sbA0k);
    }
}
