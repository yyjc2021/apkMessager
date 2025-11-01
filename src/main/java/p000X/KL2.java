package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* loaded from: classes8.dex */
public final class KL2 implements InterfaceC30062E6z {
    public InterfaceC44493Kxa A00;
    public Integer A01;

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return AbstractC56223RyW.A00(27);
            case 2:
                return "CODE";
            case 3:
                return "TABLE";
            case 4:
                return "LARGE_TABLE";
            case 5:
                return "MEDIA_GRID";
            case 6:
                return "MAP";
            case 7:
                return "REELS";
            case 8:
                return "COMPACT_ENTITY";
            case 9:
                return "LATEX";
            case 10:
                return AbstractC93724aA.A00(257);
            case 11:
                return "VSTACK";
            case 12:
                return "CTA";
            case 13:
                return "SOURCES_FOOTER";
            case 14:
                return "AI_PLANNER";
            case 15:
                return "AI_PLANNER_STEP_SNIPPET";
            default:
                return "LANDING";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof KL2) {
                KL2 kl2 = (KL2) obj;
                if (this.A01 != kl2.A01 || !C24750yX.areEqual(this.A00, kl2.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return (C18Q.A03(num, A00(num)) * 31) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("UnifiedResponseDemoFragmentArgs(screenContentType=");
        Integer num = this.A01;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(", factory=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
