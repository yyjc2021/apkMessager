package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Cz3, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27636Cz3 {
    public C27629Cyv A00;
    public C27629Cyv A01;
    public C27629Cyv A02;
    public CKO A03;
    public Integer A04;
    public Integer A05;
    public Integer A06;
    public Integer A07;
    public String A08;
    public String A09;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "AMBIENT";
            case 2:
                return "LISTENING";
            case 3:
                return "THINKING";
            case 4:
                return "RESPONDING";
            case 5:
                return "ENDED";
            case 6:
                return "FAILED";
            case 7:
                return "NONE";
            default:
                return "CONNECTING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C27636Cz3) {
                C27636Cz3 c27636Cz3 = (C27636Cz3) obj;
                if (!C24750yX.areEqual(this.A09, c27636Cz3.A09) || this.A07 != c27636Cz3.A07 || !C24750yX.areEqual(this.A00, c27636Cz3.A00) || !C24750yX.areEqual(this.A01, c27636Cz3.A01) || !C24750yX.areEqual(this.A02, c27636Cz3.A02) || this.A03 != c27636Cz3.A03 || !C24750yX.areEqual(this.A04, c27636Cz3.A04) || !C24750yX.areEqual(this.A06, c27636Cz3.A06) || !C24750yX.areEqual(this.A05, c27636Cz3.A05) || !C24750yX.areEqual(this.A08, c27636Cz3.A08)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AbstractC93734aB.A03(this.A09);
        Integer num = this.A07;
        return ((((((((((((((((iA03 + C18Q.A03(num, A00(num))) * 31) + AnonymousClass001.A00(this.A00)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AnonymousClass001.A00(this.A03)) * 31) + AnonymousClass001.A00(this.A04)) * 31) + AnonymousClass001.A00(this.A06)) * 31) + AnonymousClass001.A00(this.A05)) * 31) + AbstractC93734aB.A04(this.A08);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ThreadEmbodimentData(id=");
        sbA0k.append(this.A09);
        sbA0k.append(", voiceState=");
        Integer num = this.A07;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", backgroundMedia=");
        sbA0k.append(this.A00);
        sbA0k.append(", foregroundMedia=");
        sbA0k.append(this.A01);
        sbA0k.append(", generatedMedia=");
        sbA0k.append(this.A02);
        sbA0k.append(", botAnimationType=");
        sbA0k.append(this.A03);
        sbA0k.append(", currentChapterIndex=");
        sbA0k.append(this.A04);
        sbA0k.append(", totalChapterCount=");
        sbA0k.append(this.A06);
        sbA0k.append(", score=");
        sbA0k.append(this.A05);
        sbA0k.append(", botSpeakerId=");
        return AbstractC22360AkL.A0t(this.A08, sbA0k);
    }
}
