package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DAN {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C26932Clv A05;
    public C26932Clv A06;
    public C26932Clv A07;
    public C26932Clv A08;
    public C26932Clv A09;
    public C26932Clv A0A;
    public C26932Clv A0B;
    public C26932Clv A0C;
    public C26932Clv A0D;
    public C26932Clv A0E;
    public C26932Clv A0F;
    public C26932Clv A0G;
    public C26932Clv A0H;
    public C26932Clv A0I;
    public C26932Clv A0J;
    public C26932Clv A0K;
    public C26932Clv A0L;
    public InterfaceC162497ip A0M;
    public String A0N;
    public String A0O;
    public List A0P;
    public Map A0Q;

    public static final ImmutableList A00(FbUserSession fbUserSession, C41681s6 c41681s6, DAN dan, MigColorScheme migColorScheme) {
        CharSequence charSequence;
        DBB dbb = new DBB(c41681s6, (C27464CvY) C273418w.A0D(dan.A03), migColorScheme);
        if (C18N.A1X(C273418w.A09(dan.A04), 36324428207969839L)) {
            List listALS = dan.A0G.A00.A00.ALS(C2TA.A01);
            C24750yX.A0F(listALS);
            if (!listALS.isEmpty() && listALS.size() == 1) {
                C27602CyP c27602CyP = (C27602CyP) listALS.iterator().next();
                CharSequence charSequence2 = c27602CyP.A04;
                C24750yX.A0C(charSequence2);
                CharSequence charSequence3 = c27602CyP.A03;
                CY7 cy7 = c27602CyP.A01;
                Integer numValueOf = null;
                if (cy7 != null) {
                    numValueOf = Integer.valueOf(cy7.A00);
                    charSequence = cy7.A01;
                } else {
                    charSequence = null;
                }
                C22549AnT c22549AnT = new C22549AnT(26, fbUserSession, c27602CyP, dan);
                C1089159m c1089159m = new C1089159m();
                c1089159m.A00 = migColorScheme;
                c1089159m.A03 = charSequence2;
                c1089159m.A02 = charSequence3;
                c1089159m.A01 = charSequence;
                c1089159m.A04 = numValueOf;
                c1089159m.A05 = c22549AnT;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DBB.A08(dbb, c1089159m);
                ((C34185GBj) C273418w.A0D(dan.A02)).A01(fbUserSession, 1L, c27602CyP.A05, dan.A0O);
            }
        }
        LinkedHashMap linkedHashMapA01 = dan.A01(fbUserSession, dan.A0I);
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA01)) {
            dan.A03(c41681s6, dbb, 2132030886, dan.A0N, linkedHashMapA01);
            dan.A02(fbUserSession, dbb, linkedHashMapA01);
            dan.A04(dbb, dan.A0N);
        }
        LinkedHashMap linkedHashMapA012 = dan.A01(fbUserSession, dan.A0J);
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA012)) {
            dan.A03(c41681s6, dbb, 2132030892, dan.A0N, linkedHashMapA012);
            dan.A02(fbUserSession, dbb, linkedHashMapA012);
            dan.A04(dbb, dan.A0N);
        }
        LinkedHashMap linkedHashMapA013 = dan.A01(fbUserSession, dan.A0A);
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA013)) {
            dan.A03(c41681s6, dbb, 2132030694, dan.A0N, linkedHashMapA013);
            dan.A02(fbUserSession, dbb, linkedHashMapA013);
            dan.A04(dbb, dan.A0N);
        }
        LinkedHashMap linkedHashMapA014 = dan.A01(fbUserSession, dan.A0L);
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA014)) {
            dan.A03(c41681s6, dbb, 2132030902, dan.A0N, linkedHashMapA014);
            dan.A02(fbUserSession, dbb, linkedHashMapA014);
            dan.A04(dbb, dan.A0N);
        }
        LinkedHashMap linkedHashMapA015 = dan.A01(fbUserSession, dan.A0F);
        LinkedHashMap linkedHashMapA016 = dan.A01(fbUserSession, dan.A05);
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA015)) {
            dan.A03(c41681s6, dbb, 2132030870, dan.A0N, linkedHashMapA015);
            dan.A02(fbUserSession, dbb, linkedHashMapA015);
            if (!linkedHashMapA016.isEmpty()) {
                dan.A04(dbb, dan.A0N);
            }
        }
        if (D9O.A02(fbUserSession, dan.A0N, linkedHashMapA016)) {
            dan.A03(c41681s6, dbb, 2132030653, dan.A0N, linkedHashMapA016);
            dan.A02(fbUserSession, dbb, linkedHashMapA016);
        }
        return C1C4.A01(dbb.A03);
    }

    private final LinkedHashMap A01(FbUserSession fbUserSession, C26932Clv c26932Clv) {
        long jA07;
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        List<C27602CyP> listALS = c26932Clv.A00.A00.ALS(C2TA.A01);
        C24750yX.A0C(listALS);
        Map map = this.A0Q;
        for (C27602CyP c27602CyP : listALS) {
            String str = c27602CyP.A05;
            Number numberA0m = C18N.A0m(str, map);
            if (numberA0m != null) {
                jA07 = numberA0m.longValue();
            } else {
                jA07 = 1;
                if (!map.entrySet().isEmpty()) {
                    jA07 = 1 + AnonymousClass001.A07(((Map.Entry) AbstractC12100Xa.A0P(map.entrySet())).getValue());
                }
            }
            AnonymousClass001.A1B(str, jA07, map);
            C27858DAo c27858DAoA00 = C27858DAo.A00();
            CharSequence charSequence = c27602CyP.A04;
            C24750yX.A0C(charSequence);
            c27858DAoA00.A06 = charSequence;
            CharSequence charSequence2 = c27602CyP.A03;
            if (charSequence2 != null) {
                c27858DAoA00.A05 = charSequence2;
            }
            c27858DAoA00.A01 = c27602CyP.A00;
            if (D9O.A01(fbUserSession, this.A0N)) {
                c27858DAoA00.A00 = AbstractC27714D0z.A01("", AbstractC93754aD.A0O().A02(EnumC34141dR.A0J), AbstractC165627oS.A0o(this.A01).Abi(), AbstractC165627oS.A0o(this.A01).AYk());
            }
            c27858DAoA00.A06(new DRI(6, fbUserSession, map, this, c27602CyP));
            linkedHashMapA10.put(str, c27858DAoA00.A05());
        }
        return linkedHashMapA10;
    }

    private final void A02(FbUserSession fbUserSession, DBB dbb, Map map) {
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            String strA0j = AnonymousClass001.A0j(entryA13);
            InterfaceC163557ke interfaceC163557keA09 = dbb.A09((C27378Ctr) entryA13.getValue());
            if (!D9O.A00(fbUserSession, ((C27378Ctr) entryA13.getValue()).A07, this.A0N)) {
                InterfaceC162497ip interfaceC162497ip = this.A0M;
                C5EK c5ek = new C5EK();
                c5ek.A00 = interfaceC162497ip;
                c5ek.A01 = strA0j;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                DBB.A08(dbb, new AnonymousClass575(interfaceC163557keA09, c5ek));
            }
        }
    }

    private final void A03(C41681s6 c41681s6, DBB dbb, Integer num, String str, Map map) {
        String strA0P;
        C27378Ctr c27378Ctr;
        if (D9O.A01(this.A00, str)) {
            StringBuilder sb = num != null ? new StringBuilder(c41681s6.A0P(num.intValue())) : AnonymousClass001.A0k();
            Map.Entry entry = (Map.Entry) AbstractC12100Xa.A0O(map.entrySet());
            if (entry != null && (c27378Ctr = (C27378Ctr) entry.getValue()) != null) {
                for (SkO skO = c27378Ctr.A02; skO != null; skO = skO.A00) {
                    if (sb.length() > 0) {
                        sb.insert(0, " / ");
                    }
                    sb.insert(0, skO.A01);
                }
            }
            strA0P = sb.toString();
        } else if (num == null) {
            return;
        } else {
            strA0P = dbb.A01.A0P(num.intValue());
        }
        C24750yX.A0C(strA0P);
        EMK emk = (EMK) C273418w.A0D(dbb.A04.A00);
        emk.A04 = dbb.A02;
        emk.A07 = strA0P;
        emk.A00 = 2;
        DBB.A08(dbb, emk.A01());
    }

    private final void A04(DBB dbb, String str) {
        if (D9O.A01(this.A00, str)) {
            return;
        }
        dbb.A0B();
    }

    public final ImmutableList A05(FbUserSession fbUserSession, C41681s6 c41681s6, MigColorScheme migColorScheme) {
        DBB dbb = new DBB(c41681s6, (C27464CvY) C273418w.A0D(this.A03), migColorScheme);
        C273418w.A0G(this.A04);
        LinkedHashMap linkedHashMapA01 = A01(fbUserSession, C1XP.A01() ? this.A0C : this.A0B);
        if (D9O.A02(fbUserSession, this.A0N, linkedHashMapA01)) {
            A03(c41681s6, dbb, null, this.A0N, linkedHashMapA01);
        }
        A02(fbUserSession, dbb, linkedHashMapA01);
        LinkedHashMap linkedHashMapA012 = A01(fbUserSession, this.A0E);
        if (D9O.A02(fbUserSession, this.A0N, linkedHashMapA012)) {
            A04(dbb, this.A0N);
            A03(c41681s6, dbb, 2132030727, this.A0N, linkedHashMapA012);
            A02(fbUserSession, dbb, linkedHashMapA012);
        }
        return C1C4.A01(dbb.A03);
    }
}
