package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.business.common.calltoaction.model.CTACustomerFeedback;
import com.facebook.messaging.business.common.calltoaction.model.CTAInformationIdentify;
import com.facebook.messaging.business.common.calltoaction.model.CTAUserConfirmation;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.common.calltoaction.model.CallToActionSimpleTarget;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackFollowUpData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackIndicatorData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPageData;
import com.facebook.messaging.business.customerfeedback.model.CustomerFeedbackPrivacy;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import com.facebook.xapp.messaging.browser.model.MessengerWebViewParams;
import com.google.common.collect.ImmutableList;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.5oX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC121895oX {
    public static final CallToAction A00(C121885oW c121885oW) {
        EnumC121905oY enumC121905oY;
        HT4 ht4;
        String strA0t;
        String strA0t2;
        String strA0t3;
        String strA0t4;
        CTAInformationIdentify cTAInformationIdentify = null;
        if (c121885oW == null || (enumC121905oY = (EnumC121905oY) c121885oW.A0h(EnumC121905oY.A02, -1206637242)) == null) {
            return null;
        }
        C77873ja c77873ja = new C77873ja();
        c77873ja.A0E = c121885oW.A0t(3355);
        c77873ja.A0I = c121885oW.A0t(1851392783);
        c77873ja.A00(c121885oW.A0t(1852205030));
        c77873ja.A01(c121885oW.A0t(-1190436537));
        c77873ja.A0L = c121885oW.getBooleanValue(1294588541);
        c77873ja.A0K = c121885oW.getBooleanValue(-140054959);
        c77873ja.A0J = c121885oW.getBooleanValue(-464089615);
        EnumC121915oZ enumC121915oZ = (EnumC121915oZ) c121885oW.A0h(EnumC121915oZ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1260551063);
        EnumC77883jb enumC77883jbA00 = AbstractC121925oa.A00(enumC121915oZ != null ? enumC121915oZ.name() : null);
        if (enumC77883jbA00 != null) {
            c77873ja.A06 = enumC77883jbA00;
        }
        String strName = enumC121905oY.name();
        C3jX c3jXValueOf = null;
        if (strName != null) {
            try {
                c3jXValueOf = C3jX.valueOf(strName);
            } catch (IllegalArgumentException unused) {
            }
        }
        c77873ja.A07 = c3jXValueOf;
        ImmutableList immutableListA0c = c121885oW.A0c(719606795, C58462jc.class, -2012121995);
        c77873ja.A08 = (immutableListA0c == null || immutableListA0c.isEmpty()) ? null : new CallToActionSimpleTarget(((HT4) C18N.A0p(immutableListA0c)).A0m());
        HT4 ht42 = (HT4) c121885oW.A0L(976997417, C58462jc.class, -580595041);
        c77873ja.A05 = (ht42 == null || (((strA0t = ht42.A0t(861951438)) == null || strA0t.length() == 0) && (((strA0t2 = ht42.A0t(1668820477)) == null || strA0t2.length() == 0) && (((strA0t3 = ht42.A0t(-1090478017)) == null || strA0t3.length() == 0) && ((strA0t4 = ht42.A0t(1961782604)) == null || strA0t4.length() == 0))))) ? null : new CTAUserConfirmation(ht42.A0t(1961782604), ht42.A0t(1668820477), ht42.A0t(861951438), ht42.A0t(-1090478017));
        c77873ja.A0F = c121885oW.A0t(-1962564327);
        TreeJNI treeJNIA0L = c121885oW.A0L(343464117, C58462jc.class, 456592221);
        c77873ja.A0A = treeJNIA0L == null ? null : new MessengerWebViewParams(null, null, treeJNIA0L.getDoubleValue(-1939109133), false, false, false, false, false, false, treeJNIA0L.getBooleanValue(-707284113));
        c77873ja.A0G = c121885oW.A0t(-803548981);
        HT4 ht43 = (HT4) c121885oW.A0L(-816385927, C58462jc.class, -1269666692);
        CTACustomerFeedback cTACustomerFeedback = null;
        if (ht43 != null && ht43.getTypeName() != null && C24750yX.areEqual(ht43.getTypeName(), "MessengerDirectSendCallToActionData")) {
            PIISinglePage pIISinglePage = null;
            String strA0t5 = ht43.A0t(474021748);
            String str = strA0t5 != null ? strA0t5 : null;
            String strA0t6 = ht43.A0t(-677446026);
            String str2 = strA0t6 != null ? strA0t6 : null;
            String strA0t7 = ht43.A0t(582751986);
            String str3 = strA0t7 != null ? strA0t7 : null;
            String strValueOf = String.valueOf(ht43.getIntValue(-1810489645));
            String strValueOf2 = String.valueOf(ht43.getIntValue(445043936));
            C58462jc c58462jcA0K = C18N.A0K(ht43, -1491681162, 1642737852);
            if (c58462jcA0K != null) {
                ImmutableList immutableListA1K = c58462jcA0K.A1K(-1782234803, 1677688008);
                C24750yX.A0C(immutableListA1K);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG c4ggA0e = C18N.A0e(immutableListA1K);
                while (c4ggA0e.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0e);
                    if (ht4A0V != null) {
                        String strA0m = ht4A0V.A0m();
                        String strA0q = ht4A0V.A0q();
                        String str4 = strA0m != null ? strA0m : null;
                        String str5 = strA0q != null ? strA0q : null;
                        String strA0u = ht4A0V.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessengerPIIType");
                        Integer numA00 = strA0u != null ? JDT.A00(strA0u) : null;
                        String strA0v = ht4A0V.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerPIIDateSubtype", -1268779017);
                        builderA0x.add((Object) new PIIQuestion(strA0v != null ? AbstractC57498Sob.A00(strA0v) : null, numA00, str4, String.valueOf(ht4A0V.getIntValue(-1106363674)), String.valueOf(ht4A0V.getBooleanValue(3344108)), ht4A0V.A0t(598246771), ht4A0V.A0i(), str5));
                    }
                }
                ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                String strA0t8 = c58462jcA0K.A0t(-1335409467);
                pIISinglePage = new PIISinglePage(immutableListA01, strA0t8 != null ? strA0t8 : null);
            }
            cTAInformationIdentify = new CTAInformationIdentify(pIISinglePage, str3, strValueOf2, str2, strValueOf, str);
        }
        c77873ja.A03 = cTAInformationIdentify;
        if (ht43 != null && ht43.getTypeName() != null && C24750yX.areEqual(ht43.getTypeName(), "MessengerFeedbackFormOpenCallToActionData") && (ht4 = (HT4) ht43.A0W(C7HO.class, -1061144724, -1401387425, 2052297693)) != null && ht4.A0t(-852018244) != null && ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackFormState", 791021136) != null && ht4.A0L(-1278239172, C7HM.class, 778799332) != null && ht4.A0L(1971862250, C7HN.class, 689991598) != null) {
            int intValue = ht4.getIntValue(-1342141274);
            int intValue2 = ht4.getIntValue(-1249415091);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String strA0t9 = ht4.A0t(-803548981);
            String strA0t10 = ht4.A0t(-852018244);
            String strValueOf3 = String.valueOf(ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackFormState", 791021136));
            CJK cjk = null;
            if (strValueOf3 != null) {
                Locale locale = Locale.ENGLISH;
                C24750yX.A0D(locale);
                String upperCase = strValueOf3.toUpperCase(locale);
                C24750yX.A0C(upperCase);
                int iHashCode = upperCase.hashCode();
                if (iHashCode != -2032180703) {
                    if (iHashCode != -1159694117) {
                        if (iHashCode == -591252731 && upperCase.equals("EXPIRED")) {
                            cjk = CJK.A03;
                        }
                    } else if (upperCase.equals("SUBMITTED")) {
                        cjk = CJK.A04;
                    }
                } else if (upperCase.equals("DEFAULT")) {
                    cjk = CJK.A02;
                }
            }
            cTACustomerFeedback = new CTACustomerFeedback(cjk, A01((C7HM) ht4.A0L(-1278239172, C7HM.class, 778799332)), A02((C7HN) ht4.A0L(1971862250, C7HN.class, 689991598)), strA0t10, strA0t9, intValue, intValue2);
        }
        c77873ja.A02 = cTACustomerFeedback;
        return new CallToAction(c77873ja);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final CustomerFeedbackPageData A01(C7HM c7hm) {
        if (c7hm == null) {
            return null;
        }
        ImmutableList immutableListA0c = c7hm.A0c(-2042411757, C7HL.class, 874236393);
        C24750yX.A0C(immutableListA0c);
        HT4 ht4 = (HT4) C18N.A0p(immutableListA0c);
        CustomerFeedbackFollowUpData customerFeedbackFollowUpData = null;
        CustomerFeedbackIndicatorData customerFeedbackIndicatorData = null;
        EnumC25964CLk enumC25964CLk = null;
        String strA0m = ht4.A0m();
        String str = strA0m != null ? strA0m : null;
        String strA0q = ht4.A0q();
        String str2 = strA0q != null ? strA0q : null;
        String strValueOf = "FREE_FORM";
        if ("FREE_FORM".equals(ht4.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackType"))) {
            EnumC25964CLk enumC25964CLk2 = EnumC25964CLk.A09;
            if (strValueOf != null) {
                String strA0t = AbstractC93754aD.A0t(strValueOf);
                switch (strA0t.hashCode()) {
                    case -1912679753:
                        if (strA0t.equals("FREE_FORM")) {
                            enumC25964CLk = EnumC25964CLk.A04;
                            break;
                        }
                        break;
                    case -1680683463:
                        if (strA0t.equals("YES_NO")) {
                            enumC25964CLk = EnumC25964CLk.A08;
                            break;
                        }
                        break;
                    case -1435575550:
                        if (strA0t.equals("ONE_TO_SEVEN")) {
                            enumC25964CLk = EnumC25964CLk.A06;
                            break;
                        }
                        break;
                    case -877976323:
                        if (strA0t.equals("ONE_TO_FIVE")) {
                            enumC25964CLk = EnumC25964CLk.A05;
                            break;
                        }
                        break;
                    case -826463536:
                        if (strA0t.equals("TWO_THUMBS")) {
                            enumC25964CLk = EnumC25964CLk.A07;
                            break;
                        }
                        break;
                    case -501165964:
                        if (strA0t.equals("FIVE_STARS")) {
                            enumC25964CLk = EnumC25964CLk.A03;
                            break;
                        }
                        break;
                    case -236486224:
                        if (strA0t.equals("ZERO_TO_TEN")) {
                            enumC25964CLk = EnumC25964CLk.A09;
                            break;
                        }
                        break;
                    case 1236860698:
                        if (strA0t.equals("FIVE_EMOJIS")) {
                            enumC25964CLk = EnumC25964CLk.A02;
                            break;
                        }
                        break;
                }
            }
        } else if (ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackScoreOption", 1554063042) != null) {
            strValueOf = String.valueOf(ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackScoreOption", 1554063042));
            EnumC25964CLk enumC25964CLk22 = EnumC25964CLk.A09;
            if (strValueOf != null) {
            }
        }
        String strA0v = ht4.A0v(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackScoreType", 1848011527);
        if (strA0v != null) {
            String strA0t2 = ht4.A0t(-135620913);
            String strA0t3 = ht4.A0t(-1236516508);
            customerFeedbackIndicatorData = new CustomerFeedbackIndicatorData();
            customerFeedbackIndicatorData.A02 = strA0v;
            customerFeedbackIndicatorData.A00 = strA0t2;
            customerFeedbackIndicatorData.A01 = strA0t3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        HT4 ht4A0J = C18N.A0J(ht4, C7HK.class, 765906409, -1642383020);
        if (ht4A0J != null && ht4A0J.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackFormFollowupType") != null) {
            C27435Cv3 c27435Cv3 = new C27435Cv3();
            HT4 ht4A0J2 = C18N.A0J(ht4, C7HK.class, 765906409, -1642383020);
            c27435Cv3.A00(String.valueOf(ht4A0J2 != null ? ht4A0J2.A0u(GraphQLStringDefUtil.A00(), "GraphQLMessengerFeedbackFormFollowupType") : null));
            HT4 ht4A0J3 = C18N.A0J(ht4, C7HK.class, 765906409, -1642383020);
            String strA0t4 = ht4A0J3 != null ? ht4A0J3.A0t(598246771) : null;
            customerFeedbackFollowUpData = new CustomerFeedbackFollowUpData();
            customerFeedbackFollowUpData.A00 = c27435Cv3.A00;
            customerFeedbackFollowUpData.A01 = strA0t4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        return new CustomerFeedbackPageData(customerFeedbackFollowUpData, customerFeedbackIndicatorData, enumC25964CLk, str, str2);
    }

    public static final CustomerFeedbackPrivacy A02(C7HN c7hn) {
        if (c7hn == null) {
            return null;
        }
        String strA0k = c7hn.A0k();
        String strA0s = c7hn.A0s();
        String strA0o = c7hn.A0o();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        CustomerFeedbackPrivacy customerFeedbackPrivacy = new CustomerFeedbackPrivacy();
        customerFeedbackPrivacy.A01 = strA0k;
        customerFeedbackPrivacy.A00 = strA0s;
        customerFeedbackPrivacy.A02 = strA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return customerFeedbackPrivacy;
    }

    public static final ImmutableList A03(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (immutableList != null) {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                CallToAction callToActionA00 = A00((C121885oW) c4ggA0e.next());
                if (callToActionA00 != null) {
                    builder.add((Object) callToActionA00);
                }
            }
        }
        return C1C4.A01(builder);
    }
}
