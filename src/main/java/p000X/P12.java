package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes10.dex */
public final class P12 extends C0JW {
    public long A00;
    public Boolean A01;
    public Integer A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P12) {
                P12 p12 = (P12) obj;
                if (!C24750yX.areEqual(this.A06, p12.A06) || !C24750yX.areEqual(this.A05, p12.A05) || !C24750yX.areEqual(this.A03, p12.A03) || !C24750yX.areEqual(this.A04, p12.A04) || this.A00 != p12.A00 || this.A02 != p12.A02 || !C24750yX.areEqual(this.A07, p12.A07) || !C24750yX.areEqual(this.A01, p12.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str;
        int iA00 = AbstractC22364AkP.A00(this.A00, AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A05, AbstractC93734aB.A03(this.A06)))));
        int iIntValue = this.A02.intValue();
        switch (iIntValue) {
            case 1:
                str = "IMAGE";
                break;
            case 2:
                str = "IMAGE_PHOTO";
                break;
            default:
                str = "AUDIO";
                break;
        }
        return AnonymousClass001.A04(this.A07, (iA00 + str.hashCode() + iIntValue) * 31) + AnonymousClass001.A00(this.A01);
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CapturedSnapshot(sessionId=");
        sbA0k.append(this.A06);
        sbA0k.append(", playerSessionId=");
        sbA0k.append(this.A05);
        sbA0k.append(", fullFilePath=");
        sbA0k.append(this.A03);
        sbA0k.append(AbstractC93724aA.A00(18));
        sbA0k.append(this.A04);
        sbA0k.append(", previewTimestampUs=");
        sbA0k.append(this.A00);
        sbA0k.append(", type=");
        Integer num = this.A02;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "IMAGE";
                    break;
                case 2:
                    str = "IMAGE_PHOTO";
                    break;
                default:
                    str = "AUDIO";
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", tags=");
        sbA0k.append(this.A07);
        sbA0k.append(", isFinalSnapshot=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
