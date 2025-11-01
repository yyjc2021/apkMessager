package p000X;

import com.facebook.graphservice.tree.TreeJNI;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JGX {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C40355JAy A00(L2E l2e, String str, InterfaceC60216UDy interfaceC60216UDy, boolean z) {
        J9J j9j;
        Object obj;
        C24750yX.A0G(l2e, 0);
        HT4 ht4 = (HT4) l2e;
        Object obj2 = (L29) ht4.A0L(1028554796, IA4.class, -69853473);
        if (obj2 != null) {
            HT4 ht42 = (HT4) obj2;
            String strA13 = AbstractC36437HSs.A13(ht42, -147132913);
            String strValueOf = String.valueOf(ht42.A0l());
            String strA0t = ht42.A0t(178029014);
            String strA0t2 = ht42.A0t(715085077);
            boolean booleanValue = ht42.getBooleanValue(1565553213);
            C18P.A1I(strA13, strValueOf);
            JAR jar = new JAR();
            jar.A03 = strA13;
            jar.A00 = strValueOf;
            jar.A02 = strA0t;
            jar.A01 = strA0t2;
            jar.A04 = booleanValue;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Object obj3 = (L2C) ht4.A0L(1842358085, IA7.class, 481952892);
            if (obj3 != null) {
                Object obj4 = (L2A) ht4.A0L(-28707597, IA5.class, -2037261546);
                if (obj4 != null) {
                    HT4 ht43 = (HT4) obj4;
                    String strA0t3 = ht43.A0t(-1383249261);
                    String strA0t4 = ht43.A0t(-1562235024);
                    j9j = new J9J();
                    j9j.A00 = strA0t3;
                    j9j.A01 = strA0t4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    j9j = null;
                }
                String strValueOf2 = String.valueOf(ht4.A0m());
                String strA132 = AbstractC36437HSs.A13(ht4, -569053965);
                HT4 ht44 = (HT4) obj3;
                String strValueOf3 = String.valueOf(ht44.A0m());
                boolean booleanValue2 = ht4.getBooleanValue(-2110720093);
                int intValue = ((TreeJNI) ((L2L) AbstractC165607oQ.A0H(ht4, IAG.class, -17384482, -1885287038))).getIntValue(-1559058670);
                boolean booleanValue3 = ht4.getBooleanValue(1565553213);
                String strValueOf4 = String.valueOf(ht44.A0l());
                String strA0t5 = ht44.A0t(-174080651);
                Object obj5 = (L2B) ht44.A0L(2042251018, IA6.class, 1288916267);
                String strA0n = obj5 != null ? ((HT4) obj5).A0n() : null;
                String strA0t6 = ht44.A0t(678104022);
                String strA0t7 = ht44.A0t(-1496004181);
                String strA0t8 = ht44.A0t(-1548283250);
                boolean zA1W = C18O.A1W(ht44.A0h(EnumC25986CMg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -306608466), EnumC25986CMg.IS_PARODY_AND_ACKNOWLEDGED);
                boolean booleanValue4 = ht44.getBooleanValue(653556175);
                String strA0t9 = (!z || (obj = (L2D) ht4.A0L(1192033423, IA8.class, 134381563)) == null) ? null : ((HT4) obj).A0t(780383407);
                boolean zA1W2 = C18O.A1W(ht44.A0h(EnumC40001IyQ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1826673693), EnumC40001IyQ.YES);
                String strA0t10 = ht44.A0t(-1023357479);
                if (strA0t10 == null) {
                    strA0t10 = ht44.A0t(1956821056);
                }
                C18Q.A0W(strValueOf2, strA132, strValueOf3);
                C24750yX.A0G(strValueOf4, 8);
                C40355JAy c40355JAy = new C40355JAy();
                c40355JAy.A07 = strValueOf2;
                c40355JAy.A06 = strA132;
                c40355JAy.A0B = strValueOf3;
                c40355JAy.A0H = booleanValue2;
                c40355JAy.A00 = intValue;
                c40355JAy.A0K = booleanValue3;
                c40355JAy.A02 = jar;
                c40355JAy.A09 = strValueOf4;
                c40355JAy.A0A = strA0t5;
                c40355JAy.A05 = strA0n;
                c40355JAy.A03 = strA0t6;
                c40355JAy.A04 = strA0t7;
                c40355JAy.A0C = strA0t8;
                c40355JAy.A0I = zA1W;
                c40355JAy.A0G = booleanValue4;
                c40355JAy.A01 = j9j;
                c40355JAy.A0E = strA0t9;
                c40355JAy.A08 = str;
                c40355JAy.A0F = interfaceC60216UDy;
                c40355JAy.A0D = strA0t10;
                c40355JAy.A0J = zA1W2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40355JAy;
            }
        }
        return null;
    }
}
