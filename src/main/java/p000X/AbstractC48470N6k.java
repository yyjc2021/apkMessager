package p000X;

import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.N6k, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48470N6k {
    public static NGR A00(String str) {
        ArrayList arrayListA0t;
        ArrayList arrayListA0t2;
        AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
        try {
            NGR ngr = new NGR();
            EnumC39391nP enumC39391nPA19 = abstractC78133k5A00.A19();
            EnumC39391nP enumC39391nP = EnumC39391nP.A06;
            if (enumC39391nPA19 != enumC39391nP) {
                abstractC78133k5A00.A2B();
                return null;
            }
            while (true) {
                EnumC39391nP enumC39391nPA22 = abstractC78133k5A00.A22();
                EnumC39391nP enumC39391nP2 = EnumC39391nP.A02;
                if (enumC39391nPA22 == enumC39391nP2) {
                    return ngr;
                }
                String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                if ("status".equals(strA0q)) {
                    ngr.A01 = AbstractC44812L6r.A13(abstractC78133k5A00);
                } else {
                    HashMap map = null;
                    ArrayList arrayListA0t3 = null;
                    if ("identity_mapping".equals(strA0q)) {
                        EnumC39391nP enumC39391nPA192 = abstractC78133k5A00.A19();
                        EnumC39391nP enumC39391nP3 = EnumC39391nP.A05;
                        if (enumC39391nPA192 == enumC39391nP3) {
                            arrayListA0t3 = AnonymousClass001.A0t();
                            while (true) {
                                EnumC39391nP enumC39391nPA222 = abstractC78133k5A00.A22();
                                EnumC39391nP enumC39391nP4 = EnumC39391nP.A01;
                                if (enumC39391nPA222 == enumC39391nP4) {
                                    break;
                                }
                                try {
                                    NGJ ngj = new NGJ();
                                    if (abstractC78133k5A00.A19() != enumC39391nP) {
                                        abstractC78133k5A00.A2B();
                                    } else {
                                        while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                            String strA0q2 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                            if ("source_identity_id".equals(strA0q2)) {
                                                ngj.A00 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                            } else if ("destination_identities".equals(strA0q2)) {
                                                if (abstractC78133k5A00.A19() == enumC39391nP3) {
                                                    arrayListA0t = AnonymousClass001.A0t();
                                                    while (abstractC78133k5A00.A22() != enumC39391nP4) {
                                                        try {
                                                            NGQ ngq = new NGQ();
                                                            if (abstractC78133k5A00.A19() != enumC39391nP) {
                                                                abstractC78133k5A00.A2B();
                                                            } else {
                                                                while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                                                    String strA0q3 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                                                    if ("identity_id".equals(strA0q3)) {
                                                                        ngq.A00 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                                                    } else if ("identity_type".equals(strA0q3)) {
                                                                        ngq.A01 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                                                    } else if ("obfuscated_identity_id".equals(strA0q3)) {
                                                                        ngq.A02 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                                                    } else if ("surface_to_xpost_eligibilities".equals(strA0q3)) {
                                                                        if (abstractC78133k5A00.A19() == enumC39391nP3) {
                                                                            arrayListA0t2 = AnonymousClass001.A0t();
                                                                            while (abstractC78133k5A00.A22() != enumC39391nP4) {
                                                                                try {
                                                                                    N34 n34 = new N34();
                                                                                    if (abstractC78133k5A00.A19() != enumC39391nP) {
                                                                                        abstractC78133k5A00.A2B();
                                                                                    } else {
                                                                                        while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                                                                            String strA0q4 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                                                                            if ("surface".equals(strA0q4)) {
                                                                                                n34.A01 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                                                                            } else if ("is_eligible".equals(strA0q4)) {
                                                                                                n34.A02 = abstractC78133k5A00.A1S();
                                                                                            } else if ("ineligible_reason".equals(strA0q4)) {
                                                                                                n34.A00 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                                                                            }
                                                                                            abstractC78133k5A00.A2B();
                                                                                        }
                                                                                        arrayListA0t2.add(n34);
                                                                                    }
                                                                                } catch (Exception e) {
                                                                                    throw AbstractC871143l.A01(e);
                                                                                }
                                                                            }
                                                                        } else {
                                                                            arrayListA0t2 = null;
                                                                        }
                                                                        C24750yX.A0G(arrayListA0t2, 0);
                                                                        ngq.A03 = arrayListA0t2;
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                    abstractC78133k5A00.A2B();
                                                                }
                                                                arrayListA0t.add(ngq);
                                                            }
                                                        } catch (Exception e2) {
                                                            throw AbstractC871143l.A01(e2);
                                                        }
                                                    }
                                                } else {
                                                    arrayListA0t = null;
                                                }
                                                C24750yX.A0G(arrayListA0t, 0);
                                                ngj.A01 = arrayListA0t;
                                            } else {
                                                continue;
                                            }
                                            abstractC78133k5A00.A2B();
                                        }
                                        arrayListA0t3.add(ngj);
                                    }
                                } catch (Exception e3) {
                                    throw AbstractC871143l.A01(e3);
                                }
                            }
                        }
                        C24750yX.A0G(arrayListA0t3, 0);
                        ngr.A03 = arrayListA0t3;
                    } else if ("custom_data".equals(strA0q)) {
                        if (abstractC78133k5A00.A19() == enumC39391nP) {
                            HashMap mapA0w = AnonymousClass001.A0w();
                            while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                String strA24 = abstractC78133k5A00.A24();
                                abstractC78133k5A00.A22();
                                if (abstractC78133k5A00.A19() == EnumC39391nP.A09) {
                                    mapA0w.put(strA24, null);
                                } else {
                                    String strA02 = AbstractC871143l.A02(abstractC78133k5A00);
                                    if (strA02 != null) {
                                        mapA0w.put(strA24, strA02);
                                    }
                                }
                            }
                            map = mapA0w;
                        }
                        C24750yX.A0G(map, 0);
                        ngr.A02 = map;
                    } else if ("last_update_time_ms".equals(strA0q)) {
                        ngr.A00 = abstractC78133k5A00.A16();
                    }
                }
                abstractC78133k5A00.A2B();
            }
        } catch (Exception e4) {
            throw AbstractC871143l.A01(e4);
        }
    }

    public static String A01(NGR ngr) {
        StringWriter stringWriter = new StringWriter();
        C4MK c4mkA04 = AbstractC47544MkA.A00.A04(stringWriter);
        c4mkA04.A0m();
        String str = ngr.A01;
        c4mkA04.A16("status");
        c4mkA04.A1A(str);
        c4mkA04.A16("identity_mapping");
        c4mkA04.A0l();
        for (NGJ ngj : ngr.A03) {
            if (ngj != null) {
                c4mkA04.A0m();
                String str2 = ngj.A00;
                c4mkA04.A16("source_identity_id");
                c4mkA04.A1A(str2);
                c4mkA04.A16("destination_identities");
                c4mkA04.A0l();
                for (NGQ ngq : ngj.A01) {
                    if (ngq != null) {
                        c4mkA04.A0m();
                        String str3 = ngq.A00;
                        c4mkA04.A16("identity_id");
                        c4mkA04.A1A(str3);
                        String str4 = ngq.A01;
                        c4mkA04.A16("identity_type");
                        c4mkA04.A1A(str4);
                        String str5 = ngq.A02;
                        c4mkA04.A16("obfuscated_identity_id");
                        c4mkA04.A1A(str5);
                        c4mkA04.A16("surface_to_xpost_eligibilities");
                        c4mkA04.A0l();
                        for (N34 n34 : ngq.A03) {
                            if (n34 != null) {
                                c4mkA04.A0m();
                                String str6 = n34.A01;
                                c4mkA04.A16("surface");
                                c4mkA04.A1A(str6);
                                boolean z = n34.A02;
                                c4mkA04.A16("is_eligible");
                                c4mkA04.A1D(z);
                                String str7 = n34.A00;
                                c4mkA04.A16("ineligible_reason");
                                c4mkA04.A1A(str7);
                                c4mkA04.A0j();
                            }
                        }
                        c4mkA04.A0i();
                        c4mkA04.A0j();
                    }
                }
                c4mkA04.A0i();
                c4mkA04.A0j();
            }
        }
        c4mkA04.A0i();
        c4mkA04.A16("custom_data");
        c4mkA04.A0m();
        Iterator itA10 = AnonymousClass001.A10(ngr.A02);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            C24750yX.A0G(entryA13, 1);
            c4mkA04.A16(String.valueOf(entryA13.getKey()));
            if (entryA13.getValue() == null) {
                c4mkA04.A0k();
            } else {
                c4mkA04.A1A(AnonymousClass001.A0i(entryA13));
            }
        }
        c4mkA04.A0j();
        ECK.A1X(c4mkA04, "last_update_time_ms", ngr.A00);
        c4mkA04.close();
        return stringWriter.toString();
    }
}
