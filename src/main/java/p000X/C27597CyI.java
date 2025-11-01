package p000X;

import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.CyI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27597CyI {
    public final /* synthetic */ QuoteControllerCoro A00;
    public final /* synthetic */ BRR A01;
    public final /* synthetic */ Map A02;
    public final /* synthetic */ InterfaceC89104Dm A03;

    public C27597CyI(QuoteControllerCoro quoteControllerCoro, BRR brr, Map map, InterfaceC89104Dm interfaceC89104Dm) {
        this.A00 = quoteControllerCoro;
        this.A02 = map;
        this.A01 = brr;
        this.A03 = interfaceC89104Dm;
    }

    public void A00(Integer num, String str, String str2, String str3, String str4, String str5, String str6) {
        QuoteControllerCoro quoteControllerCoro = this.A00;
        quoteControllerCoro.A00.BiQ("fetch_quote_end");
        C104524v2 c104524v2 = quoteControllerCoro.A01;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.A02);
        MJX mjx = MJX.A09;
        linkedHashMap.put(mjx.value, str);
        MJX mjx2 = MJX.A0W;
        linkedHashMap.put(mjx2.value, str2);
        if (str3 != null) {
            linkedHashMap.put(MJX.A0M.value, str3);
        }
        LinkedHashMap linkedHashMapA04 = C05A.A04(linkedHashMap);
        String strA0m = AbstractC22363AkO.A0m(mjx, linkedHashMapA04);
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMapA04), strA0m);
        C153027Dn c153027DnA0G = c104524v2.A0G(strA0m, AbstractC22363AkO.A0m(MJX.A0N, linkedHashMapA04), AbstractC22363AkO.A0m(MJX.A0R, linkedHashMapA04), AbstractC22363AkO.A0m(mjx2, linkedHashMapA04));
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, C18M.A00(1096));
        if (c62112rgA0A.isSampled()) {
            String str7 = c104524v2.A01;
            if (str7 == null) {
                str7 = c104524v2.A04;
            }
            AbstractC93734aB.A1L(c62112rgA0A, str7);
            C104524v2.A06(enumC56835SXyA01, c153027DnA0G, c62112rgA0A, c104524v2, linkedHashMapA04);
        }
        BRR brr = this.A01;
        brr.A07 = str;
        brr.A09 = str2;
        brr.A06 = str4;
        brr.A02 = num;
        BT1 bt1 = brr.A01;
        if (bt1 == null) {
            bt1 = new BT1(null, 3);
        }
        bt1.A01 = str3;
        brr.A01 = bt1;
        brr.A08 = str5;
        brr.A03 = str6;
        this.A03.resumeWith(C18N.A17(brr, linkedHashMap));
    }

    public void A01(Throwable th) {
        C24750yX.A0G(th, 0);
        QuoteControllerCoro quoteControllerCoro = this.A00;
        C104524v2 c104524v2 = quoteControllerCoro.A01;
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.A02);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        AbstractC48715NMr.A02(th, linkedHashMapA10);
        linkedHashMap.putAll(linkedHashMapA10);
        String strA0m = AbstractC22363AkO.A0m(MJX.A09, linkedHashMap);
        String strA0m2 = AbstractC22363AkO.A0m(MJX.A0U, linkedHashMap);
        if (strA0m2 == null) {
            strA0m2 = "";
        }
        EnumC56835SXy enumC56835SXyA01 = TIA.A01(strA0m2, strA0m);
        C153027Dn c153027DnA0G = c104524v2.A0G(strA0m, AbstractC22363AkO.A0m(MJX.A0N, linkedHashMap), AbstractC22363AkO.A0m(MJX.A0R, linkedHashMap), AbstractC22363AkO.A0m(MJX.A0W, linkedHashMap));
        C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_create_dcpquote_fail");
        if (c62112rgA0A.isSampled()) {
            String str = c104524v2.A01;
            if (str == null) {
                str = c104524v2.A04;
            }
            AbstractC93734aB.A1L(c62112rgA0A, str);
            c62112rgA0A.A5q(enumC56835SXyA01, "product_type");
            c62112rgA0A.A7h(c153027DnA0G, "event_payload");
            AbstractC22352AkD.A1E(c62112rgA0A, C05A.A05(linkedHashMap, c104524v2.A0H()));
            String str2 = (String) linkedHashMap.get(MJX.A0X.value);
            if (str2 == null) {
                str2 = "";
            }
            c62112rgA0A.A7f("error_message", str2);
            String str3 = (String) linkedHashMap.get(MJX.A08.value);
            c62112rgA0A.A7f(AbstractC44809L6o.A00(51), str3 != null ? str3 : "");
            AbstractC93764aE.A0t(c62112rgA0A);
        }
        InterfaceC164807mn interfaceC164807mn = quoteControllerCoro.A00;
        interfaceC164807mn.BiQ("fetch_quote_end");
        interfaceC164807mn.ATD("SERVER_QUOTING_FAILED");
        this.A03.resumeWith(AbstractC22352AkD.A0u(th));
    }
}
