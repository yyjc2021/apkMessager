package com.facebook.fbpay.hub.form.api;

import android.content.Context;
import android.util.SparseArray;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.fbpay.deviceinfo.diinterfaces.BlueDeviceInfoProvider;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.util.concurrent.SettableFuture;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p000X.AbstractC104534v3;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC36438HSt;
import p000X.AbstractC42681u7;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44812L6r;
import p000X.AbstractC44813L6s;
import p000X.AbstractC44814L6t;
import p000X.AbstractC47414Mhj;
import p000X.AbstractC47415Mhk;
import p000X.AbstractC48467N6h;
import p000X.AbstractC63382tr;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass469;
import p000X.C03R;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C18170lm;
import p000X.C18N;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C29009Dkz;
import p000X.C29026Dlo;
import p000X.C45244Laa;
import p000X.C45245Lab;
import p000X.C46905MVr;
import p000X.C49866O1s;
import p000X.C58472je;
import p000X.C5RA;
import p000X.C95914eP;
import p000X.EZI;
import p000X.InterfaceC09350Kg;
import p000X.LaZ;
import p000X.M7S;
import p000X.MRZ;
import p000X.N0O;
import p000X.NCU;
import p000X.NGW;
import p000X.NHT;
import p000X.NHU;
import p000X.NKp;
import p000X.NM4;
import p000X.NOo;

/* loaded from: classes9.dex */
public final class FBCreditCardFormApi {
    public Context A00;
    public FbUserSession A01;
    public FbW3CGraphApi A02;
    public C5RA A03;
    public LaZ A04;
    public C45244Laa A05;
    public C45245Lab A06;
    public AnonymousClass469 A07;
    public String A08;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0142 A[PHI: r9
      0x0142: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:91:0x013e, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C58472je A00(SparseArray sparseArray, FBCreditCardFormApi fBCreditCardFormApi, boolean z) {
        List listA0M;
        String strA0w;
        String strA0w2;
        Object obj;
        String string;
        Object obj2;
        String string2;
        Object obj3;
        String string3;
        Object obj4;
        String string4;
        Object obj5;
        String string5;
        Object obj6;
        String string6;
        String strA0r;
        Object obj7 = sparseArray.get(2);
        String country = null;
        if (obj7 != null && (string6 = obj7.toString()) != null && (strA0r = AbstractC93744aC.A0r(string6)) != null && !AbstractC18130li.A0Q(strA0r)) {
            listA0M = AbstractC18130li.A0M(strA0r, new char[]{' '}, 0);
            if (listA0M != null && !listA0M.isEmpty()) {
                strA0w = C18N.A0w(listA0M, 0);
            }
            strA0w2 = listA0M.size() <= 1 ? C18N.A0w(listA0M, 1) : null;
            obj = sparseArray.get(5);
            if (obj != null || (string = obj.toString()) == null || AbstractC18130li.A0Q(string)) {
                string = null;
            }
            obj2 = sparseArray.get(6);
            if (obj2 != null || (string2 = obj2.toString()) == null || AbstractC18130li.A0Q(string2)) {
                string2 = null;
            }
            obj3 = sparseArray.get(7);
            if (obj3 != null || (string3 = obj3.toString()) == null || AbstractC18130li.A0Q(string3)) {
                string3 = null;
            }
            obj4 = sparseArray.get(8);
            if (obj4 != null || (string4 = obj4.toString()) == null || AbstractC18130li.A0Q(string4)) {
                string4 = null;
            }
            obj5 = sparseArray.get(9);
            if (obj5 != null || (string5 = obj5.toString()) == null || AbstractC18130li.A0Q(string5)) {
                string5 = null;
            }
            obj6 = sparseArray.get(10);
            if (obj6 instanceof Country) {
                Object obj8 = sparseArray.get(21);
                if (obj8 != null && (obj8 instanceof String)) {
                    country = obj8.toString();
                }
                if (z && (country == null || AbstractC18130li.A0Q(country))) {
                    country = Locale.getDefault().getCountry();
                    if (C18N.A1V(C1DO.A0A, AbstractC93744aC.A0L(BlueFBPayGatingProvider.A00(fBCreditCardFormApi.A00).A00), 36310512530948509L)) {
                        C24750yX.A0F(country);
                        if (AbstractC18130li.A0Q(country)) {
                            country = "US";
                        }
                    }
                }
            } else {
                country = LocaleMember.A01((LocaleMember) obj6);
            }
            C58472je c58472jeA0H = AbstractC22352AkD.A0H(18);
            if (strA0w != null) {
                c58472jeA0H.A0A("first_name", strA0w);
            }
            if (strA0w2 != null) {
                c58472jeA0H.A0A("last_name", strA0w2);
            }
            if (string != null) {
                c58472jeA0H.A0A("street1", string);
            }
            if (string2 != null) {
                c58472jeA0H.A0A("street2", string2);
            }
            if (string3 != null) {
                c58472jeA0H.A0A(ServerW3CShippingAddressConstants.CITY, string3);
            }
            if (string4 != null) {
                c58472jeA0H.A0A("state", string4);
            }
            if (string5 != null) {
                c58472jeA0H.A0A(ServerW3CShippingAddressConstants.POSTAL_CODE, string5);
            }
            if (country != null) {
                c58472jeA0H.A0A("country_code", country);
            }
            return c58472jeA0H;
        }
        listA0M = null;
        strA0w = null;
        if (listA0M != null) {
            if (listA0M.size() <= 1) {
            }
        }
        obj = sparseArray.get(5);
        if (obj != null) {
            string = null;
        }
        obj2 = sparseArray.get(6);
        if (obj2 != null) {
            string2 = null;
        }
        obj3 = sparseArray.get(7);
        if (obj3 != null) {
            string3 = null;
        }
        obj4 = sparseArray.get(8);
        if (obj4 != null) {
            string4 = null;
        }
        obj5 = sparseArray.get(9);
        if (obj5 != null) {
            string5 = null;
        }
        obj6 = sparseArray.get(10);
        if (obj6 instanceof Country) {
        }
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(18);
        if (strA0w != null) {
        }
        if (strA0w2 != null) {
        }
        if (string != null) {
        }
        if (string2 != null) {
        }
        if (string3 != null) {
        }
        if (string4 != null) {
        }
        if (string5 != null) {
        }
        if (country != null) {
        }
        return c58472jeA0H2;
    }

    public static final EZI A01(SparseArray sparseArray, FBCreditCardFormApi fBCreditCardFormApi) {
        String string;
        String strA0r;
        Object obj = sparseArray.get(22);
        EZI ezi = new EZI(0);
        C03R c03rA04 = A04(AbstractC44814L6t.A0k(sparseArray, 14));
        String strA0k = AbstractC44814L6t.A0k(sparseArray, 15);
        String strA0k2 = AbstractC44814L6t.A0k(sparseArray, 13);
        C24750yX.A0G(strA0k2, 0);
        String strA15 = AbstractC44812L6r.A15(strA0k2, "\\s+");
        C24750yX.A0G(strA15, 0);
        String strA152 = AbstractC44812L6r.A15(strA15, "\\s+");
        String strA05 = strA152.length() < 6 ? null : C24750yX.A05(strA152, 0, 6);
        String strA153 = AbstractC44812L6r.A15(strA15, "\\s+");
        int length = strA153.length();
        String strA18 = length < 4 ? null : AbstractC93734aB.A18(strA153, length - 4);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", strA15);
        ezi.A06(c58472jeA0H, "credit_card_number");
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
        c58472jeA0H2.A0A("sensitive_string_value", strA18);
        ezi.A06(c58472jeA0H2, "credit_card_last_4");
        C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(97);
        c58472jeA0H3.A0A("sensitive_string_value", strA05);
        ezi.A06(c58472jeA0H3, "credit_card_first_6");
        ezi.A0A("expiry_month", (String) c03rA04.first);
        ezi.A0A("expiry_year", (String) c03rA04.second);
        C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(97);
        c58472jeA0H4.A0A("sensitive_string_value", strA0k);
        ezi.A06(c58472jeA0H4, "csc");
        AbstractC44813L6s.A11(ezi, fBCreditCardFormApi.A08);
        ezi.A0A("logging_id", String.valueOf(obj));
        ezi.A06(A00(sparseArray, fBCreditCardFormApi, true), "billing_address");
        Object obj2 = sparseArray.get(2);
        if (obj2 != null && (string = obj2.toString()) != null && (strA0r = AbstractC93744aC.A0r(string)) != null && !AbstractC18130li.A0Q(strA0r)) {
            ezi.A0A("cardholder_name", strA0r);
        }
        return ezi;
    }

    public static final SettableFuture A02(SparseArray sparseArray, FBCreditCardFormApi fBCreditCardFormApi) {
        LiveData liveDataA00;
        String string;
        String strA0r;
        C03R c03rA04 = A04(AbstractC44814L6t.A0k(sparseArray, 14));
        String strA0k = AbstractC44814L6t.A0k(sparseArray, 15);
        String strA0k2 = AbstractC44814L6t.A0k(sparseArray, 13);
        C24750yX.A0G(strA0k2, 0);
        String strA15 = AbstractC44812L6r.A15(strA0k2, "\\s+");
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("expiry_month", c03rA04.first);
        linkedHashMapA10.put("expiry_year", c03rA04.second);
        String packageName = C95914eP.A00().A00.getPackageName();
        C24750yX.A0C(packageName);
        linkedHashMapA10.put("app_id", packageName);
        Context context = fBCreditCardFormApi.A00;
        linkedHashMapA10.put("device_id", BlueDeviceInfoProvider.A00(context).A00());
        linkedHashMapA10.put("csc", strA0k);
        linkedHashMapA10.put("credit_card", strA15);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.add("csc");
        hashSetA0x.add("credit_card");
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("session_id", AbstractC104534v3.A01());
        String str = fBCreditCardFormApi.A08;
        mapA0w.put("flow_name", str);
        mapA0w.put("ptt_generation_type", "legacy");
        mapA0w.put("ptt_operation", "ADD_CARD");
        Object obj = sparseArray.get(2);
        if (obj != null && (string = obj.toString()) != null && (strA0r = AbstractC93744aC.A0r(string)) != null && !AbstractC18130li.A0Q(strA0r)) {
            linkedHashMapA10.put("cardholder_name", strA0r);
        }
        N0O n0oA0A = C95914eP.A0A();
        C24750yX.A0C(n0oA0A);
        NCU ncuA0D = C95914eP.A0D();
        C24750yX.A0C(ncuA0D);
        if (C18N.A1X(AbstractC93744aC.A0L(BlueFBPayGatingProvider.A00(context).A00), 36324788985943956L)) {
            mapA0w.put("ptt_generation_type", "modular");
            NGW ngw = new NGW(null, null, null, str, null, mapA0w, false);
            LinkedHashMap linkedHashMapA102 = AbstractC36438HSt.A10(linkedHashMapA10);
            Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
            while (itA10.hasNext()) {
                Map.Entry entryA0z = AbstractC44810L6p.A0z(itA10);
                Object key = entryA0z.getKey();
                Object value = entryA0z.getValue();
                AbstractC44810L6p.A1J(value);
                linkedHashMapA102.put(key, value);
            }
            liveDataA00 = AbstractC48467N6h.A00(context, ngw, "ADD_CARD", linkedHashMapA102, hashSetA0x);
        } else {
            NM4 nm4 = n0oA0A.A01;
            C24750yX.A0C(nm4);
            MRZ mrz = new MRZ();
            mrz.A00 = linkedHashMapA10;
            mrz.A01 = hashSetA0x;
            C46905MVr c46905MVrA00 = AbstractC47415Mhk.A00(NHT.A00(new C49866O1s(nm4), C18170lm.A00), mrz, "ADD_CARD", null, null, null, null, mapA0w, null);
            NOo nOoA00 = BlueFBPayGatingProvider.A00(context);
            C24750yX.A0C(nOoA00);
            M7S m7sA02 = NHU.A02(nOoA00, n0oA0A, ncuA0D, c46905MVrA00);
            NKp.A03(m7sA02);
            liveDataA00 = ((NKp) m7sA02).A03;
            C24750yX.A0F(liveDataA00);
        }
        return AbstractC47414Mhj.A00(liveDataA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(SparseArray sparseArray, FbUserSession fbUserSession, FBCreditCardFormApi fBCreditCardFormApi, String str, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(17, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(fBCreditCardFormApi, interfaceC09350Kg, 17);
            }
        }
        Object objA00 = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
            C29026Dlo c29026Dlo = new C29026Dlo(fBCreditCardFormApi, sparseArray, fbUserSession, str, null, 0);
            c29009Dkz.A00 = 1;
            objA00 = AbstractC42681u7.A00(c29009Dkz, abstractC63382trA14, c29026Dlo);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C24750yX.A0E(objA00);
        return objA00;
    }

    public static final C03R A04(String str) {
        String strA0F = AbstractC18130li.A0F(C24750yX.A05(str, 0, 2), 2);
        String strA0F2 = AbstractC18130li.A0F(AbstractC93734aB.A18(str, 2), 2);
        C24750yX.A0G(strA0F2, 0);
        return C18N.A17(strA0F, AbstractC10760Rg.A0Z("20", strA0F2));
    }
}
