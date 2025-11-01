package p000X;

import fxcache.model.FxCalAccountInternalOnlyDONOTUSE;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.IOException;
import java.io.StringWriter;
import java.util.ArrayList;

/* renamed from: X.N6j */
/* loaded from: classes9.dex */
public abstract class AbstractC48469N6j {
    public static FxCalAccountLinkageInfo A00(String str) throws IOException {
        ArrayList arrayListA0t;
        AbstractC78133k5 abstractC78133k5A00 = AbstractC871143l.A00(str);
        try {
            FxCalAccountLinkageInfo fxCalAccountLinkageInfo = new FxCalAccountLinkageInfo();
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
                    return fxCalAccountLinkageInfo;
                }
                String strA0q = AbstractC44810L6p.A0q(abstractC78133k5A00);
                if ("accounts".equals(strA0q)) {
                    if (abstractC78133k5A00.A19() == EnumC39391nP.A05) {
                        arrayListA0t = AnonymousClass001.A0t();
                        while (abstractC78133k5A00.A22() != EnumC39391nP.A01) {
                            try {
                                FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE = new FxCalAccountInternalOnlyDONOTUSE();
                                if (abstractC78133k5A00.A19() != enumC39391nP) {
                                    abstractC78133k5A00.A2B();
                                } else {
                                    while (abstractC78133k5A00.A22() != enumC39391nP2) {
                                        String strA0q2 = AbstractC44810L6p.A0q(abstractC78133k5A00);
                                        if ("account_id".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A00 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                        } else if ("instagram_id".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A02 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("account_type".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A01 = AbstractC44812L6r.A13(abstractC78133k5A00);
                                        } else if ("account_name".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A03 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("profile_picture_url".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A05 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("username".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A06 = AbstractC871143l.A02(abstractC78133k5A00);
                                        } else if ("obfuscated_id".equals(strA0q2)) {
                                            fxCalAccountInternalOnlyDONOTUSE.A04 = AbstractC871143l.A02(abstractC78133k5A00);
                                        }
                                        abstractC78133k5A00.A2B();
                                    }
                                    arrayListA0t.add(fxCalAccountInternalOnlyDONOTUSE);
                                }
                            } catch (Exception e) {
                                throw AbstractC871143l.A01(e);
                            }
                        }
                    } else {
                        arrayListA0t = null;
                    }
                    C24750yX.A0G(arrayListA0t, 0);
                    fxCalAccountLinkageInfo.A01 = arrayListA0t;
                } else if ("last_update_time_ms".equals(strA0q)) {
                    fxCalAccountLinkageInfo.A00 = abstractC78133k5A00.A16();
                } else if ("data_source".equals(strA0q)) {
                    String strA02 = AbstractC871143l.A02(abstractC78133k5A00);
                    if (strA02 == null) {
                        strA02 = "UNSET";
                    }
                    C2WR c2wrValueOf = C2WR.valueOf(strA02);
                    C24750yX.A0G(c2wrValueOf, 0);
                    fxCalAccountLinkageInfo.A02 = c2wrValueOf;
                }
                abstractC78133k5A00.A2B();
            }
        } catch (Exception e2) {
            throw AbstractC871143l.A01(e2);
        }
    }

    public static String A01(FxCalAccountLinkageInfo fxCalAccountLinkageInfo) {
        StringWriter stringWriter = new StringWriter();
        C4MK c4mkA04 = AbstractC47544MkA.A00.A04(stringWriter);
        c4mkA04.A0m();
        if (fxCalAccountLinkageInfo.A01 != null) {
            c4mkA04.A16("accounts");
            c4mkA04.A0l();
            for (FxCalAccountInternalOnlyDONOTUSE fxCalAccountInternalOnlyDONOTUSE : fxCalAccountLinkageInfo.A01) {
                if (fxCalAccountInternalOnlyDONOTUSE != null) {
                    c4mkA04.A0m();
                    String str = fxCalAccountInternalOnlyDONOTUSE.A00;
                    if (str != null) {
                        c4mkA04.A16("account_id");
                        c4mkA04.A1A(str);
                    }
                    String str2 = fxCalAccountInternalOnlyDONOTUSE.A02;
                    if (str2 != null) {
                        c4mkA04.A16("instagram_id");
                        c4mkA04.A1A(str2);
                    }
                    String str3 = fxCalAccountInternalOnlyDONOTUSE.A01;
                    if (str3 != null) {
                        c4mkA04.A16("account_type");
                        c4mkA04.A1A(str3);
                    }
                    String str4 = fxCalAccountInternalOnlyDONOTUSE.A03;
                    if (str4 != null) {
                        c4mkA04.A16("account_name");
                        c4mkA04.A1A(str4);
                    }
                    String str5 = fxCalAccountInternalOnlyDONOTUSE.A05;
                    if (str5 != null) {
                        c4mkA04.A16("profile_picture_url");
                        c4mkA04.A1A(str5);
                    }
                    String str6 = fxCalAccountInternalOnlyDONOTUSE.A06;
                    if (str6 != null) {
                        c4mkA04.A16("username");
                        c4mkA04.A1A(str6);
                    }
                    String str7 = fxCalAccountInternalOnlyDONOTUSE.A04;
                    if (str7 != null) {
                        c4mkA04.A16("obfuscated_id");
                        c4mkA04.A1A(str7);
                    }
                    c4mkA04.A0j();
                }
            }
            c4mkA04.A0i();
        }
        long j = fxCalAccountLinkageInfo.A00;
        c4mkA04.A16("last_update_time_ms");
        c4mkA04.A0u(j);
        C2WR c2wr = fxCalAccountLinkageInfo.A02;
        if (c2wr != null) {
            C2WR c2wr2 = C2WR.A03;
            String strName = c2wr.name();
            c4mkA04.A16("data_source");
            c4mkA04.A1A(strName);
        }
        c4mkA04.A0j();
        c4mkA04.close();
        return stringWriter.toString();
    }
}
