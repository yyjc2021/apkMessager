package p000X;

import android.content.res.Resources;
import java.util.Collection;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class TSW {
    /* JADX WARN: Removed duplicated region for block: B:137:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(Resources resources, C58572TUr c58572TUr) throws Resources.NotFoundException {
        Collection collection;
        CharSequence charSequence;
        int iA0A;
        int i;
        C59567Tsa c59567Tsa = c58572TUr.A05;
        Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A0V);
        EnumC56737STu enumC56737STu = (EnumC56737STu) AbstractC58467THl.A01(c59567Tsa, T9h.A0a);
        TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
        if (enumC56737STu != null) {
            int iOrdinal = enumC56737STu.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        throw C18N.A16();
                    }
                    if (objA01 == null) {
                        i = 2132023836;
                        objA01 = resources.getString(i);
                    }
                } else if (tgg != null && tgg.A00 == 2 && objA01 == null) {
                    i = 2132033411;
                    objA01 = resources.getString(i);
                }
            } else if (tgg != null && tgg.A00 == 2 && objA01 == null) {
                i = 2132033412;
                objA01 = resources.getString(i);
            }
        }
        Boolean bool = (Boolean) AbstractC58467THl.A01(c59567Tsa, T9h.A0T);
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if ((tgg == null || tgg.A00 != 4) && objA01 == null) {
                objA01 = resources.getString(zBooleanValue ? 2132032795 : 2132029188);
            }
        }
        C58444TGd c58444TGd = (C58444TGd) AbstractC58467THl.A01(c59567Tsa, T9h.A0Q);
        if (c58444TGd != null) {
            if (c58444TGd != C58444TGd.A02) {
                if (objA01 == null) {
                    float f = c58444TGd.A01.A00 - 0.0f;
                    if (f != 0.0f) {
                        float f2 = (c58444TGd.A00 - 0.0f) / f;
                        if (f2 < 0.0f) {
                            iA0A = 0;
                            objA01 = resources.getString(2132033921, AnonymousClass001.A1Z(iA0A));
                        } else if (f2 > 1.0f) {
                            iA0A = 100;
                            objA01 = resources.getString(2132033921, AnonymousClass001.A1Z(iA0A));
                        } else {
                            if (f2 != 0.0f) {
                                if (f2 != 1.0f) {
                                    iA0A = AbstractC36435HSq.A0A(f2, 100.0f);
                                    if (iA0A < 1) {
                                        iA0A = 1;
                                    } else if (iA0A > 99) {
                                        iA0A = 99;
                                    }
                                }
                            }
                            objA01 = resources.getString(2132033921, AnonymousClass001.A1Z(iA0A));
                        }
                    }
                }
            } else if (objA01 == null) {
                objA01 = resources.getString(2132023791);
            }
        }
        TS6 ts6 = T9h.A06;
        if (C59567Tsa.A00(c59567Tsa, ts6)) {
            C59567Tsa c59567TsaA08 = new C58572TUr(c58572TUr.A03, c58572TUr.A04, c59567Tsa, true).A08();
            Collection collection2 = (Collection) AbstractC58467THl.A01(c59567TsaA08, T9h.A03);
            objA01 = ((collection2 == null || collection2.isEmpty()) && ((collection = (Collection) AbstractC58467THl.A01(c59567TsaA08, T9h.A0X)) == null || collection.isEmpty()) && ((charSequence = (CharSequence) AbstractC58467THl.A01(c59567TsaA08, ts6)) == null || charSequence.length() == 0)) ? resources.getString(2132033410) : null;
        }
        return (String) objA01;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A01(Resources resources, C58572TUr c58572TUr) {
        boolean z;
        C59567Tsa c59567Tsa = c58572TUr.A05;
        List list = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A03);
        if ((list != null ? AbstractC12100Xa.A0V(list) : null) == null) {
            Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A06);
            List list2 = (List) AbstractC58467THl.A01(c59567Tsa, T9h.A0X);
            Object objA0V = list2 != null ? AbstractC12100Xa.A0V(list2) : null;
            if (objA01 == null && objA0V == null && A00(resources, c58572TUr) == null) {
                z = false;
                if (A03(c58572TUr)) {
                }
            } else {
                z = true;
            }
        }
        if (TUF.A02(c58572TUr)) {
            return false;
        }
        return c59567Tsa.A01 || (c58572TUr.A0B() && z);
    }

    public static final boolean A02(C58572TUr c58572TUr) {
        return !C59567Tsa.A00(c58572TUr.A08(), T9h.A05);
    }

    public static final boolean A03(C58572TUr c58572TUr) {
        C59567Tsa c59567Tsa = c58572TUr.A05;
        Object objA01 = AbstractC58467THl.A01(c59567Tsa, T9h.A0a);
        TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
        boolean zA1S = AnonymousClass001.A1S(objA01);
        if (AbstractC58467THl.A01(c59567Tsa, T9h.A0T) == null || (tgg != null && tgg.A00 == 4)) {
            return zA1S;
        }
        return true;
    }
}
