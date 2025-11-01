package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.6Ed, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Ed extends C0JW {
    public static final C6Ed A03 = new C6Ed(null, C0RG.A00, null);
    public final Integer A00;
    public final String A01;
    public final String A02;

    public C6Ed(String str, Integer num, String str2) {
        C24750yX.A0G(num, 3);
        this.A01 = str;
        this.A02 = str2;
        this.A00 = num;
    }

    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "TRANSLATING";
            case 2:
                return "VIEW_ORIGINAL";
            case 3:
                return "VIEW_TRANSLATION";
            case 4:
                return "FAILED_TO_TRANSLATE";
            default:
                return "NONE";
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C6Ed) {
                C6Ed c6Ed = (C6Ed) obj;
                if (!C24750yX.areEqual(this.A01, c6Ed.A01) || !C24750yX.areEqual(this.A02, c6Ed.A02) || this.A00 != c6Ed.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.A01;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.A02;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer num = this.A00;
        return iHashCode2 + A00(num).hashCode() + num.intValue();
    }

    public String toString() {
        String str = this.A01;
        String strA00 = AbstractC56223RyW.A00(0);
        String str2 = this.A02;
        Integer num = this.A00;
        return AbstractC10760Rg.A14("TranslatedMessageState(id=", str, strA00, str2, ", toggleState=", num != null ? A00(num) : StrictModeDI.empty, ')');
    }
}
