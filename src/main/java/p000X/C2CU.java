package p000X;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.ContextChain;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2CU, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2CU implements InterfaceC876446e {
    public final C2CL A00;
    public final C2CO A01;
    public static final C4IM A02 = new C2CV("Product Disabled", null);
    public static final C4IM A04 = new C2CV("Cover Image Disabled", null);
    public static final C4IM A03 = new C2CV("Bloks Disabled", null);
    public static final C4IM A05 = new C2CV("Not on WiFi", null);

    public C2CU(C2CL c2cl, C2CO c2co) {
        C24750yX.A0G(c2cl, 1);
        C24750yX.A0G(c2co, 2);
        this.A00 = c2cl;
        this.A01 = c2co;
    }

    public static final Uri A00(Uri uri, String str) {
        String str2;
        StringBuilder sbA0n;
        if (C2B6.A04()) {
            C2B6.A03("addUriParam");
            try {
                String encodedQuery = uri.getEncodedQuery();
                str2 = encodedQuery != null ? encodedQuery : "";
                String strA0b = AbstractC10760Rg.A0b("se", str, '=');
                Character chA01 = C0CQ.A01(str2);
                if (chA01 != null && chA01.charValue() == '&') {
                    strA0b = AbstractC10760Rg.A0Z(str2, strA0b);
                } else if (chA01 != null) {
                    strA0b = AbstractC10760Rg.A0b(str2, strA0b, '&');
                }
                Uri uriBuild = uri.buildUpon().encodedQuery(strA0b).build();
                C24750yX.A0C(uriBuild);
                return uriBuild;
            } finally {
                C2B6.A02();
            }
        }
        String encodedQuery2 = uri.getEncodedQuery();
        str2 = encodedQuery2 != null ? encodedQuery2 : "";
        String strA0b2 = AbstractC10760Rg.A0b("se", str, '=');
        Character chA012 = C0CQ.A01(str2);
        if (chA012 == null || chA012.charValue() != '&') {
            if (chA012 != null) {
                sbA0n = AnonymousClass001.A0n(str2);
                sbA0n.append('&');
            }
            Uri uriBuild2 = uri.buildUpon().encodedQuery(strA0b2).build();
            C24750yX.A0C(uriBuild2);
            return uriBuild2;
        }
        sbA0n = AnonymousClass001.A0n(str2);
        strA0b2 = AnonymousClass001.A0e(strA0b2, sbA0n);
        Uri uriBuild22 = uri.buildUpon().encodedQuery(strA0b2).build();
        C24750yX.A0C(uriBuild22);
        return uriBuild22;
    }

    private final Uri A01(Uri uri, String str, String str2) {
        Uri uriBuild;
        Uri.Builder builderClearQuery;
        String str3;
        String strA0Z;
        StringBuilder sbA0n;
        C24750yX.A0G(str2, 2);
        try {
            if (!this.A00.A0r) {
                boolean z = false;
                if (!C2B6.A04()) {
                    builderClearQuery = uri.buildUpon().clearQuery();
                    Set<String> queryParameterNames = uri.getQueryParameterNames();
                    C24750yX.A0C(queryParameterNames);
                    Iterator<String> it = queryParameterNames.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        if (C24750yX.areEqual(strA0h, str)) {
                            builderClearQuery.appendQueryParameter(str, str2);
                            z = true;
                        } else {
                            List<String> queryParameters = uri.getQueryParameters(strA0h);
                            C24750yX.A0C(queryParameters);
                            Iterator<String> it2 = queryParameters.iterator();
                            while (it2.hasNext()) {
                                builderClearQuery.appendQueryParameter(strA0h, AnonymousClass001.A0h(it2));
                            }
                        }
                    }
                    if (!z) {
                        builderClearQuery.appendQueryParameter(str, str2);
                    }
                    Uri uriBuild2 = builderClearQuery.build();
                    C24750yX.A0C(uriBuild2);
                    return uriBuild2;
                }
                C2B6.A03("replaceOrAddUriParamOriginal");
                Uri.Builder builderClearQuery2 = uri.buildUpon().clearQuery();
                Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                C24750yX.A0C(queryParameterNames2);
                Iterator<String> it3 = queryParameterNames2.iterator();
                while (it3.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it3);
                    if (C24750yX.areEqual(strA0h2, str)) {
                        builderClearQuery2.appendQueryParameter(str, str2);
                        z = true;
                    } else {
                        List<String> queryParameters2 = uri.getQueryParameters(strA0h2);
                        C24750yX.A0C(queryParameters2);
                        Iterator<String> it4 = queryParameters2.iterator();
                        while (it4.hasNext()) {
                            builderClearQuery2.appendQueryParameter(strA0h2, AnonymousClass001.A0h(it4));
                        }
                    }
                }
                if (!z) {
                    builderClearQuery2.appendQueryParameter(str, str2);
                }
                uriBuild = builderClearQuery2.build();
                C24750yX.A0C(uriBuild);
                return uriBuild;
            }
            if (C2B6.A04()) {
                C2B6.A03("replaceOrAddUriParamFast");
                String encodedQuery = uri.getEncodedQuery();
                str3 = encodedQuery != null ? encodedQuery : "";
                String strA0M = AbstractC10760Rg.A0M(str, '=');
                int iA08 = AbstractC18130li.A08(str3, AbstractC10760Rg.A0N(strA0M, '&'), 0, false);
                if (iA08 != -1) {
                    iA08 += strA0M.length() + 1;
                } else if (C24750yX.A0W(strA0M, 1, str3)) {
                    iA08 = strA0M.length();
                }
                if (iA08 > -1) {
                    int iA04 = AbstractC18130li.A04(str3, '&', iA08);
                    if (iA04 == -1) {
                        iA04 = str3.length();
                    }
                    strA0Z = AbstractC18130li.A0K(str3, str2, iA08, iA04).toString();
                } else {
                    Character chA01 = C0CQ.A01(str3);
                    strA0Z = (chA01 == null || chA01.charValue() != '&') ? chA01 == null ? AbstractC10760Rg.A0Z(strA0M, str2) : AbstractC10760Rg.A0m(str3, strA0M, str2, '&') : AbstractC10760Rg.A0k(str3, strA0M, str2);
                }
                uriBuild = uri.buildUpon().encodedQuery(strA0Z).build();
                C24750yX.A0C(uriBuild);
                return uriBuild;
            }
            String encodedQuery2 = uri.getEncodedQuery();
            str3 = encodedQuery2 != null ? encodedQuery2 : "";
            String strA0M2 = AbstractC10760Rg.A0M(str, '=');
            int iA082 = AbstractC18130li.A08(str3, AbstractC10760Rg.A0N(strA0M2, '&'), 0, false);
            if (iA082 != -1) {
                iA082 += strA0M2.length() + 1;
            } else if (C24750yX.A0W(strA0M2, 1, str3)) {
                iA082 = strA0M2.length();
            }
            if (iA082 > -1) {
                int iA042 = AbstractC18130li.A04(str3, '&', iA082);
                if (iA042 == -1) {
                    iA042 = str3.length();
                }
                sbA0n = AbstractC18130li.A0K(str3, str2, iA082, iA042);
            } else {
                Character chA012 = C0CQ.A01(str3);
                if (chA012 != null && chA012.charValue() == '&') {
                    sbA0n = AnonymousClass001.A0n(str3);
                } else if (chA012 == null) {
                    sbA0n = AnonymousClass001.A0k();
                } else {
                    sbA0n = AnonymousClass001.A0n(str3);
                    sbA0n.append('&');
                }
                sbA0n.append(strA0M2);
                sbA0n.append(str2);
            }
            builderClearQuery = uri.buildUpon().encodedQuery(sbA0n.toString());
            Uri uriBuild22 = builderClearQuery.build();
            C24750yX.A0C(uriBuild22);
            return uriBuild22;
        } finally {
            C2B6.A02();
        }
    }

    public static final AnonymousClass431 A02(String str, C03L c03l) {
        C18510mM c18510mM;
        String str2;
        String str3;
        C24750yX.A0G(c03l, 1);
        C10610Qo c10610QoA06 = c03l.A06(str);
        if (c10610QoA06 != null && (c18510mM = c10610QoA06.A02) != null) {
            C18610mX c18610mXA09 = c18510mM.A09(1);
            Integer numValueOf = (c18610mXA09 == null || (str3 = c18610mXA09.A00) == null) ? null : Integer.valueOf(Integer.parseInt(str3));
            C24750yX.A0F(numValueOf);
            int iIntValue = numValueOf.intValue();
            C18610mX c18610mXA092 = c18510mM.A09(2);
            Integer numValueOf2 = (c18610mXA092 == null || (str2 = c18610mXA092.A00) == null) ? null : Integer.valueOf(Integer.parseInt(str2));
            C24750yX.A0F(numValueOf2);
            int iIntValue2 = numValueOf2.intValue();
            if (iIntValue > 0 && iIntValue2 > 0) {
                return new AnonymousClass431(iIntValue, iIntValue2);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:123:0x01da, code lost:
    
        if (r1 != null) goto L124;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C4IM A03(Uri uri, ContextChain contextChain, C1075553i c1075553i, Object obj) {
        String str;
        Integer numA01;
        AnonymousClass431 anonymousClass431;
        int iIntValue;
        InterfaceC84623wX interfaceC84623wX;
        AnonymousClass431 anonymousClass4312;
        int iIntValue2;
        InterfaceC84623wX interfaceC84623wX2;
        String str2;
        Integer num;
        int iA08;
        Integer numValueOf;
        C4IM c4imA00;
        long jLongValue;
        long jLongValue2;
        NetworkCapabilities networkCapabilities;
        String str3;
        C2CL c2cl = this.A00;
        boolean z = c2cl.A0K;
        if (c2cl.A0g) {
            if (!c2cl.A0P && !c2cl.A0O) {
                str3 = "SmartFetchUriModifier";
                return new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", str3));
            }
            if (c1075553i == null) {
                str2 = "No Viewport";
                num = null;
                return C2CV.A00(num, str2);
            }
            if (!c2cl.A0E(contextChain, C0RG.A00, obj)) {
                this.A01.A01(uri);
                return A02;
            }
            C4IM c4imA04 = A04(uri, c1075553i.A02, c1075553i.A03, new AnonymousClass431(c1075553i.A01, c1075553i.A00), 0, z);
            if (!(c4imA04 instanceof AnonymousClass434) || !c2cl.A0d) {
                return c4imA04;
            }
            str = "Dry run";
            numA01 = c4imA04.A01();
            return C2CV.A00(numA01, str);
        }
        if (!c2cl.A0c) {
            str3 = "Adaptive not enabled";
            return new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", str3));
        }
        if (c2cl.A0E(contextChain, C0RG.A01, obj)) {
            if (c2cl.A0Z) {
                Boolean boolValueOf = null;
                try {
                    C0M4 c0m4 = c2cl.A0C.A00;
                    Network activeNetwork = ((ConnectivityManager) c0m4.get()).getActiveNetwork();
                    if (activeNetwork != null && (networkCapabilities = ((ConnectivityManager) c0m4.get()).getNetworkCapabilities(activeNetwork)) != null) {
                        boolValueOf = Boolean.valueOf(networkCapabilities.hasTransport(1));
                    }
                } catch (Exception unused) {
                }
                if (!C18O.A1Y(boolValueOf, true)) {
                    return A05;
                }
            }
            try {
                if (!c2cl.A0b) {
                    boolean z2 = c2cl.A0a;
                    boolean zA04 = C2B6.A04();
                    if (z2) {
                        str2 = "No q-param for slow network";
                        num = null;
                        if (!zA04) {
                            if (!C0CU.A04(uri)) {
                                return C2CV.A00(null, "Not a CDN URI");
                            }
                            int iIntValue3 = c2cl.A0C().intValue();
                            if (iIntValue3 == 1) {
                                int iA082 = C18N.A08(c2cl.A0E, 36599830110803100L);
                                List list = c2cl.A0F;
                                numValueOf = Integer.valueOf(iA082);
                                if (list.contains(numValueOf)) {
                                }
                                return C2CV.A00(num, str2);
                            }
                            if (iIntValue3 != 3) {
                                if (iIntValue3 == 0) {
                                    return C2CV.A00(null, "Network speed is unknown");
                                }
                                if (iIntValue3 == 2) {
                                    return C2CV.A00(null, "Network speed is average");
                                }
                                throw C18N.A16();
                            }
                            int iA083 = C18N.A08(c2cl.A0E, 36599830110868637L);
                            List list2 = c2cl.A0F;
                            numValueOf = Integer.valueOf(iA083);
                            if (!list2.contains(numValueOf) || numValueOf == null) {
                                return C2CV.A00(null, "No q-param for fast network");
                            }
                            int iIntValue4 = numValueOf.intValue();
                            AnonymousClass386 anonymousClass386 = new AnonymousClass386();
                            anonymousClass386.A00 = AbstractC10760Rg.A08('q', iIntValue4);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return A05(uri, anonymousClass386, this, z);
                        }
                        C2B6.A03("internalModifyUriQualityParam");
                        if (C0CU.A04(uri)) {
                            int iIntValue5 = c2cl.A0C().intValue();
                            if (iIntValue5 == 1) {
                                iA08 = C18N.A08(c2cl.A0E, 36599830110803100L);
                                List list3 = c2cl.A0F;
                                Integer numValueOf2 = Integer.valueOf(iA08);
                                if (!list3.contains(numValueOf2) || numValueOf2 == null) {
                                    c4imA00 = C2CV.A00(null, "No q-param for slow network");
                                } else {
                                    AnonymousClass386 anonymousClass3862 = new AnonymousClass386();
                                    anonymousClass3862.A00 = AbstractC10760Rg.A08('q', iA08);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c4imA00 = A05(uri, anonymousClass3862, this, z);
                                }
                            } else if (iIntValue5 == 3) {
                                iA08 = C18N.A08(c2cl.A0E, 36599830110868637L);
                                List list4 = c2cl.A0F;
                                Integer numValueOf3 = Integer.valueOf(iA08);
                                if (!list4.contains(numValueOf3) || numValueOf3 == null) {
                                    c4imA00 = C2CV.A00(null, "No q-param for fast network");
                                } else {
                                    AnonymousClass386 anonymousClass38622 = new AnonymousClass386();
                                    anonymousClass38622.A00 = AbstractC10760Rg.A08('q', iA08);
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c4imA00 = A05(uri, anonymousClass38622, this, z);
                                }
                            } else if (iIntValue5 == 0) {
                                c4imA00 = C2CV.A00(null, "Network speed is unknown");
                            } else {
                                if (iIntValue5 != 2) {
                                    throw C18N.A16();
                                }
                                c4imA00 = C2CV.A00(null, "Network speed is average");
                            }
                        } else {
                            c4imA00 = C2CV.A00(null, "Not a CDN URI");
                        }
                    } else {
                        str = "Not adjusted";
                        numA01 = null;
                        if (!zA04) {
                            String queryParameter = uri.getQueryParameter("ctp");
                            if (queryParameter == null) {
                                return C2CV.A00(null, "No ctp found");
                            }
                            C3Cv c3CvA06 = A06(queryParameter);
                            if (c3CvA06 != null && (anonymousClass4312 = c3CvA06.A00) != null) {
                                Integer numA0D = c2cl.A0D(anonymousClass4312, obj);
                                if (numA0D != null) {
                                    iIntValue2 = numA0D.intValue();
                                } else {
                                    int iIntValue6 = c2cl.A0C().intValue();
                                    if (iIntValue6 == 1) {
                                        iIntValue2 = -1;
                                    } else {
                                        if (iIntValue6 != 3) {
                                            if (iIntValue6 != 0 && iIntValue6 != 2) {
                                                throw C18N.A16();
                                            }
                                            return C2CV.A00(numA01, str);
                                        }
                                        float f = c2cl.A02;
                                        if (f > 0.0f) {
                                            anonymousClass4312 = new AnonymousClass431(C09670Ly.A01(anonymousClass4312.A01 * f), C09670Ly.A01(anonymousClass4312.A00 * f));
                                            iIntValue2 = 0;
                                        } else {
                                            iIntValue2 = 1;
                                        }
                                    }
                                }
                                char cCharAt = queryParameter.charAt(0);
                                if (cCharAt == 'p') {
                                    interfaceC84623wX2 = InterfaceC84623wX.A01;
                                } else if (cCharAt == 's') {
                                    interfaceC84623wX2 = InterfaceC84623wX.A05;
                                }
                                return A04(uri, interfaceC84623wX2, AnonymousClass432.A02, anonymousClass4312, iIntValue2, z);
                            }
                            return C2CV.A00(null, "ctp failed to parse");
                        }
                        C2B6.A03("internalModifyNetworkUriDimensionsForNetworkFetcher");
                        String queryParameter2 = uri.getQueryParameter("ctp");
                        if (queryParameter2 == null) {
                            c4imA00 = C2CV.A00(null, "No ctp found");
                        } else {
                            C3Cv c3CvA062 = A06(queryParameter2);
                            if (c3CvA062 == null || (anonymousClass431 = c3CvA062.A00) == null) {
                                c4imA00 = C2CV.A00(null, "ctp failed to parse");
                            } else {
                                Integer numA0D2 = c2cl.A0D(anonymousClass431, obj);
                                if (numA0D2 != null) {
                                    iIntValue = numA0D2.intValue();
                                } else {
                                    int iIntValue7 = c2cl.A0C().intValue();
                                    if (iIntValue7 == 1) {
                                        iIntValue = -1;
                                    } else if (iIntValue7 == 3) {
                                        float f2 = c2cl.A02;
                                        if (f2 > 0.0f) {
                                            anonymousClass431 = new AnonymousClass431(C09670Ly.A01(anonymousClass431.A01 * f2), C09670Ly.A01(anonymousClass431.A00 * f2));
                                            iIntValue = 0;
                                        } else {
                                            iIntValue = 1;
                                        }
                                    } else {
                                        if (iIntValue7 != 0 && iIntValue7 != 2) {
                                            throw C18N.A16();
                                        }
                                        c4imA00 = C2CV.A00(null, "Not adjusted");
                                    }
                                }
                                char cCharAt2 = queryParameter2.charAt(0);
                                if (cCharAt2 == 'p') {
                                    interfaceC84623wX = InterfaceC84623wX.A01;
                                } else if (cCharAt2 != 's') {
                                    c4imA00 = C2CV.A00(null, "ctp failed to parse");
                                } else {
                                    interfaceC84623wX = InterfaceC84623wX.A05;
                                }
                                c4imA00 = A04(uri, interfaceC84623wX, AnonymousClass432.A02, anonymousClass431, iIntValue, z);
                            }
                        }
                    }
                } else {
                    if (!C2B6.A04()) {
                        if (!C0CU.A04(uri)) {
                            return C2CV.A00(null, "Not a CDN URI");
                        }
                        int iIntValue8 = c2cl.A0C().intValue();
                        if (iIntValue8 != 1) {
                            if (iIntValue8 == 3 || iIntValue8 == 0 || iIntValue8 == 2) {
                                return C2CV.A00(null, "Network is not slow");
                            }
                            throw C18N.A16();
                        }
                        if (!A0C(uri)) {
                            return C2CV.A00(null, "Image is too small or no ctp");
                        }
                        if (c2cl.A0L) {
                            Long lA09 = A09(uri);
                            if (lA09 == null) {
                                return C2CV.A00(null, "Scan number could not be determined based on URL");
                            }
                            jLongValue2 = lA09.longValue();
                        } else {
                            jLongValue2 = c2cl.A0B;
                        }
                        String strValueOf = String.valueOf(jLongValue2);
                        if (z) {
                            return C2CV.A00(null, "Dry run");
                        }
                        Uri uriA00 = c2cl.A0s ? A00(uri, strValueOf) : A01(uri, "se", strValueOf);
                        C31M c31m = new C31M("ModifiedScanEnd");
                        ((AnonymousClass434) c31m).A00 = uriA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c31m;
                    }
                    C2B6.A03("internalModifyUriScanEndParam");
                    if (C0CU.A04(uri)) {
                        int iIntValue9 = c2cl.A0C().intValue();
                        if (iIntValue9 != 1) {
                            if (iIntValue9 != 3 && iIntValue9 != 0 && iIntValue9 != 2) {
                                throw C18N.A16();
                            }
                            c4imA00 = C2CV.A00(null, "Network is not slow");
                        } else if (A0C(uri)) {
                            if (c2cl.A0L) {
                                Long lA092 = A09(uri);
                                if (lA092 != null) {
                                    jLongValue = lA092.longValue();
                                } else {
                                    c4imA00 = C2CV.A00(null, "Scan number could not be determined based on URL");
                                }
                            } else {
                                jLongValue = c2cl.A0B;
                            }
                            String strValueOf2 = String.valueOf(jLongValue);
                            if (z) {
                                c4imA00 = C2CV.A00(null, "Dry run");
                            } else {
                                Uri uriA002 = c2cl.A0s ? A00(uri, strValueOf2) : A01(uri, "se", strValueOf2);
                                C31M c31m2 = new C31M("ModifiedScanEnd");
                                ((AnonymousClass434) c31m2).A00 = uriA002;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c4imA00 = c31m2;
                            }
                        } else {
                            c4imA00 = C2CV.A00(null, "Image is too small or no ctp");
                        }
                    } else {
                        c4imA00 = C2CV.A00(null, "Not a CDN URI");
                    }
                }
                return c4imA00;
            } finally {
                C2B6.A02();
            }
        }
        return A02;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0125 A[PHI: r1
      0x0125: PHI (r1v38 java.lang.Integer) = (r1v17 java.lang.Integer), (r1v41 java.lang.Integer) binds: [B:90:0x0161, B:76:0x0124] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0164  */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C4IM A04(Uri uri, InterfaceC84623wX interfaceC84623wX, AnonymousClass432 anonymousClass432, AnonymousClass431 anonymousClass431, int i, boolean z) {
        String strA0Z;
        int i2;
        Integer num;
        float f;
        Integer num2;
        Integer num3;
        AnonymousClass385 anonymousClass384;
        String str;
        if (!uri.isHierarchical()) {
            strA0Z = "Not a hierarchical URI";
        } else if (anonymousClass431 == null) {
            strA0Z = "No viewport data";
        } else {
            int i3 = anonymousClass431.A01;
            if (i3 < 10 || (i2 = anonymousClass431.A00) < 10) {
                strA0Z = "Viewport too small";
            } else if (interfaceC84623wX == null) {
                strA0Z = "No scale type specified";
            } else {
                if (interfaceC84623wX.equals(InterfaceC84623wX.A01) || interfaceC84623wX.equals(InterfaceC84623wX.A0B)) {
                    num = C0RG.A00;
                } else if (interfaceC84623wX.equals(InterfaceC84623wX.A05)) {
                    num = C0RG.A01;
                } else {
                    strA0Z = "Scale type is not supported";
                }
                String queryParameter = uri.getQueryParameter("cstp");
                if (queryParameter == null) {
                    strA0Z = "No cstp found";
                } else {
                    String queryParameter2 = uri.getQueryParameter("ctp");
                    if (queryParameter2 == null) {
                        strA0Z = "No ctp found";
                    } else {
                        AnonymousClass431 anonymousClass431A02 = A02(queryParameter, C3G2.A01);
                        if (anonymousClass431A02 == null) {
                            strA0Z = AbstractC10760Rg.A0Z("No valid max dimens found: ", queryParameter);
                        } else {
                            C2CL c2cl = this.A00;
                            List list = c2cl.A0G;
                            if (!list.isEmpty()) {
                                Integer numA08 = c2cl.A0M ? A08(anonymousClass431A02, queryParameter2) : null;
                                int i4 = 0;
                                int i5 = anonymousClass431A02.A01;
                                float f2 = i5;
                                float f3 = f2 / i3;
                                int i6 = anonymousClass431A02.A00;
                                float f4 = i6;
                                float f5 = f4 / i2;
                                float fMax = num.intValue() != 0 ? Math.max(f3, f5) : Math.min(f3, f5);
                                int iOrdinal = anonymousClass432.ordinal();
                                if (iOrdinal == 0) {
                                    f = c2cl.A06;
                                } else if (iOrdinal == 1) {
                                    f = c2cl.A03;
                                } else if (iOrdinal == 2) {
                                    f = c2cl.A04;
                                } else {
                                    if (iOrdinal != 3) {
                                        throw C18N.A16();
                                    }
                                    f = c2cl.A05;
                                }
                                if (f <= 0.0f || Float.isNaN(f) || Float.isInfinite(f)) {
                                    f = 1.0f;
                                }
                                float f6 = fMax / f;
                                int iMax = Math.max(C09670Ly.A01(f2 / f6), C09670Ly.A01(f4 / f6));
                                int iMax2 = Math.max(i5, i6);
                                int size = list.size();
                                int iA05 = 0;
                                while (true) {
                                    num2 = null;
                                    if (i4 >= size) {
                                        break;
                                    }
                                    if (AnonymousClass001.A01(list.get(i4)) >= iMax * (1.0d - c2cl.A01)) {
                                        Integer numValueOf = Integer.valueOf(i4);
                                        if (numValueOf != null) {
                                            int iIntValue = numValueOf.intValue() + i;
                                            Integer numValueOf2 = Integer.valueOf(iIntValue);
                                            if (iIntValue < 0) {
                                                numValueOf2 = Integer.valueOf(iA05);
                                                num2 = (Integer) list.get(numValueOf2.intValue());
                                            } else {
                                                if (iIntValue >= list.size()) {
                                                    iA05 = AnonymousClass001.A05(list);
                                                    numValueOf2 = Integer.valueOf(iA05);
                                                }
                                                num2 = (Integer) list.get(numValueOf2.intValue());
                                            }
                                        }
                                    } else {
                                        i4++;
                                    }
                                }
                                if (numA08 == null) {
                                    num3 = num2;
                                    if (num2 == null) {
                                        int iIntValue2 = num3.intValue();
                                        anonymousClass384 = iIntValue2 > iMax2 ? new AnonymousClass384(C0RG.A00, iIntValue2) : new AnonymousClass383(anonymousClass431A02, C0RG.A00, num2);
                                    }
                                } else if (num2 == null) {
                                    num3 = numA08;
                                    int iIntValue22 = num3.intValue();
                                    if (iIntValue22 > iMax2) {
                                    }
                                } else {
                                    int iIntValue3 = numA08.intValue();
                                    if (iIntValue3 >= iMax && iIntValue3 < num2.intValue()) {
                                        AnonymousClass389 anonymousClass389 = new AnonymousClass389();
                                        anonymousClass389.A00 = num2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        anonymousClass384 = anonymousClass389;
                                    }
                                    num3 = num2;
                                    if (num2 == null) {
                                    }
                                }
                                if (anonymousClass384 instanceof AnonymousClass389) {
                                    Integer num4 = ((AnonymousClass389) anonymousClass384).A00;
                                    C5YZ c5yz = new C5YZ("FallbackToOriginalUrl");
                                    c5yz.A00 = num4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c5yz;
                                }
                                if (anonymousClass384 instanceof AnonymousClass385) {
                                    Integer num5 = c2cl.A00;
                                    if (num5 == C0RG.A00) {
                                        if (numA08 != null || (numA08 = A08(anonymousClass431A02, queryParameter2)) != null) {
                                            AnonymousClass385 anonymousClass385 = anonymousClass384;
                                            if ((anonymousClass385 instanceof AnonymousClass384 ? ((AnonymousClass384) anonymousClass385).A01 : ((AnonymousClass383) anonymousClass385).A00) <= numA08.intValue()) {
                                                str = "Enlarge only mode";
                                                return C2CV.A00(!(anonymousClass384 instanceof AnonymousClass386) ? null : anonymousClass384 instanceof AnonymousClass384 ? Integer.valueOf(((AnonymousClass384) anonymousClass384).A00) : anonymousClass384 instanceof AnonymousClass383 ? ((AnonymousClass383) anonymousClass384).A01 : ((AnonymousClass389) anonymousClass384).A00, str);
                                            }
                                        }
                                    } else if (num5 == C0RG.A01 && (numA08 != null || (numA08 = A08(anonymousClass431A02, queryParameter2)) != null)) {
                                        AnonymousClass385 anonymousClass3852 = anonymousClass384;
                                        if ((anonymousClass3852 instanceof AnonymousClass384 ? ((AnonymousClass384) anonymousClass3852).A01 : ((AnonymousClass383) anonymousClass3852).A00) >= numA08.intValue()) {
                                            str = "Reduce only mode";
                                            return C2CV.A00(!(anonymousClass384 instanceof AnonymousClass386) ? null : anonymousClass384 instanceof AnonymousClass384 ? Integer.valueOf(((AnonymousClass384) anonymousClass384).A00) : anonymousClass384 instanceof AnonymousClass383 ? ((AnonymousClass383) anonymousClass384).A01 : ((AnonymousClass389) anonymousClass384).A00, str);
                                        }
                                    }
                                } else if (!(anonymousClass384 instanceof AnonymousClass386)) {
                                    throw C18N.A16();
                                }
                                return A05(uri, anonymousClass384, this, z);
                            }
                            strA0Z = "Allowlist empty";
                        }
                    }
                }
            }
        }
        return C2CV.A00(null, strA0Z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C4IM A05(Uri uri, AnonymousClass388 anonymousClass388, C2CU c2cu, boolean z) {
        String strA0b;
        String str;
        C31L c31l;
        int i;
        int i2;
        if (z) {
            str = "Dry run";
        } else {
            if (!(anonymousClass388 instanceof AnonymousClass387)) {
                throw C18N.A16();
            }
            AnonymousClass387 anonymousClass387 = (AnonymousClass387) anonymousClass388;
            if (c2cu.A00.A0W) {
                String queryParameter = uri.getQueryParameter("ctp");
                if (queryParameter != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = C18O.A0w(queryParameter, "_", 0).iterator();
                    while (it.hasNext()) {
                        InterfaceC76593fb interfaceC76593fbA00 = C3M2.A00(AnonymousClass001.A0h(it));
                        if (interfaceC76593fbA00 == null) {
                            break;
                        }
                        arrayListA0t.add(interfaceC76593fbA00);
                    }
                    boolean z2 = anonymousClass387 instanceof AnonymousClass384;
                    if (z2 || (anonymousClass387 instanceof AnonymousClass383)) {
                        String str2 = z2 ? ((AnonymousClass384) anonymousClass387).A02 : anonymousClass387 instanceof AnonymousClass386 ? ((AnonymousClass386) anonymousClass387).A00 : ((AnonymousClass383) anonymousClass387).A02;
                        C24750yX.A0G(str2, 0);
                        int size = arrayListA0t.size();
                        int i3 = 0;
                        while (true) {
                            i = -1;
                            if (i3 >= size) {
                                break;
                            }
                            if (!(arrayListA0t.get(i3) instanceof C3VX)) {
                                i3++;
                            } else if (i3 != -1) {
                                boolean z3 = ((InterfaceC76593fb) arrayListA0t.get(i3)).getValue().charAt(0) != str2.charAt(0);
                                C3VX c3vx = new C3VX();
                                c3vx.A00 = str2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.set(i3, c3vx);
                                i2 = (arrayListA0t.size() > 1 && z3 && arrayListA0t.size() > 1) ? 6 : 5;
                            }
                        }
                        C3VX c3vx2 = new C3VX();
                        c3vx2.A00 = str2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(c3vx2);
                        if (arrayListA0t.size() > 1) {
                            C0VB.A02(arrayListA0t, new C62812sp(i2));
                        }
                    } else {
                        if (!(anonymousClass387 instanceof AnonymousClass386)) {
                            throw C18N.A16();
                        }
                        String str3 = ((AnonymousClass386) anonymousClass387).A00;
                        C24750yX.A0G(str3, 0);
                        int size2 = arrayListA0t.size();
                        int i4 = 0;
                        while (true) {
                            i = -1;
                            if (i4 >= size2) {
                                break;
                            }
                            if (!(arrayListA0t.get(i4) instanceof C3VZ)) {
                                i4++;
                            } else if (i4 != -1) {
                                C3VZ c3vz = new C3VZ();
                                c3vz.A00 = str3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                arrayListA0t.set(i4, c3vz);
                            }
                        }
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    Iterator it2 = arrayListA0t.iterator();
                    while (it2.hasNext()) {
                        arrayListA0t2.add(((InterfaceC76593fb) it2.next()).getValue());
                    }
                    strA0b = AbstractC12100Xa.A0b("_", "", "", arrayListA0t2, null, i);
                }
                str = "No ctp found";
            } else {
                strA0b = anonymousClass387 instanceof AnonymousClass384 ? ((AnonymousClass384) anonymousClass387).A02 : anonymousClass387 instanceof AnonymousClass386 ? ((AnonymousClass386) anonymousClass387).A00 : ((AnonymousClass383) anonymousClass387).A02;
            }
            if (strA0b != null) {
                Uri uriA01 = c2cu.A01(uri, "ctp", strA0b);
                if (anonymousClass388 instanceof AnonymousClass383) {
                    Integer num = ((AnonymousClass383) anonymousClass388).A01;
                    C31O c31o = new C31O("ModifiedToMaxDimens");
                    ((AnonymousClass434) c31o).A00 = uriA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c31o.A00 = num;
                    c31l = c31o;
                } else if (anonymousClass388 instanceof AnonymousClass384) {
                    Integer numValueOf = Integer.valueOf(((AnonymousClass384) anonymousClass388).A00);
                    C31N c31n = new C31N("ModifiedToAllowlistedSize");
                    ((AnonymousClass434) c31n).A00 = uriA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c31n.A00 = numValueOf;
                    c31l = c31n;
                } else {
                    if (!(anonymousClass388 instanceof AnonymousClass386)) {
                        throw C18N.A16();
                    }
                    C31L c31l2 = new C31L("ModifiedQuality");
                    ((AnonymousClass434) c31l2).A00 = uriA01;
                    c31l = c31l2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c31l;
            }
            str = "No ctp found";
        }
        return C2CV.A00(null, str);
    }

    private final C3Cv A06(String str) {
        Object next;
        String value;
        if (!this.A00.A0W) {
            return A07(str);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = AbstractC18130li.A0N(str, new String[]{"_"}, 0).iterator();
        while (it.hasNext()) {
            InterfaceC76593fb interfaceC76593fbA00 = C3M2.A00(AnonymousClass001.A0h(it));
            if (interfaceC76593fbA00 == null) {
                return null;
            }
            arrayListA0t.add(interfaceC76593fbA00);
        }
        Iterator it2 = arrayListA0t.iterator();
        do {
            next = null;
            if (!it2.hasNext()) {
                break;
            }
            next = it2.next();
        } while (!(next instanceof C3VX));
        InterfaceC76593fb interfaceC76593fb = (InterfaceC76593fb) next;
        if (interfaceC76593fb == null || (value = interfaceC76593fb.getValue()) == null) {
            return null;
        }
        return A07(value);
    }

    private final C3Cv A07(String str) {
        Integer num;
        AnonymousClass431 anonymousClass431A02 = A02(str, C3G2.A02);
        if (anonymousClass431A02 == null) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == 'p') {
            num = C0RG.A01;
        } else {
            if (cCharAt != 's') {
                return null;
            }
            num = C0RG.A00;
        }
        C24750yX.A0G(num, 1);
        C3Cv c3Cv = new C3Cv();
        c3Cv.A01 = num;
        c3Cv.A00 = anonymousClass431A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c3Cv;
    }

    private final Integer A08(AnonymousClass431 anonymousClass431, String str) {
        float fMax;
        C3Cv c3CvA06 = A06(str);
        if (c3CvA06 == null) {
            return null;
        }
        AnonymousClass431 anonymousClass4312 = c3CvA06.A00;
        float f = anonymousClass4312.A00;
        float f2 = anonymousClass431.A00;
        float f3 = f / f2;
        float f4 = anonymousClass4312.A01;
        float f5 = anonymousClass431.A01;
        float f6 = f4 / f5;
        int iIntValue = c3CvA06.A01.intValue();
        if (iIntValue == 1) {
            fMax = Math.max(f6, f3);
        } else {
            if (iIntValue != 0) {
                throw AbstractC10760Rg.A04("Invalid scale mode: ", str);
            }
            fMax = Math.min(f6, f3);
        }
        return Integer.valueOf(Math.max((int) (f5 * fMax), (int) (f2 * fMax)));
    }

    private final Long A09(Uri uri) {
        Map map;
        C26091CRk c26091CRk;
        Integer num;
        Map map2;
        C26091CRk c26091CRk2;
        Integer num2;
        Long lA0b = null;
        if (!C2B6.A04()) {
            String strA0B = A0B(uri);
            if (strA0B == null || (map2 = (Map) this.A00.A0I.getValue()) == null || (c26091CRk2 = (C26091CRk) map2.get(strA0B)) == null || (num2 = c26091CRk2.A00) == null) {
                return null;
            }
            return C18O.A0b(num2);
        }
        C2B6.A03("getLowScanNumberBasedOnScanProfile");
        try {
            String strA0B2 = A0B(uri);
            if (strA0B2 != null && (map = (Map) this.A00.A0I.getValue()) != null && (c26091CRk = (C26091CRk) map.get(strA0B2)) != null && (num = c26091CRk.A00) != null) {
                lA0b = C18O.A0b(num);
            }
            return lA0b;
        } finally {
            C2B6.A02();
        }
    }

    public static final String A0A(Uri uri) {
        int iA04;
        int iA042;
        List<String> pathSegments = uri.getPathSegments();
        C24750yX.A0C(pathSegments);
        String str = (String) AbstractC12100Xa.A0a(pathSegments, 1);
        if (str == null || 0 >= str.length()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (Character.valueOf(cCharAt) == null || cCharAt != 't' || (iA04 = AbstractC18130li.A04(str, '.', 0)) == -1 || (iA042 = AbstractC18130li.A04(str, '-', iA04)) == -1) {
            return null;
        }
        return C24750yX.A05(str, iA04 + 1, iA042);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x005b A[EDGE_INSN: B:41:0x005b->B:25:0x005b BREAK  A[LOOP:1: B:20:0x0045->B:43:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A0B(Uri uri) {
        List listA0w;
        boolean z;
        Iterator it;
        String queryParameter = uri.getQueryParameter("stp");
        String str = null;
        if (queryParameter != null && (!((z = (listA0w = C18O.A0w(queryParameter, "_", 0)) instanceof Collection)) || !listA0w.isEmpty())) {
            for (Object obj : listA0w) {
                if (C24750yX.areEqual(obj, "dst-jpg") || C24750yX.areEqual(obj, "dst-jpegr")) {
                    if (z && listA0w.isEmpty()) {
                        it = listA0w.iterator();
                        while (true) {
                            if (it.hasNext()) {
                            }
                        }
                        str = str;
                        if (str != null) {
                            break;
                        }
                    } else {
                        for (Object obj2 : listA0w) {
                            if (C24750yX.areEqual(obj2, "tt8")) {
                                break;
                            }
                            if (C24750yX.areEqual(obj2, "tt9")) {
                                return null;
                            }
                        }
                        it = listA0w.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (C3G2.A00.A08((String) next)) {
                                str = next;
                                break;
                            }
                        }
                        str = str;
                        if (str != null) {
                            return "e10";
                        }
                    }
                }
            }
        }
        return str;
    }

    private final boolean A0C(Uri uri) {
        String queryParameter;
        C3Cv c3CvA06;
        AnonymousClass431 anonymousClass431;
        long j = this.A00.A09;
        return j <= 0 || !((queryParameter = uri.getQueryParameter("ctp")) == null || (c3CvA06 = A06(queryParameter)) == null || (anonymousClass431 = c3CvA06.A00) == null || (((long) anonymousClass431.A01) < j && ((long) anonymousClass431.A00) < j));
    }

    public final Uri A0D(Uri uri) {
        String queryParameter;
        String queryParameter2;
        AnonymousClass431 anonymousClass431A02;
        Integer numA08;
        Object next;
        int iIntValue;
        C24750yX.A0G(uri, 0);
        if (!uri.isHierarchical() || (queryParameter = uri.getQueryParameter("ctp")) == null || (queryParameter2 = uri.getQueryParameter("cstp")) == null || (anonymousClass431A02 = A02(queryParameter2, C3G2.A01)) == null || (numA08 = A08(anonymousClass431A02, queryParameter)) == null) {
            return uri;
        }
        int iIntValue2 = numA08.intValue();
        C2CL c2cl = this.A00;
        List list = c2cl.A0G;
        if (list.isEmpty()) {
            return uri;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (AnonymousClass001.A01(next) >= iIntValue2 * (1.0d - c2cl.A01)) {
                break;
            }
        }
        Number number = (Number) next;
        if (number == null || iIntValue2 == (iIntValue = number.intValue()) || iIntValue > Math.max(anonymousClass431A02.A01, anonymousClass431A02.A00)) {
            return uri;
        }
        C4IM c4imA05 = A05(uri, new AnonymousClass384(C0RG.A00, iIntValue), this, false);
        return c4imA05 instanceof AnonymousClass434 ? ((AnonymousClass434) c4imA05).A00 : uri;
    }

    @Override // p000X.InterfaceC876446e
    public Uri AD7(Uri uri, C1075553i c1075553i) {
        if (uri == null) {
            return null;
        }
        AnonymousClass431 anonymousClass431 = new AnonymousClass431(c1075553i.A01, c1075553i.A00);
        C4IM c4imA04 = A04(uri, c1075553i.A02, c1075553i.A03, anonymousClass431, 0, false);
        if (c4imA04 instanceof AnonymousClass434) {
            return ((AnonymousClass434) c4imA04).A00;
        }
        if ((c4imA04 instanceof C5YZ) || (c4imA04 instanceof C2CV)) {
            return uri;
        }
        if ((c4imA04 instanceof C31P) || (c4imA04 instanceof AnonymousClass433)) {
            return null;
        }
        throw C18N.A16();
    }

    @Override // p000X.InterfaceC876446e
    public C4IM BkR(Uri uri, ContextChain contextChain, C1075553i c1075553i, Object obj) {
        C4IM c4imA03;
        String strA0A;
        String strA0A2;
        if (!C2B6.A00().Bc3()) {
            C2CL c2cl = this.A00;
            Set set = c2cl.A0H;
            if ((!set.isEmpty()) && (strA0A2 = A0A(uri)) != null && set.contains(strA0A2)) {
                return new C2CV("fbtype blocked", null);
            }
            return c2cl.A0J ? new C2CV("Dry run", null) : A03(uri, contextChain, c1075553i, obj);
        }
        C2B6.A03("modifyNetworkUriForNetworkFetcher");
        try {
            C2CL c2cl2 = this.A00;
            Set set2 = c2cl2.A0H;
            if ((!set2.isEmpty()) && (strA0A = A0A(uri)) != null && set2.contains(strA0A)) {
                c4imA03 = new C2CV("fbtype blocked", null);
            } else {
                c4imA03 = A03(uri, contextChain, c1075553i, obj);
                if (c2cl2.A0J) {
                    c4imA03 = new C2CV("Dry run", null);
                }
            }
            return c4imA03;
        } finally {
            C2B6.A02();
        }
    }

    @Override // p000X.InterfaceC876446e
    public Uri BkT(Uri uri, Object obj) {
        C2CL c2cl = this.A00;
        if (c2cl.A0P || c2cl.A0O) {
            boolean z = c2cl.A0X;
            C2CO c2co = this.A01;
            if (z) {
                if (c2co.A03(uri, obj)) {
                    return A0D(uri);
                }
            } else if (c2co.A00.A0m && c2co.A03(uri, obj)) {
                return C2CO.A00(uri, new C70183Jr(String.valueOf(obj)), c2co);
            }
        }
        return uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b5  */
    @Override // p000X.InterfaceC876446e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C4IM BkV(ContextChain contextChain, InterfaceC84623wX interfaceC84623wX, AnonymousClass431 anonymousClass431, InterfaceC165267ne interfaceC165267ne, Object obj) {
        boolean z;
        boolean zContains;
        String str;
        C2CP c2cp;
        boolean zContains2;
        boolean zAreEqual;
        String str2;
        C111735Lq c111735Lq;
        C24750yX.A0G(interfaceC165267ne, 0);
        C2CL c2cl = this.A00;
        if (c2cl.A0g) {
            str2 = "Variation";
        } else {
            Uri uriAsZ = interfaceC165267ne.AsZ();
            AnonymousClass432 anonymousClass432 = (!(interfaceC165267ne instanceof C111735Lq) || (c111735Lq = (C111735Lq) interfaceC165267ne) == null) ? AnonymousClass432.A02 : c111735Lq.A01;
            if (c2cl.A0P || c2cl.A0O) {
                if (c2cl.A0Q) {
                    Object objA0G = obj;
                    if (obj != null) {
                        if (obj instanceof String) {
                            zAreEqual = C24750yX.areEqual(objA0G, "BloksImageComponent");
                            if (zAreEqual) {
                                this.A01.A01(uriAsZ);
                                return A03;
                            }
                        } else if (obj instanceof CallerContext) {
                            objA0G = ((CallerContext) objA0G).A0G();
                            zAreEqual = C24750yX.areEqual(objA0G, "BloksImageComponent");
                            if (zAreEqual) {
                            }
                        } else {
                            zAreEqual = obj instanceof C140046gx;
                            if (zAreEqual) {
                            }
                        }
                    }
                }
                if (c2cl.A0R && (obj instanceof CallerContext) && C24750yX.areEqual(((CallerContext) obj).A0G(), AbstractC36434HSp.A00(197))) {
                    this.A01.A01(uriAsZ);
                    return A04;
                }
                if (!c2cl.A0E(contextChain, C0RG.A00, obj)) {
                    this.A01.A01(uriAsZ);
                    return A02;
                }
                C4IM c4imA04 = A04(uriAsZ, interfaceC84623wX, anonymousClass432, anonymousClass431, 0, false);
                boolean z2 = c2cl.A0u;
                boolean z3 = c4imA04 instanceof AnonymousClass434;
                if (z3) {
                    z = C24750yX.areEqual(((AnonymousClass434) c4imA04).A00, uriAsZ) ? false : true;
                }
                if (!z2) {
                    C2CO c2co = this.A01;
                    if (z) {
                        C78223kF c78223kF = c2co.A04;
                        if (c78223kF != null) {
                            synchronized (c78223kF) {
                                c78223kF.A01.add(uriAsZ);
                            }
                        }
                    } else {
                        c2co.A01(uriAsZ);
                    }
                }
                Integer numA01 = c4imA04.A01();
                if (numA01 != null) {
                    this.A01.A02(uriAsZ, numA01.intValue());
                }
                C2CO c2co2 = this.A01;
                if (c2co2.A00.A0E(contextChain, C0RG.A0C, obj) && (c2cp = c2co2.A02) != null) {
                    synchronized (c2cp) {
                        zContains2 = c2cp.A00.contains(uriAsZ);
                    }
                    if (zContains2) {
                        c2co2.A01(uriAsZ);
                        final String strValueOf = z3 ? String.valueOf(C24750yX.areEqual(((AnonymousClass434) c4imA04).A00, uriAsZ)) : c4imA04.toString();
                        return new C4IM(strValueOf) { // from class: X.31P
                            public final String A00;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(AbstractC10760Rg.A0Z("FallbackToMbpMemoryCache(", strValueOf));
                                C24750yX.A0G(strValueOf, 1);
                                this.A00 = strValueOf;
                            }

                            @Override // p000X.C4IM
                            public Integer A01() {
                                return null;
                            }

                            public boolean equals(Object obj2) {
                                return this == obj2 || ((obj2 instanceof C31P) && C24750yX.areEqual(this.A00, ((C31P) obj2).A00));
                            }

                            public int hashCode() {
                                return this.A00.hashCode();
                            }

                            @Override // p000X.C4IM
                            public String toString() {
                                return AbstractC10760Rg.A0a("FallbackToMbpMemoryCache(isBestSize=", this.A00, ')');
                            }
                        };
                    }
                }
                if (z3) {
                    if (!c2cl.A0d) {
                        C78203kD c78203kD = c2co2.A01;
                        if (c78203kD != null) {
                            synchronized (c78203kD) {
                                zContains = c78203kD.A01.contains(uriAsZ);
                            }
                            str = zContains ? "URI blocklisted" : "Dry run";
                        }
                    }
                    return C2CV.A00(numA01, str);
                }
                if (z2) {
                    if (!z) {
                        c2co2.A01(uriAsZ);
                        return c4imA04;
                    }
                    C78223kF c78223kF2 = c2co2.A04;
                    if (c78223kF2 != null) {
                        synchronized (c78223kF2) {
                            c78223kF2.A01.add(uriAsZ);
                        }
                    }
                }
                return c4imA04;
            }
            str2 = "SmartFetchUriModifier";
        }
        return new AnonymousClass433(AbstractC10760Rg.A0Z("Disabled:", str2));
    }
}
