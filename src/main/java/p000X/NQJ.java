package p000X;

import android.view.autofill.AutofillValue;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public abstract class NQJ {
    public static final MHW A00(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        C24750yX.A0I(c48213Mw2, c99424kh);
        if (AbstractC44814L6t.A1V(A05(c48213Mw2), NMz.A0G)) {
            return AbstractC44814L6t.A1V(A05(c48213Mw2), AbstractC44811L6q.A1V(c99424kh) ? NMz.A05 : NMz.A0B) ? MHW.A04 : MHW.A05;
        }
        return MHW.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A01(C48213Mw2 c48213Mw2, C99424kh c99424kh, Integer num) {
        EnumC99524kr enumC99524kr;
        AbstractC93764aE.A13(c48213Mw2, c99424kh, num);
        String strA02 = A02(c48213Mw2, num);
        if (strA02 == null) {
            return null;
        }
        if (A0J(strA02)) {
            enumC99524kr = EnumC99524kr.A06;
        } else if (A0H(c48213Mw2, num)) {
            C28471Ev c28471Ev = AbstractC99644l3.A06;
            InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
            enumC99524kr = (interfaceC90164Io.Ac6(c28471Ev) && interfaceC90164Io.Ac6(AbstractC99644l3.A07)) ? EnumC99524kr.A02 : EnumC99524kr.A03;
        }
        return enumC99524kr.value;
    }

    public static final String A02(C48213Mw2 c48213Mw2, Integer num) {
        boolean zA0Q = C24750yX.A0Q(0, c48213Mw2, num);
        int iIntValue = num.intValue();
        if (iIntValue == zA0Q) {
            return c48213Mw2.A04.A04;
        }
        if (iIntValue == 0) {
            return c48213Mw2.A04.A03;
        }
        throw C18N.A16();
    }

    public static final String A03(C48213Mw2 c48213Mw2, Integer num) {
        C24750yX.A0I(c48213Mw2, num);
        return String.valueOf(c48213Mw2.A04.A0F.contains(Mb8.A00(num)));
    }

    public static final String A04(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        return ((C24750yX.A0W("shipping", 1, str) || C24750yX.A0W("billing", 1, str)) && (str2 = (String) AbstractC12100Xa.A0a(C18O.A0w(str, " ", 0), 1)) != null) ? str2 : str;
    }

    public static Set A05(C48213Mw2 c48213Mw2) {
        Set setA07 = A07(c48213Mw2);
        return setA07 == null ? c48213Mw2.A04.A0A : setA07;
    }

    public static final Set A06(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        Set set = c48213Mw2.A04.A0D;
        if (set == null) {
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((BRZ) it.next()).A01);
        }
        return AbstractC12100Xa.A0x(arrayListA1R);
    }

    public static final Set A07(C48213Mw2 c48213Mw2) {
        C24750yX.A0G(c48213Mw2, 0);
        Set set = c48213Mw2.A04.A0E;
        if (set == null) {
            return null;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((BRZ) it.next()).A01);
        }
        return AbstractC12100Xa.A0x(arrayListA1R);
    }

    public static final Set A08(C48213Mw2 c48213Mw2) {
        C46103LqF c46103LqF = c48213Mw2.A04;
        Set set = c46103LqF.A0J;
        if (set == null) {
            return c46103LqF.A0G;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((BRZ) it.next()).A01);
        }
        return AbstractC12100Xa.A0x(arrayListA1R);
    }

    public static final Set A09(C48213Mw2 c48213Mw2) {
        C46103LqF c46103LqF = c48213Mw2.A04;
        Set set = c46103LqF.A0I;
        if (set == null) {
            return c46103LqF.A0H;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(set);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((BRZ) it.next()).A01);
        }
        return AbstractC12100Xa.A0x(arrayListA1R);
    }

    public static final Set A0A(C48213Mw2 c48213Mw2, BTP btp) {
        C24750yX.A0G(c48213Mw2, 0);
        C24750yX.A0G(btp, 1);
        int iA01 = AnonymousClass001.A01(btp.A00);
        if (iA01 == 1) {
            Set setA07 = A07(c48213Mw2);
            return setA07 == null ? c48213Mw2.A04.A0A : setA07;
        }
        if (iA01 != 0) {
            throw C18N.A16();
        }
        if (((EnumC46581MGk) btp.A01).ordinal() == 4) {
            return c48213Mw2.A04.A0C;
        }
        Set setA06 = A06(c48213Mw2);
        return setA06 == null ? c48213Mw2.A04.A0B : setA06;
    }

    public static final Set A0B(C48213Mw2 c48213Mw2, Integer num) {
        boolean zA0Q = C24750yX.A0Q(0, c48213Mw2, num);
        int iIntValue = num.intValue();
        if (iIntValue == zA0Q) {
            return A08(c48213Mw2);
        }
        if (iIntValue == 0) {
            return A09(c48213Mw2);
        }
        throw C18N.A16();
    }

    public static final Set A0C(C48213Mw2 c48213Mw2, Integer num, String str) {
        C24750yX.A0G(c48213Mw2, 0);
        Set setA09 = num.intValue() != AbstractC22357AkI.A1Z(num) ? A09(c48213Mw2) : A08(c48213Mw2);
        if (setA09 == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : setA09) {
            if (AbstractC18130li.A0V((String) obj, str, false)) {
                arrayListA0t.add(obj);
            }
        }
        return AbstractC12100Xa.A0x(arrayListA0t);
    }

    public static final boolean A0D(C48213Mw2 c48213Mw2) {
        AutofillValue autofillValue;
        AutofillValue autofillValue2;
        CharSequence textValue;
        C24750yX.A0G(c48213Mw2, 0);
        LJ5 lj5 = c48213Mw2.A04.A01;
        return (lj5 == null || (autofillValue = lj5.A04) == null || !autofillValue.isText() || (autofillValue2 = lj5.A04) == null || (textValue = autofillValue2.getTextValue()) == null || textValue.length() != 0) ? false : true;
    }

    public static final boolean A0E(C48213Mw2 c48213Mw2, C99424kh c99424kh, Integer num) {
        AbstractC93754aD.A1K(c99424kh, num);
        String strA02 = A02(c48213Mw2, num);
        if (strA02 == null || A0J(strA02)) {
            return false;
        }
        return (AbstractC44811L6q.A1V(c99424kh) ? NMz.A0A : NMz.A06).contains(strA02);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0073 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0F(C48213Mw2 c48213Mw2, BSQ bsq) {
        boolean zA0A;
        Integer num;
        CardDetails cardDetailsA00 = NQ7.A00(null, bsq);
        C24750yX.A0G(cardDetailsA00, 1);
        Set setA05 = A05(c48213Mw2);
        if (!setA05.isEmpty()) {
            Iterator it = setA05.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                switch (strA0h.hashCode()) {
                    case -1856205482:
                        if (strA0h.equals("cc-number")) {
                            zA0A = NQ7.A06(cardDetailsA00);
                            if (zA0A) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    case -1502393158:
                        if (strA0h.equals("cc-exp-year") && ((num = cardDetailsA00.A05) == null || num.intValue() < 2000)) {
                            break;
                        }
                        break;
                    case -1367813370:
                        if (strA0h.equals("cc-csc")) {
                            zA0A = NQ7.A08(cardDetailsA00);
                            if (zA0A) {
                            }
                        } else {
                            continue;
                        }
                        break;
                    case -1367811280:
                        if (strA0h.equals("cc-exp")) {
                            zA0A = NQ7.A09(cardDetailsA00);
                            if (zA0A) {
                            }
                        } else {
                            continue;
                        }
                        break;
                    case 659680675:
                        if (strA0h.equals("cc-exp-month")) {
                            zA0A = NQ7.A0A(cardDetailsA00);
                            if (zA0A) {
                            }
                        } else {
                            continue;
                        }
                        break;
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean A0G(C48213Mw2 c48213Mw2, Integer num) {
        boolean zA0U = C24750yX.A0U(c48213Mw2, num);
        String strA02 = A02(c48213Mw2, num);
        return strA02 != null ? AbstractC18130li.A0V(strA02, "email", zA0U) : zA0U;
    }

    public static final boolean A0H(C48213Mw2 c48213Mw2, Integer num) {
        boolean zA0Q = C24750yX.A0Q(0, c48213Mw2, num);
        String strA02 = A02(c48213Mw2, num);
        if (strA02 == null || C24750yX.A0W("billing", zA0Q ? 1 : 0, strA02) != zA0Q) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A0I(LJ5 lj5) {
        List listUnmodifiableList;
        if (lj5 != null && (listUnmodifiableList = Collections.unmodifiableList(lj5.A0A)) != null && (!(listUnmodifiableList instanceof Collection) || !listUnmodifiableList.isEmpty())) {
            Iterator it = listUnmodifiableList.iterator();
            while (it.hasNext()) {
                if (((LJ5) it.next()).A07) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean A0J(String str) {
        Integer[] numArrA00 = C0RG.A00(10);
        ArrayList arrayListA0u = AnonymousClass001.A0u(numArrA00.length);
        for (Integer num : numArrA00) {
            arrayListA0u.add(Mb8.A00(num));
        }
        if (!(arrayListA0u instanceof Collection) || !arrayListA0u.isEmpty()) {
            Iterator it = arrayListA0u.iterator();
            while (it.hasNext()) {
                if (C24750yX.areEqual(it.next(), str)) {
                    return true;
                }
            }
        }
        return false;
    }
}
