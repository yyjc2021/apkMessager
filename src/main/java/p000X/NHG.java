package p000X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes9.dex */
public abstract class NHG {
    /* JADX WARN: Removed duplicated region for block: B:74:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BTN A00(EnumC99524kr enumC99524kr, NG9 ng9, Map map, boolean z) {
        Integer num;
        BTN btn;
        Integer num2;
        C24750yX.A0G(map, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        EnumC46576MGd enumC46576MGd = c48213Mw2.A03.A01;
        if (enumC46576MGd == EnumC46576MGd.A05 || enumC46576MGd == EnumC46576MGd.A07 || enumC46576MGd == EnumC46576MGd.A06) {
            num = C0RG.A0N;
        } else {
            C99424kh c99424kh = ng9.A0D;
            if (AbstractC47061Mbf.A00(c48213Mw2, c99424kh)) {
                String str = c48213Mw2.A0O.A01;
                if (str == null) {
                    num = C0RG.A0j;
                } else {
                    String strA03 = NQ1.A03(str);
                    if (strA03 == null) {
                        num = C0RG.A0Y;
                    } else if (map.containsKey(strA03)) {
                        if (C18O.A1Y(map.get(strA03), true)) {
                            if (!AbstractC44813L6s.A1D(c99424kh) && z) {
                                num2 = C0RG.A0C;
                            }
                            btn = new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 2, true);
                            if (enumC99524kr == EnumC99524kr.A03) {
                            }
                        } else {
                            num2 = C0RG.A01;
                        }
                        btn = new BTN(2, (Object) num2, false);
                        if (enumC99524kr == EnumC99524kr.A03) {
                        }
                    } else {
                        btn = new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 2, true);
                        if (enumC99524kr == EnumC99524kr.A03) {
                            return btn;
                        }
                        C48213Mw2 c48213Mw22 = ng9.A07;
                        num = C0RG.A00;
                        if (NNm.A03(c48213Mw22, new BTK(enumC99524kr, num, num)) || btn.A01) {
                            return btn;
                        }
                        if (c48213Mw22.A03.A00 < 2) {
                            return new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 2, true);
                        }
                    }
                }
            } else {
                num = C0RG.A0D;
            }
        }
        return new BTN(2, (Object) num, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Integer A01(NG9 ng9, BTP btp) {
        boolean z;
        MZY mzy;
        String strA0c;
        String strA03;
        List listA0y;
        C24750yX.A0G(btp, 1);
        if (!NNm.A02(ng9.A07)) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            C24750yX.A0G(c48213Mw2, 0);
            if (!C24750yX.areEqual(NQJ.A0A(c48213Mw2, btp), C18N.A13("email")) || !AbstractC48415N4c.A01(ng9.A0D)) {
                C48213Mw2 c48213Mw22 = ng9.A07;
                Integer num = (Integer) btp.A00;
                if (!NQJ.A0G(c48213Mw22, num) || !AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0O)) {
                    if (AbstractC44811L6q.A1V(ng9.A0D)) {
                        C48213Mw2 c48213Mw23 = ng9.A07;
                        if (!NQJ.A0H(c48213Mw23, num) || c48213Mw23.A08.A06) {
                            C48213Mw2 c48213Mw24 = ng9.A07;
                            Integer num2 = C0RG.A00;
                            BTK btk = new BTK(EnumC99524kr.A03, num2, num2);
                            C24750yX.A0G(c48213Mw24, 0);
                            String str = c48213Mw24.A0O.A01;
                            if ((str == null || (strA03 = NQ1.A03(str)) == null || (listA0y = AbstractC44810L6p.A0y(strA03, (Map) c48213Mw24.A0H.A00)) == null || !listA0y.contains(new BTS(btk, C0RG.A0C)) || !AbstractC44813L6s.A1D(ng9.A0D)) && !AbstractC48726NNo.A04(ng9)) {
                                C99424kh c99424kh = ng9.A0D;
                                C48213Mw2 c48213Mw25 = ng9.A07;
                                boolean zA02 = NHH.A02(c48213Mw25, c99424kh);
                                Map map = c48213Mw25.A04.A08;
                                if (map == null || (strA0c = AnonymousClass001.A0c("selectedFieldValue", map)) == null) {
                                    z = true;
                                    mzy = ng9.A0B;
                                    if (mzy == null) {
                                        boolean z2 = mzy.A04;
                                        if (zA02 || !z || !z2 || !C18N.A1X(c99424kh.A00, 36311728010104649L)) {
                                            return num2;
                                        }
                                    }
                                } else {
                                    z = false;
                                    if (strA0c.length() == 0) {
                                    }
                                    mzy = ng9.A0B;
                                    if (mzy == null) {
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return C0RG.A01;
    }

    public static final boolean A02(NG9 ng9) {
        MZY mzy;
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        return c48213Mw2.A0A.A05 == C0RG.A01 && NQJ.A0J(c48213Mw2.A04.A04) && (mzy = ng9.A0B) != null && mzy.A04;
    }
}
