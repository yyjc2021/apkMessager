package p000X;

import android.content.Context;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.4kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C99444kj {
    public Context A00;
    public C99424kh A01;
    public C99434ki A02;
    public AnonymousClass473 A03;
    public String A04;

    public static C79W A00(C99444kj c99444kj) {
        return AbstractC99564kv.A00(c99444kj.A00, c99444kj.A03, C0RG.A0C);
    }

    public static final Integer A01(EnumC99874lS enumC99874lS) {
        if (enumC99874lS == null) {
            return null;
        }
        int iOrdinal = enumC99874lS.ordinal();
        if (iOrdinal == 1) {
            return C0RG.A0N;
        }
        if (iOrdinal == 2) {
            return C0RG.A00;
        }
        if (iOrdinal == 3) {
            return C0RG.A0Y;
        }
        if (iOrdinal == 4) {
            return C0RG.A01;
        }
        if (iOrdinal == 5) {
            return C0RG.A0C;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(String str) {
        Object obj = "DISABLE";
        switch (str.hashCode()) {
            case -1905676600:
                if (!str.equals("DISABLE")) {
                    obj = null;
                    break;
                } else {
                    obj = EnumC99674l6.DISABLE;
                    break;
                }
            case -1364538623:
                if (str.equals("SAVE_CVV_ENABLE")) {
                    obj = "ENABLE";
                    break;
                }
                break;
            case -365089526:
                if (!str.equals("SAVE_CVV_DISABLE")) {
                }
                break;
            case 2560667:
                if (str.equals("SYNC")) {
                    obj = EnumC99674l6.SYNC;
                    break;
                }
                break;
            case 77866287:
                if (str.equals("RESET")) {
                    obj = EnumC99674l6.RESET;
                    break;
                }
                break;
            case 877948482:
                if (str.equals("INCREASE")) {
                    obj = EnumC99674l6.INCREASE;
                    break;
                }
                break;
            case 1301201951:
                if (str.equals("RESET_AND_GRANT_CONSENT")) {
                    obj = Ph1.RESET_AND_GRANT;
                    break;
                }
                break;
            case 1882587063:
                if (str.equals("GRANT_CONSENT")) {
                    obj = Ph1.GRANT;
                    break;
                }
                break;
        }
        return String.valueOf(obj);
    }

    public static final String A03(String str, String str2, String str3) {
        List listA1H = AbstractC16250gj.A1H(str, str2, str3);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA1H);
        for (Object obj : listA1H) {
            if (obj == null) {
                obj = "";
            }
            arrayListA1R.add(obj);
        }
        if ((arrayListA1R instanceof Collection) && arrayListA1R.isEmpty()) {
            return null;
        }
        Iterator it = arrayListA1R.iterator();
        while (it.hasNext()) {
            if (AnonymousClass001.A0h(it).length() != 0) {
                return C18O.A0j(":", arrayListA1R, null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0144 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A04(LA4 la4, String str, String str2, boolean z) {
        String str3;
        String str4;
        InterfaceC76663fk interfaceC76663fkACR;
        C79W c79wA00;
        L9K l9k;
        int i;
        String strA02;
        String str5;
        String strA022;
        switch (str.hashCode()) {
            case -1905676600:
                str3 = "DISABLE";
                if (!str.equals(str3)) {
                    return;
                }
                strA022 = A02(str);
                if (strA022 != null) {
                    try {
                        Object objA0n = AbstractC93754aD.A0n(C99684l7.class);
                        C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillUpdateNegativeInteractionCountMutation.BuilderForOperator");
                        C99694l8 c99694l8 = (C99694l8) objA0n;
                        GraphQlQueryParamSet graphQlQueryParamSet = c99694l8.A01;
                        graphQlQueryParamSet.A06("operator", strA022);
                        graphQlQueryParamSet.A06(AbstractC44809L6o.A00(331), str2);
                        graphQlQueryParamSet.A04("is_ads_billing_sharing", Boolean.valueOf(z));
                        interfaceC76663fkACR = c99694l8.ACR();
                        c79wA00 = A00(this);
                        l9k = new L9K(la4, 4);
                        i = 5;
                        c79wA00.ASb(new C44881L9x(la4, i), l9k, interfaceC76663fkACR);
                        return;
                    } catch (Exception e) {
                        if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                            throw e;
                        }
                        throw AnonymousClass001.A0U(e);
                    }
                }
                return;
            case -1364538623:
                str4 = "SAVE_CVV_ENABLE";
                if (str.equals(str4) || (strA02 = A02(str)) == null) {
                    return;
                }
                try {
                    Object objA0n2 = AbstractC93754aD.A0n(N53.class);
                    C24750yX.A0K(objA0n2, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillSettingsUpdateCvvOptInMutation.BuilderForUpdateSaveCvv");
                    interfaceC76663fkACR = ((C49431Nny) objA0n2).A01(strA02).ACR();
                    c79wA00 = A00(this);
                    l9k = new L9K(la4, 2);
                    i = 3;
                    c79wA00.ASb(new C44881L9x(la4, i), l9k, interfaceC76663fkACR);
                    return;
                } catch (Exception e2) {
                    if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                        throw e2;
                    }
                    throw AnonymousClass001.A0U(e2);
                }
            case -406398348:
                if (str.equals("RE_OPT_IN_DECLINE")) {
                    try {
                        Object objA0n3 = AbstractC93754aD.A0n(N55.class);
                        C24750yX.A0K(objA0n3, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillSettingsUpdateReOptInDeclineMutation.BuilderForAutofillType");
                        interfaceC76663fkACR = ((No0) objA0n3).A01(str2).ACR();
                        c79wA00 = A00(this);
                        l9k = new L9K(la4, 5);
                        i = 6;
                        c79wA00.ASb(new C44881L9x(la4, i), l9k, interfaceC76663fkACR);
                        return;
                    } catch (Exception e3) {
                        if (!(e3 instanceof ClassNotFoundException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InstantiationException) && !(e3 instanceof InvocationTargetException) && !(e3 instanceof NoSuchMethodException)) {
                            throw e3;
                        }
                        throw AnonymousClass001.A0U(e3);
                    }
                }
                return;
            case -365089526:
                str4 = "SAVE_CVV_DISABLE";
                if (str.equals(str4)) {
                    return;
                } else {
                    return;
                }
            case -219053646:
                if (str.equals("FBPAY_DISCLOSURE_SHOWN")) {
                    try {
                        Object objA0n4 = AbstractC93754aD.A0n(N54.class);
                        C24750yX.A0K(objA0n4, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillSettingsUpdateMetaPayDisclosureMutation.BuilderForAutofillType");
                        interfaceC76663fkACR = ((C49432Nnz) objA0n4).A01(str2).ACR();
                        c79wA00 = A00(this);
                        l9k = new L9K(la4, 3);
                        i = 4;
                        c79wA00.ASb(new C44881L9x(la4, i), l9k, interfaceC76663fkACR);
                        return;
                    } catch (Exception e4) {
                        if (!(e4 instanceof ClassNotFoundException) && !(e4 instanceof IllegalAccessException) && !(e4 instanceof InstantiationException) && !(e4 instanceof InvocationTargetException) && !(e4 instanceof NoSuchMethodException)) {
                            throw e4;
                        }
                        throw AnonymousClass001.A0U(e4);
                    }
                }
                return;
            case 2560667:
                str3 = "SYNC";
                if (!str.equals(str3)) {
                }
                strA022 = A02(str);
                if (strA022 != null) {
                }
                break;
            case 77866287:
                str3 = "RESET";
                if (!str.equals(str3)) {
                }
                strA022 = A02(str);
                if (strA022 != null) {
                }
                break;
            case 877948482:
                str3 = "INCREASE";
                if (!str.equals(str3)) {
                }
                strA022 = A02(str);
                if (strA022 != null) {
                }
                break;
            case 1301201951:
                str5 = "RESET_AND_GRANT_CONSENT";
                if (str.equals(str5)) {
                    return;
                }
                String strA023 = A02(str);
                if (strA023 != null) {
                    try {
                        Object objA0n5 = AbstractC93754aD.A0n(N56.class);
                        C24750yX.A0K(objA0n5, "null cannot be cast to non-null type com.facebook.browser.lite.extensions.autofill.base.query.graphql.AutofillUpdateConsentRequestMutation.BuilderForOperator");
                        A00(this).ASb(new C44881L9x(la4, 7), new L9K(la4, 6), ((No1) objA0n5).A02(strA023).A01(str2).ACR());
                    } catch (Exception e5) {
                        if (!(e5 instanceof ClassNotFoundException) && !(e5 instanceof IllegalAccessException) && !(e5 instanceof InstantiationException) && !(e5 instanceof InvocationTargetException) && !(e5 instanceof NoSuchMethodException)) {
                            throw e5;
                        }
                        throw AnonymousClass001.A0U(e5);
                    }
                }
                strA022 = A02(str);
                if (strA022 != null) {
                }
                break;
            case 1882587063:
                str5 = "GRANT_CONSENT";
                if (str.equals(str5)) {
                }
                break;
            default:
                return;
        }
    }
}
