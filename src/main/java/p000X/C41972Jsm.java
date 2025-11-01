package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Jsm */
/* loaded from: classes8.dex */
public final class C41972Jsm {
    public final Integer A00;
    public final String A01;
    public final Function0 A02;
    public final Function0 A03;

    public C41972Jsm(Integer num, String str, Function0 function0, Function0 function02) {
        AbstractC22360AkL.A1O(function0, function02);
        this.A00 = num;
        this.A01 = str;
        this.A03 = function0;
        this.A02 = function02;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "DELETE";
            case 2:
                return "EDIT";
            case 3:
                return "CREATE_PAST_FUTURE";
            case 4:
                return "EDIT_PAST_FUTURE";
            case 5:
                return "EDIT_PAST_TASK";
            case 6:
                return "CREATE_FDD";
            case 7:
                return "EDIT_OR_DELETE_FDD";
            default:
                return "CREATE";
        }
    }

    public static boolean A01(Integer num, Object obj, Function0 function0, Function0 function02, C0WC c0wc) {
        return c0wc.AH4(obj, new KPM(new C41972Jsm(num, null, function0, function02)));
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41972Jsm) {
                C41972Jsm c41972Jsm = (C41972Jsm) obj;
                if (this.A00 != c41972Jsm.A00 || !C24750yX.areEqual(this.A01, c41972Jsm.A01) || !C24750yX.areEqual(this.A03, c41972Jsm.A03) || !C24750yX.areEqual(this.A02, c41972Jsm.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Integer num = this.A00;
        return C18N.A07(this.A02, AnonymousClass002.A03(this.A03, (((num == null ? 0 : C18Q.A03(num, A00(num))) * 31) + AbstractC93734aB.A04(this.A01)) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ErrorInfo(errorType=");
        Integer num = this.A00;
        AbstractC36440HSv.A1I(sbA0k, num != null ? A00(num) : StrictModeDI.empty);
        sbA0k.append(this.A01);
        sbA0k.append(", onSuccess=");
        sbA0k.append(this.A03);
        sbA0k.append(", onFailure=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }

    public C41972Jsm() {
        this(null, null, C43707Kjp.A00, C43708Kjq.A00);
    }
}
