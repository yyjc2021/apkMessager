package p000X;

import com.facebook.user.model.WorkUserInfo;

/* loaded from: classes7.dex */
public abstract class ELB {
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final WorkUserInfo A00(HSL hsl) {
        String strA0l;
        String strA0t;
        HT4 ht4A0J;
        if (hsl == null) {
            return null;
        }
        Object objBOz = hsl.BOz();
        if (objBOz == null || (ht4A0J = C18N.A0J((HT4) objBOz, C58462jc.class, 1621168187, -470928685)) == null) {
            strA0l = null;
            if (objBOz == null) {
                strA0t = null;
            }
            Object objBOw = hsl.BOw();
            Enum enumA0g = objBOw != null ? ((HT4) objBOw).A0g(EnumC28091Ch.UNSET_OR_UNRECOGNIZED_ENUM_VALUE) : null;
            return new WorkUserInfo(null, strA0l, strA0t, C18O.A1W(enumA0g, EnumC28091Ch.FOREIGN), enumA0g == EnumC28091Ch.LIMITED);
        }
        strA0l = ht4A0J.A0l();
        strA0t = ((HT4) objBOz).A0t(1472962390);
        Object objBOw2 = hsl.BOw();
        if (objBOw2 != null) {
        }
        return new WorkUserInfo(null, strA0l, strA0t, C18O.A1W(enumA0g, EnumC28091Ch.FOREIGN), enumA0g == EnumC28091Ch.LIMITED);
    }
}
