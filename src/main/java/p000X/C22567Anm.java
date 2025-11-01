package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Anm */
/* loaded from: classes6.dex */
public final class C22567Anm extends C0JW {
    public final AbstractC26049CPs A00;
    public final Integer A01;

    @NeverInline
    public C22567Anm(AbstractC26049CPs abstractC26049CPs, Integer num) {
        this.A01 = num;
        this.A00 = abstractC26049CPs;
    }

    public static String A00(Integer num) {
        int i;
        switch (num.intValue()) {
            case 1:
                return "CALL_CONTROLS";
            case 2:
                i = 311;
                break;
            case 3:
                i = 308;
                break;
            default:
                return "NONE";
        }
        return AbstractC165597oP.A00(i);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C22567Anm) {
                C22567Anm c22567Anm = (C22567Anm) obj;
                if (this.A01 != c22567Anm.A01 || !C24750yX.areEqual(this.A00, c22567Anm.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A01;
        return C18N.A07(this.A00, C18Q.A03(num, A00(num)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CallUiState(controlsState=");
        Integer num = this.A01;
        sbA0k.append(num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(AbstractC165597oP.A00(245));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }

    public C22567Anm() {
        this(C22705Aq5.A00, C0RG.A01);
    }
}
