package p000X;

import java.util.Arrays;

/* renamed from: X.QyN, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54209QyN implements InterfaceC164057lV {
    public static final C132756Mc A06 = AbstractC50863Ofy.A0P(AbstractC50863Ofy.A0M(), "application/id3");
    public static final C132756Mc A07 = AbstractC50863Ofy.A0P(AbstractC50863Ofy.A0M(), "application/x-scte35");
    public long A00;
    public long A01;
    public String A02;
    public String A03;
    public byte[] A04;
    public int A05;

    @Override // p000X.InterfaceC164057lV
    public byte[] BP2() {
        if (BP3() != null) {
            return this.A04;
        }
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public C132756Mc BP3() {
        String str;
        String str2 = this.A02;
        switch (str2.hashCode()) {
            case -1468477611:
                if (str2.equals("urn:scte:scte35:2014:bin")) {
                    return A07;
                }
                return null;
            case -795945609:
                str = "https://aomedia.org/emsg/ID3";
                break;
            case 1303648457:
                str = "https://developer.apple.com/streaming/emsg-id3";
                break;
            default:
                return null;
        }
        if (str2.equals(str)) {
            return A06;
        }
        return null;
    }

    @Override // p000X.InterfaceC164057lV
    public /* synthetic */ void Chk(C132536Lg c132536Lg) {
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C54209QyN c54209QyN = (C54209QyN) obj;
                if (this.A00 != c54209QyN.A00 || this.A01 != c54209QyN.A01 || !AbstractC57752iI.A00(this.A02, c54209QyN.A02) || !AbstractC57752iI.A00(this.A03, c54209QyN.A03) || !Arrays.equals(this.A04, c54209QyN.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int i = this.A05;
        if (i != 0) {
            return i;
        }
        int iA0F = AbstractC50865Og0.A0F(this.A04, AnonymousClass002.A01(this.A01, AnonymousClass002.A01(this.A00, (((527 + C18P.A06(this.A02)) * 31) + AbstractC50863Ofy.A0E(this.A03)) * 31)));
        this.A05 = iA0F;
        return iA0F;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("EMSG: scheme=");
        sbA0k.append(this.A02);
        sbA0k.append(", id=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC36434HSp.A00(12));
        sbA0k.append(this.A00);
        sbA0k.append(", value=");
        return AnonymousClass001.A0e(this.A03, sbA0k);
    }
}
