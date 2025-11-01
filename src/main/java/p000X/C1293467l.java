package p000X;

import java.util.List;

/* renamed from: X.67l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1293467l implements InterfaceC163167k0 {
    public static final C1293467l A00 = new C1293467l();
    public static final C03L A02 = new C03L("\u1f3b5 (.*)\\n(.*)");
    public static final C03L A01 = new C03L("\u1f3b5 (.*)\\n(.*)\\n(.*)");

    @Override // p000X.InterfaceC163167k0
    public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
        String strBA4;
        C24750yX.A0G(interfaceC165077nI, 1);
        Integer numBAA = interfaceC165077nI.BAA(i);
        if (numBAA != null && numBAA.intValue() == 7 && interfaceC165077nI.BA4(i) != null && (strBA4 = interfaceC165077nI.BA4(i)) != null && strBA4.length() != 0) {
            C07980Dd c07980DdA05 = A01.A05(strBA4);
            if (C09O.A00(c07980DdA05) > 0 && ((C10610Qo) C09O.A01(c07980DdA05)).A01().size() == 4) {
                List listA01 = ((C10610Qo) C09O.A01(c07980DdA05)).A01();
                String strA0w = C18N.A0w(listA01, 1);
                String strA0w2 = C18N.A0w(listA01, 2);
                String strA0w3 = C18N.A0w(listA01, 3);
                C198029Wv c198029Wv = new C198029Wv();
                c198029Wv.A00 = C5W3.A0F;
                String strA0Z = AbstractC10760Rg.A0Z("\u1f3b5 ", strA0w);
                C24750yX.A0G(strA0Z, 0);
                c198029Wv.A01 = strA0Z;
                c198029Wv.A02 = strA0w2;
                c198029Wv.A03 = strA0w3;
                return c198029Wv;
            }
            C07980Dd c07980DdA052 = A02.A05(strBA4);
            if (C09O.A00(c07980DdA052) > 0 && ((C10610Qo) C09O.A01(c07980DdA052)).A01().size() == 3) {
                List listA012 = ((C10610Qo) C09O.A01(c07980DdA052)).A01();
                String strA0w4 = C18N.A0w(listA012, 1);
                String strA0w5 = C18N.A0w(listA012, 2);
                C198029Wv c198029Wv2 = new C198029Wv();
                c198029Wv2.A00 = C5W3.A0F;
                String strA0Z2 = AbstractC10760Rg.A0Z("\u1f3b5 ", strA0w4);
                C24750yX.A0G(strA0Z2, 0);
                c198029Wv2.A01 = strA0Z2;
                c198029Wv2.A02 = strA0w5;
                return c198029Wv2;
            }
        }
        return null;
    }
}
