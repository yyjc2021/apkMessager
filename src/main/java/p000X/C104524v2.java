package p000X;

import android.content.Context;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.GooglePlayServicesUtil;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4v2 */
/* loaded from: classes4.dex */
public final class C104524v2 {
    public String A00;
    public String A01;
    public final Context A02;
    public final InterfaceC12540aG A03;
    public final String A04;
    public final C104494uz A05;
    public final String A06;

    public C104524v2(Context context, InterfaceC12540aG interfaceC12540aG, C104494uz c104494uz) {
        String installerPackageName;
        C24750yX.A0G(interfaceC12540aG, 1);
        C24750yX.A0G(c104494uz, 3);
        C24750yX.A0C(context.getPackageName());
        this.A03 = interfaceC12540aG;
        this.A02 = context;
        this.A05 = c104494uz;
        this.A04 = AbstractC104534v3.A01();
        try {
            Context context2 = this.A02;
            installerPackageName = context2.getPackageManager().getInstallerPackageName(context2.getPackageName());
            if (installerPackageName == null) {
                installerPackageName = "";
            }
        } catch (IllegalArgumentException unused) {
            installerPackageName = XplatRemoteAsset.UNKNOWN;
        }
        this.A06 = installerPackageName;
    }

    public static final C152997Dk A00(Pj4 pj4, C104524v2 c104524v2, Boolean bool, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        Long lA0g;
        Long lA0g2;
        C152997Dk c152997Dk = new C152997Dk();
        c152997Dk.A01(Pj3.A02, "dcp_flow");
        c152997Dk.A01(pj4, "dcp_sub_flow");
        A07(c152997Dk);
        A08(c152997Dk);
        c152997Dk.A01(EnumC40049IzP.IAP_CHECKOUT, AbstractC44809L6o.A00(11));
        A09(c152997Dk, c104524v2);
        if (str != null) {
            c152997Dk.A07("external_transaction_id", str);
        }
        if (bool != null) {
            c152997Dk.A03("is_retry", bool);
        }
        if (str2 != null) {
            c152997Dk.A07("external_product_id", str2);
        }
        if (str3 != null && (lA0g2 = AbstractC18180ln.A0g(str3)) != null) {
            c152997Dk.A06("payee_id", lA0g2);
        }
        if (str4 != null && (lA0g = AbstractC18180ln.A0g(str4)) != null) {
            c152997Dk.A06("product_id", lA0g);
        }
        if (str5 != null) {
            c152997Dk.A06("quote_id", C18O.A0c(str5));
        }
        if (str8 != null && str8.length() != 0) {
            c152997Dk.A06("internal_transaction_id", C18O.A0c(str8));
        }
        if (str6 != null) {
            c152997Dk.A07("currency_amount", str6);
        }
        if (str7 != null) {
            c152997Dk.A07("currency_code", str7);
        }
        return c152997Dk;
    }

    public static String A01(C104524v2 c104524v2) {
        String str = c104524v2.A01;
        return str == null ? c104524v2.A04 : str;
    }

    public static LinkedHashMap A02(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, C104524v2 c104524v2, Map map) {
        c62112rg.A5q(anonymousClass088, "product_type");
        c62112rg.A7h(abstractC09640Lv, "event_payload");
        return C05A.A05(map, c104524v2.A0H());
    }

    public static final LinkedHashMap A03(C104524v2 c104524v2, InterfaceC50513OWf interfaceC50513OWf, C7TU c7tu, boolean z) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (c7tu != null) {
            String str = c7tu.A02().A01;
            linkedHashMapA10.put("external_transaction_id", c7tu.A06());
            linkedHashMapA10.put("external_product_id", c7tu.A0A());
            linkedHashMapA10.put("external_purchase_time", AbstractC10760Rg.A0W("", c7tu.A01()));
            linkedHashMapA10.put("external_purchase_signature", c7tu.A09());
            linkedHashMapA10.put("developer_payload", c7tu.A05());
            linkedHashMapA10.put("external_purchase_token", c7tu.A08());
            AbstractC93744aC.A1P(MJX.A0L.value, z, linkedHashMapA10);
            linkedHashMapA10.put(MJX.A0Y.value, A01(c104524v2));
            if (str != null && !AbstractC18130li.A0Q(str)) {
                linkedHashMapA10.put(MJX.A0W.value, str);
            }
        }
        if (interfaceC50513OWf != null) {
            MGn mGnBAn = interfaceC50513OWf.BAn();
            String strAip = interfaceC50513OWf.Aip();
            C24750yX.A0G(strAip, 2);
            AbstractC48715NMr.A00(mGnBAn, strAip, linkedHashMapA10);
        }
        return linkedHashMapA10;
    }

    public static final LinkedHashMap A04(InterfaceC50513OWf interfaceC50513OWf, Collection collection) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        linkedHashMapA10.put("item_count", String.valueOf(collection.size()));
        int i = 0;
        for (Object obj : collection) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C7TU c7tu = (C7TU) obj;
            String strA0i = AbstractC10760Rg.A0i("item_", "_external_transaction_id", i);
            String strA06 = c7tu.A06();
            linkedHashMapA10.put(strA0i, strA06);
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_external_product_id", i), c7tu.A0A());
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_external_purchase_time", i), AbstractC10760Rg.A0W("", c7tu.A01()));
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_external_purchase_signature", i), c7tu.A09());
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_developer_payload", i), c7tu.A05());
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_external_purchase_token", i), c7tu.A08());
            linkedHashMapA10.put(AbstractC10760Rg.A0i("item_", "_request_id", i), strA06);
            i = i2;
        }
        AbstractC48715NMr.A01(interfaceC50513OWf, linkedHashMapA10);
        return linkedHashMapA10;
    }

    public static void A05(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C56332fO c56332fO, C104524v2 c104524v2, Map map) {
        c56332fO.A08(anonymousClass088, "product_type");
        c56332fO.A09(abstractC09640Lv, "event_payload");
        c56332fO.A0G(C05A.A05(map, c104524v2.A0H()));
    }

    public static void A06(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, C104524v2 c104524v2, Map map) {
        c62112rg.A5q(anonymousClass088, "product_type");
        c62112rg.A7h(abstractC09640Lv, "event_payload");
        c62112rg.A6Z("extra_data", C05A.A05(map, c104524v2.A0H()));
        String str = MKL.ANDROID.mValue;
        C24750yX.A0C(str);
        c62112rg.A7f("platform", str);
        c62112rg.A6X("actual_event_time", Long.valueOf(System.currentTimeMillis()));
        c62112rg.Beo();
    }

    public static void A07(AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A07("app", "FACEBOOK");
        abstractC09640Lv.A07("app_bundle_id", "com.facebook.orca");
    }

    public static void A08(AbstractC09640Lv abstractC09640Lv) {
        abstractC09640Lv.A05("dcp_platform", 71);
    }

    public static void A09(AbstractC09640Lv abstractC09640Lv, C104524v2 c104524v2) {
        String str = c104524v2.A00;
        if (str != null) {
            abstractC09640Lv.A07("iap_store_country", str);
        }
    }

    private final C152977Di A0C(EnumC46653MKf enumC46653MKf, Long l, String str) {
        long jCurrentTimeMillis;
        C152977Di c152977Di = new C152977Di();
        c152977Di.A01(Pj3.A02, "dcp_flow");
        A08(c152977Di);
        c152977Di.A07("app", "FACEBOOK");
        if (l != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - l.longValue();
        } else {
            jCurrentTimeMillis = 0;
        }
        c152977Di.A06("latency_ms", Long.valueOf(jCurrentTimeMillis));
        c152977Di.A01(enumC46653MKf, "dcp_external_api_name");
        A09(c152977Di, this);
        if (str != null) {
            c152977Di.A07("external_product_id", str);
        }
        return c152977Di;
    }

    public final C152957Dg A0A(List list, long j) {
        String strA0j = C18O.A0j(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, list, null);
        C152957Dg c152957Dg = new C152957Dg();
        c152957Dg.A01(Pj3.A01, "dcp_flow");
        A08(c152957Dg);
        c152957Dg.A03("is_retry", false);
        c152957Dg.A01(Pj4.A03, "dcp_sub_flow");
        A07(c152957Dg);
        c152957Dg.A07("external_product_id", strA0j);
        c152957Dg.A06("latency_ms", Long.valueOf(j));
        String str = this.A00;
        if (str != null) {
            c152957Dg.A07("iap_store_country", str);
        }
        return c152957Dg;
    }

    public final C152967Dh A0B(Boolean bool, String str, String str2, String str3, String str4, String str5, String str6) {
        Long lA0g;
        Long lA0g2;
        C152967Dh c152967Dh = new C152967Dh();
        c152967Dh.A01(Pj3.A02, "dcp_flow");
        c152967Dh.A01(Pj4.A01, "dcp_sub_flow");
        A07(c152967Dh);
        A08(c152967Dh);
        A09(c152967Dh, this);
        if (str != null) {
            c152967Dh.A07("external_transaction_id", str);
        }
        if (bool != null) {
            c152967Dh.A03("is_retry", bool);
        }
        if (str2 != null) {
            c152967Dh.A07("external_product_id", str2);
        }
        if (str4 != null && (lA0g2 = AbstractC18180ln.A0g(str4)) != null) {
            c152967Dh.A06("payee_id", lA0g2);
        }
        if (str5 != null && (lA0g = AbstractC18180ln.A0g(str5)) != null) {
            c152967Dh.A06("product_id", lA0g);
        }
        if (str6 != null) {
            c152967Dh.A06("quote_id", C18O.A0c(str6));
        }
        if (str3 != null && str3.length() != 0) {
            c152967Dh.A06("internal_transaction_id", C18O.A0c(str3));
        }
        return c152967Dh;
    }

    public final C152987Dj A0D(BRR brr, Long l) {
        String str;
        C152987Dj c152987Dj = new C152987Dj();
        c152987Dj.A01(Pj3.A02, "dcp_flow");
        c152987Dj.A01(Pj4.A04, "dcp_sub_flow");
        A07(c152987Dj);
        c152987Dj.A06("latency_ms", Long.valueOf(l != null ? System.currentTimeMillis() - l.longValue() : 0L));
        A08(c152987Dj);
        A09(c152987Dj, this);
        if (brr != null) {
            String str2 = brr.A07;
            if (str2 != null) {
                c152987Dj.A07("external_product_id", str2);
            }
            String str3 = brr.A0B;
            if (str3 != null) {
                c152987Dj.A06("product_id", C18O.A0c(str3));
            }
            String str4 = brr.A09;
            if (str4 != null) {
                c152987Dj.A06("quote_id", C18O.A0c(str4));
            }
            C23962BSz c23962BSz = brr.A00;
            if (c23962BSz != null && (str = c23962BSz.A00) != null) {
                c152987Dj.A06("payee_id", C18O.A0c(str));
            }
        }
        return c152987Dj;
    }

    public final C153007Dl A0E(BRR brr) {
        Long lA0g;
        Long lA0g2;
        C153007Dl c153007Dl = new C153007Dl();
        c153007Dl.A01(Pj3.A02, "dcp_flow");
        c153007Dl.A03("is_retry", false);
        A07(c153007Dl);
        c153007Dl.A01(Pj4.A02, "dcp_sub_flow");
        c153007Dl.A07("external_product_id", brr.A07);
        A08(c153007Dl);
        A09(c153007Dl, this);
        String str = brr.A0B;
        if (str != null && (lA0g2 = AbstractC18180ln.A0g(str)) != null) {
            c153007Dl.A06("product_id", AbstractC93744aC.A0Y(lA0g2));
        }
        String str2 = brr.A09;
        if (str2 != null && (lA0g = AbstractC18180ln.A0g(str2)) != null) {
            c153007Dl.A06("quote_id", AbstractC93744aC.A0Y(lA0g));
        }
        return c153007Dl;
    }

    public final C153017Dm A0F(BRR brr) {
        Long lA0g;
        C153017Dm c153017Dm = new C153017Dm();
        c153017Dm.A01(Pj3.A02, "dcp_flow");
        c153017Dm.A03("is_retry", false);
        A07(c153017Dm);
        c153017Dm.A01(Pj4.A04, "dcp_sub_flow");
        c153017Dm.A07("external_product_id", brr.A07);
        A08(c153017Dm);
        A09(c153017Dm, this);
        String str = brr.A0B;
        if (str != null && (lA0g = AbstractC18180ln.A0g(str)) != null) {
            c153017Dm.A06("product_id", AbstractC93744aC.A0Y(lA0g));
        }
        return c153017Dm;
    }

    public final C153027Dn A0G(String str, String str2, String str3, String str4) {
        Long lA0g;
        Long lA0g2;
        C153027Dn c153027Dn = new C153027Dn();
        c153027Dn.A01(Pj3.A02, "dcp_flow");
        Boolean boolA0g = C18N.A0g();
        c153027Dn.A03("is_retry", boolA0g);
        A07(c153027Dn);
        c153027Dn.A01(Pj4.A04, "dcp_sub_flow");
        A08(c153027Dn);
        c153027Dn.A03("is_retry", boolA0g);
        A09(c153027Dn, this);
        if (str != null) {
            c153027Dn.A07("external_product_id", str);
        }
        if (str2 != null && (lA0g2 = AbstractC18180ln.A0g(str2)) != null) {
            c153027Dn.A06("payee_id", lA0g2);
        }
        if (str3 != null && (lA0g = AbstractC18180ln.A0g(str3)) != null) {
            c153027Dn.A06("product_id", lA0g);
        }
        if (str4 != null) {
            c153027Dn.A06("quote_id", C18O.A0c(str4));
        }
        return c153027Dn;
    }

    public final LinkedHashMap A0H() {
        C1BN.A0A();
        LinkedHashMap linkedHashMapA07 = C05A.A07(AbstractC93754aD.A1b("hydra", String.valueOf(C18N.A1X(C1CO.A08(), 36314262024495329L))));
        if (C18N.A1X(C104494uz.A00(), 36314262024102108L)) {
            linkedHashMapA07.put("installer", this.A06);
        }
        return linkedHashMapA07;
    }

    public LinkedHashMap A0I(String str, Map map, boolean z) {
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C7TU c7tu = (C7TU) entryA13.getKey();
            Object value = entryA13.getValue();
            LinkedHashMap linkedHashMapA04 = C05A.A04(A03(this, null, c7tu, z));
            linkedHashMapA04.put(MJX.A0U.value, str);
            if (value != null) {
                AbstractC93734aB.A1S(value, c7tu.A0A(), linkedHashMapA04);
            }
            linkedHashMapA10.put(c7tu.A08(), linkedHashMapA04);
        }
        return linkedHashMapA10;
    }

    public void A0J(EnumC46653MKf enumC46653MKf, InterfaceC50513OWf interfaceC50513OWf, Long l, String str, String str2, Map map) {
        AbstractC93754aD.A1L(enumC46653MKf, str);
        C152977Di c152977DiA0C = A0C(enumC46653MKf, l, str2);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1103));
        if (map == null) {
            map = C18N.A10();
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            c62112rgA0A.A5q(TIA.A01(str, str2), "product_type");
            c62112rgA0A.A7h(c152977DiA0C, "event_payload");
            c62112rgA0A.A7f("error_message", interfaceC50513OWf.Aip());
            c62112rgA0A.A7f(TraceFieldType.ErrorCode, interfaceC50513OWf.BAn().toString());
            c62112rgA0A.A6Z("extra_data", C05A.A05(map, A0H()));
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public void A0K(EnumC46653MKf enumC46653MKf, Long l, String str, String str2, Map map) {
        AbstractC93754aD.A1K(enumC46653MKf, str);
        C152977Di c152977DiA0C = A0C(enumC46653MKf, l, str2);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1105));
        if (map == null) {
            map = C18N.A10();
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(TIA.A01(str, str2), c152977DiA0C, c62112rgA0A, this, map);
        }
    }

    public void A0L(EnumC46653MKf enumC46653MKf, String str, String str2, Map map) {
        C24750yX.A0I(enumC46653MKf, str);
        C152977Di c152977DiA0C = A0C(enumC46653MKf, null, str2);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1104));
        if (map == null) {
            map = C18N.A10();
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(TIA.A01(str, str2), c152977DiA0C, c62112rgA0A, this, map);
        }
    }

    public void A0M(InterfaceC50513OWf interfaceC50513OWf, BRR brr, String str, String str2, String str3) {
        AbstractC93764aE.A13(brr, str, str2);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, "client_create_dcpprepayment_fail");
        C153007Dl c153007DlA0E = A0E(brr);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (str3 != null) {
            linkedHashMapA10.put(AbstractC156287Uo.A00(C0RG.A0N), str3);
        }
        String strValueOf = "META_IN_APP_PURCHASE__USER_PAYMENT_NOT_ALLOWED";
        if (interfaceC50513OWf != null) {
            MGn mGnBAn = interfaceC50513OWf.BAn();
            Integer numA01 = N6C.A01(mGnBAn);
            strValueOf = String.valueOf(numA01 != null ? Integer.valueOf(AbstractC157537aC.A00(numA01)) : null);
            StringBuilder sbA0n = AnonymousClass001.A0n(str2);
            sbA0n.append(' ');
            sbA0n.append(numA01 != null ? AbstractC157537aC.A01(numA01) : "");
            sbA0n.append(" Billing Response Code: ");
            sbA0n.append(mGnBAn.name());
            sbA0n.append(" Debugging Message:");
            str2 = AnonymousClass001.A0e(interfaceC50513OWf.Aip(), sbA0n);
        }
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            c62112rgA0A.A6Z("extra_data", A02(TIA.A00(str), c153007DlA0E, c62112rgA0A, this, linkedHashMapA10));
            c62112rgA0A.A7f("error_message", str2);
            c62112rgA0A.A7f(TraceFieldType.ErrorCode, strValueOf);
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public void A0N(InterfaceC50513OWf interfaceC50513OWf, String str, String str2, Map map) {
        if (map == null) {
            map = C05A.A0E();
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(map);
        linkedHashMapA04.put(MJX.A05.value, str);
        if (interfaceC50513OWf != null) {
            AbstractC48715NMr.A01(interfaceC50513OWf, linkedHashMapA04);
        } else {
            linkedHashMapA04.put(MJX.A07.value, "Server verification failed");
        }
        if (str2 != null) {
            linkedHashMapA04.put(MJX.A0A.value, str2);
        }
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMapA04);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMapA04), strA0Y);
        C152967Dh c152967DhA0B = A0B(Boolean.valueOf(C18O.A1W(linkedHashMapA04.remove(MJX.A0L.value), "true")), str2, strA0Y, str, AbstractC93764aE.A0Y(MJX.A0N, linkedHashMapA04), AbstractC93764aE.A0Y(MJX.A0R, linkedHashMapA04), AbstractC93764aE.A0Y(MJX.A0W, linkedHashMapA04));
        C62112rg c62112rgA0A = C18O.A0A(this.A03, "client_notify_dcpexternalconfirm_fail");
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(enumC56835SXyA01, c152967DhA0B, c62112rgA0A, this, linkedHashMapA04);
        }
    }

    public void A0O(InterfaceC50513OWf interfaceC50513OWf, Map map) {
        C24750yX.A0G(map, 1);
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        AbstractC48715NMr.A01(interfaceC50513OWf, linkedHashMap);
        A0V(linkedHashMap);
        if (interfaceC50513OWf.BAn() == MGn.A0E) {
            AbstractC157517aA.A01(this, linkedHashMap);
        } else {
            AbstractC157517aA.A00(this, linkedHashMap);
        }
    }

    public void A0P(BRR brr, String str) {
        LinkedHashMap linkedHashMapA10;
        int iA00;
        C152987Dj c152987DjA0D = A0D(brr, null);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, "client_execute_dcpiap_success");
        if (brr != null) {
            Map mapA0E = brr.A0C;
            if (mapA0E == null) {
                mapA0E = C05A.A0E();
            }
            linkedHashMapA10 = new LinkedHashMap(mapA0E);
        } else {
            linkedHashMapA10 = C18N.A10();
        }
        try {
            iA00 = AbstractC93744aC.A00(this.A02);
        } catch (Throwable unused) {
            iA00 = 8;
        }
        AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA00);
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(TIA.A01(str, brr != null ? brr.A07 : null), c152987DjA0D, c62112rgA0A, this, linkedHashMapA10);
        }
    }

    public void A0Q(BRR brr, String str, boolean z) {
        C24750yX.A0I(brr, str);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1092));
        C153007Dl c153007DlA0E = A0E(brr);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC93744aC.A1P(AbstractC156287Uo.A00(C0RG.A0C), z, linkedHashMapA10);
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(TIA.A00(str), c153007DlA0E, c62112rgA0A, this, linkedHashMapA10);
        }
    }

    public void A0R(MI9 mi9, String str, Map map) {
        if (map == null) {
            map = C05A.A0E();
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(map);
        String str2 = mi9.resultMessage;
        C24750yX.A0G(str2, 1);
        linkedHashMapA04.put(MJX.A07.value, str2);
        linkedHashMapA04.put("DcpResultCode", mi9.name());
        linkedHashMapA04.put(MJX.A0A.value, str);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMapA04), (String) linkedHashMapA04.remove(MJX.A09.value));
        String strA01 = (String) linkedHashMapA04.remove(MJX.A0Y.value);
        if (strA01 == null) {
            strA01 = A01(this);
        }
        boolean zA1W = C18O.A1W(linkedHashMapA04.remove(MJX.A0L.value), "true");
        C153037Do c153037Do = new C153037Do();
        c153037Do.A07(TraceFieldType.RequestID, strA01);
        c153037Do.A03("is_retry", Boolean.valueOf(zA1W));
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1097));
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            A06(enumC56835SXyA01, c153037Do, c62112rgA0A, this, linkedHashMapA04);
        }
    }

    public void A0S(Integer num, String str, List list) {
        C18P.A1I(str, num);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            C24750yX.A0G(map, 1);
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            linkedHashMap.put("fulfillment_type", AbstractC156317Ur.A00(num));
            String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMap);
            EnumC56835SXy enumC56835SXyA01 = TIA.A01(str, strA0Y);
            String strA0Y2 = AbstractC93764aE.A0Y(MJX.A0N, linkedHashMap);
            String strA0Y3 = AbstractC93764aE.A0Y(MJX.A0R, linkedHashMap);
            String strA0Y4 = AbstractC93764aE.A0Y(MJX.A0W, linkedHashMap);
            C152997Dk c152997DkA00 = A00(Pj4.A01, this, Boolean.valueOf(C18O.A1W(linkedHashMap.remove(MJX.A0L.value), "true")), AbstractC93764aE.A0Y(MJX.A0A, linkedHashMap), strA0Y, strA0Y2, strA0Y3, strA0Y4, null, null, AbstractC93764aE.A0Y(MJX.A05, linkedHashMap));
            C62112rg c62112rgA0A = C18O.A0A(this.A03, "client_verify_dcppayment_init");
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, A01(this));
                A06(enumC56835SXyA01, c152997DkA00, c62112rgA0A, this, linkedHashMap);
            }
        }
    }

    public void A0T(Integer num, Throwable th, List list, List list2) {
        C24750yX.A0G(num, 2);
        if (list2 == null || list2.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C7TU c7tu = (C7TU) it.next();
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                AbstractC48715NMr.A02(th, linkedHashMapA10);
                linkedHashMapA10.put(MJX.A0A.value, c7tu.A06());
                AbstractC157527aB.A00(this, num, linkedHashMapA10);
            }
            return;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            C31735Era c31735Era = (C31735Era) it2.next();
            LinkedHashMap linkedHashMapA102 = C18N.A10();
            AbstractC48715NMr.A02(th, linkedHashMapA102);
            linkedHashMapA102.put(MJX.A0A.value, c31735Era.A04);
            linkedHashMapA102.put(MJX.A06.value, String.valueOf(c31735Era.A01));
            linkedHashMapA102.put(MJX.A07.value, c31735Era.A05);
            AbstractC157527aB.A00(this, num, linkedHashMapA102);
        }
    }

    public void A0U(String str, String str2, Map map) {
        C24750yX.A0G(str2, 1);
        LinkedHashMap linkedHashMapA04 = C05A.A04(map);
        A0V(linkedHashMapA04);
        LinkedHashMap linkedHashMapA042 = C05A.A04(linkedHashMapA04);
        String strA0d = AbstractC93764aE.A0d(linkedHashMapA042);
        String strA0Y = AbstractC93764aE.A0Y(MJX.A09, linkedHashMapA042);
        MJX mjx = MJX.A0D;
        Object objRemove = linkedHashMapA042.remove(mjx.value);
        C152997Dk c152997DkA00 = A00(Pj4.A02, this, null, (String) linkedHashMapA042.remove(MJX.A0A.value), strA0Y, AbstractC93764aE.A0Y(MJX.A0N, linkedHashMapA042), AbstractC93764aE.A0Y(MJX.A0R, linkedHashMapA042), AbstractC93764aE.A0Y(MJX.A0W, linkedHashMapA042), str, str2, null);
        C62112rg c62112rgA0A = C18O.A0A(this.A03, C18M.A00(1090));
        if (c62112rgA0A.isSampled()) {
            AbstractC93734aB.A1L(c62112rgA0A, A01(this));
            c62112rgA0A.A6Z("extra_data", C05A.A05(A02(TIA.A01(strA0d, strA0Y), c152997DkA00, c62112rgA0A, this, linkedHashMapA042), C18O.A0x(mjx.value, objRemove)));
            AbstractC93764aE.A0t(c62112rgA0A);
        }
    }

    public final void A0V(Map map) {
        int iA05;
        String strA00;
        try {
            iA05 = GoogleApiAvailability.A00.A05(this.A02, 12451000);
        } catch (Throwable unused) {
            iA05 = -1;
        }
        map.put("google_play_services_availability", String.valueOf(iA05));
        try {
            boolean z = GooglePlayServicesUtil.A00;
            strA00 = ConnectionResult.A00(iA05);
        } catch (Throwable unused2) {
            strA00 = AbstractC22351AkC.A00(8);
        }
        C24750yX.A0F(strA00);
        map.put("google_play_services_error_string", strA00);
    }
}
