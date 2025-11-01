package p000X;

import android.net.Uri;
import com.facebook.common.locale.Country;
import com.facebook.common.locale.LocaleMember;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.endtoend.EndToEnd;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.paymentmethods.model.AltpayPaymentOption;
import com.facebook.payments.paymentmethods.model.PaymentMethod;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.protocol.GetPaymentMethodsInfoParams;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LxE extends AbstractC864840v {
    public static final String __redex_internal_original_name = "GetPaymentMethodsInfoMethod";
    public final MR9 A00;
    public final MPG A01;

    public LxE() {
        super.A00 = (C92724Vx) AbstractC93744aC.A0b(99048);
        super.A01 = PaymentMethodsInfo.class;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MPG mpg = (MPG) AbstractC93744aC.A0b(132272);
        MR9 mr9 = (MR9) AbstractC93744aC.A0b(132268);
        this.A01 = mpg;
        this.A00 = mr9;
    }

    @Override // p000X.AbstractC864840v
    public String A01() {
        return C18M.A00(442);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        C864640t c864640tA0G;
        GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = (GetPaymentMethodsInfoParams) obj;
        boolean zA01 = N6H.A01(getPaymentMethodsInfoParams.A01);
        String strA00 = C18M.A00(442);
        if (zA01) {
            PaymentItemType paymentItemType = getPaymentMethodsInfoParams.A01;
            Preconditions.checkArgument(N6H.A01(paymentItemType));
            String str = getPaymentMethodsInfoParams.A02;
            N6H.A00(paymentItemType, str);
            StringBuilder sbA0o = AnonymousClass001.A0o("payment_options");
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            Country country = getPaymentMethodsInfoParams.A00;
            if (country != null) {
                sbA0o.append(".country_code(%s)");
                arrayListA0t.add(LocaleMember.A01(country));
            }
            boolean zIsRunningEndToEndTest = EndToEnd.isRunningEndToEndTest();
            String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(sbA0o.toString(), arrayListA0t.toArray());
            ImmutableMap immutableMapM425of = zIsRunningEndToEndTest ? ImmutableMap.m425of((Object) "fields", (Object) strLocaleSafe, (Object) "payment_dev_cycle", (Object) "test") : ImmutableMap.m424of((Object) "fields", (Object) strLocaleSafe);
            c864640tA0G = AbstractC44810L6p.A0G();
            c864640tA0G.A0D = strA00;
            c864640tA0G.A0E = "GET";
            c864640tA0G.A06 = C0RG.A01;
            c864640tA0G.A0F = StringFormatUtil.formatStrLocaleSafe("/act_%s", str);
            c864640tA0G.A07(immutableMapM425of);
        } else {
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.add(new BasicNameValuePair("format", "json"));
            StringBuilder sbA0o2 = AnonymousClass001.A0o("payment_modules_options");
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            sbA0o2.append(".payment_type(%s)");
            arrayListA0t3.add(getPaymentMethodsInfoParams.A01.mValue);
            Country country2 = getPaymentMethodsInfoParams.A00;
            if (country2 != null) {
                sbA0o2.append(".country_code(%s)");
                arrayListA0t3.add(LocaleMember.A01(country2));
            }
            String str2 = getPaymentMethodsInfoParams.A04;
            if (str2 != null) {
                sbA0o2.append(".session_id(%s)");
                arrayListA0t3.add(str2);
            }
            JSONObject jSONObject = getPaymentMethodsInfoParams.A05;
            if (jSONObject != null) {
                sbA0o2.append(".extra_data(%s)");
                C18N.A1L(jSONObject, arrayListA0t3);
            }
            String str3 = getPaymentMethodsInfoParams.A03;
            if (str3 != null) {
                sbA0o2.append(".receiver_id(%s)");
                arrayListA0t3.add(str3);
            }
            arrayListA0t2.add(new BasicNameValuePair("fields", StringFormatUtil.formatStrLocaleSafe(sbA0o2.toString(), arrayListA0t3.toArray())));
            if (EndToEnd.isRunningEndToEndTest()) {
                arrayListA0t2.add(new BasicNameValuePair("payment_dev_cycle", "test"));
            }
            c864640tA0G = AbstractC44810L6p.A0G();
            c864640tA0G.A0D = strA00;
            c864640tA0G.A0E = "GET";
            c864640tA0G.A06 = C0RG.A01;
            c864640tA0G.A0F = "me";
            c864640tA0G.A0J = arrayListA0t2;
        }
        return c864640tA0G.A01();
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        String strA0q;
        String strA0q2;
        Country countryA00;
        ImmutableList immutableListBuild;
        ImmutableList immutableListBuild2;
        ImmutableList immutableListBuild3;
        GetPaymentMethodsInfoParams getPaymentMethodsInfoParams = (GetPaymentMethodsInfoParams) obj;
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        String str = N6H.A01(getPaymentMethodsInfoParams.A01) ? "payment_options" : "payment_modules_options";
        C24750yX.A0G(abstractC38141kxA01, 0);
        AbstractC88674Bj abstractC88674BjA0B = C0FA.A0B(abstractC38141kxA01, C2L6.class, str);
        PaymentItemType paymentItemType = getPaymentMethodsInfoParams.A01;
        if (N6H.A01(paymentItemType)) {
            MR9 mr9 = this.A00;
            String strA0J = C0FA.A0J(abstractC88674BjA0B.A0G("country"), null);
            strA0q = AbstractC93744aC.A0q(abstractC88674BjA0B, "currency", null);
            strA0q2 = AbstractC93744aC.A0q(abstractC88674BjA0B, "account_id", null);
            countryA00 = strA0J == null ? null : Country.A00(null, strA0J);
            Iterable iterableA0G = C0FA.A0G(abstractC88674BjA0B, "available_payment_options");
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            Iterator it = iterableA0G.iterator();
            while (it.hasNext()) {
                ML8 ml8A00 = ML8.A00(C0FA.A0J(AbstractC44810L6p.A0V(it), null));
                Iterator it2 = mr9.A01.A00.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        InterfaceC50516OWk interfaceC50516OWk = (InterfaceC50516OWk) it2.next();
                        if (interfaceC50516OWk.B1o() == ml8A00) {
                            builderA0x.add((Object) interfaceC50516OWk.B1n(abstractC88674BjA0B));
                            break;
                        }
                    }
                }
            }
            Iterator it3 = C0FA.A0G(abstractC88674BjA0B, "available_altpay_options").iterator();
            while (it3.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V = AbstractC44810L6p.A0V(it3);
                String str2 = ML8.ALTPAY_ADYEN.mValue;
                C24750yX.A0G(abstractC38141kxA0V, 0);
                AbstractC38141kx abstractC38141kxA0G = abstractC38141kxA0V.A0G("payment_method_type");
                Preconditions.checkNotNull(abstractC38141kxA0G, "No key %s in %s", "payment_method_type", abstractC38141kxA0V);
                C24750yX.A0C(abstractC38141kxA0G);
                String strA0L = abstractC38141kxA0G.A0L();
                C24750yX.A0C(strA0L);
                if (str2.equals(strA0L)) {
                    AbstractC38141kx abstractC38141kxA0G2 = abstractC38141kxA0V.A0G("credential_id");
                    Preconditions.checkNotNull(abstractC38141kxA0G2, "No key %s in %s", "credential_id", abstractC38141kxA0V);
                    C24750yX.A0C(abstractC38141kxA0G2);
                    String strA0L2 = abstractC38141kxA0G2.A0L();
                    C24750yX.A0C(strA0L2);
                    if (!"boletobancario_santander_BR".equals(strA0L2)) {
                        AbstractC38141kx abstractC38141kxA0G3 = abstractC38141kxA0V.A0G("credential_id");
                        Preconditions.checkNotNull(abstractC38141kxA0G3, "No key %s in %s", "credential_id", abstractC38141kxA0V);
                        C24750yX.A0C(abstractC38141kxA0G3);
                        String strA0L3 = abstractC38141kxA0G3.A0L();
                        C24750yX.A0C(strA0L3);
                        if (!"doku_permata_lite_atm_ID".equals(strA0L3)) {
                        }
                    }
                    String strA0q3 = AbstractC93744aC.A0q(abstractC38141kxA0V, "credential_id", null);
                    AnonymousClass066.A03(strA0q3);
                    String strA0q4 = AbstractC93744aC.A0q(abstractC38141kxA0V, "logo_uri", null);
                    AnonymousClass066.A03(strA0q4);
                    Uri uriA04 = C0C4.A04(strA0q4);
                    String strA0q5 = AbstractC93744aC.A0q(abstractC38141kxA0V, "title", null);
                    AnonymousClass066.A03(strA0q5);
                    AltpayPaymentOption altpayPaymentOption = new AltpayPaymentOption();
                    altpayPaymentOption.A01 = strA0q3;
                    altpayPaymentOption.A00 = uriA04;
                    altpayPaymentOption.A02 = strA0q5;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) altpayPaymentOption);
                }
            }
            immutableListBuild = builderA0x.build();
            AbstractC36437HSs.A1Q(mr9.A00);
            Iterable iterableA0G2 = C0FA.A0G(abstractC88674BjA0B, "existing_payment_methods");
            ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
            Iterator it4 = iterableA0G2.iterator();
            while (it4.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V2 = AbstractC44810L6p.A0V(it4);
                C24750yX.A0G(abstractC38141kxA0V2, 0);
                AbstractC38141kx abstractC38141kxA0G4 = abstractC38141kxA0V2.A0G("type");
                Preconditions.checkNotNull(abstractC38141kxA0G4, "No key %s in %s", "type", abstractC38141kxA0V2);
                C24750yX.A0C(abstractC38141kxA0G4);
                String strA0L4 = abstractC38141kxA0G4.A0L();
                C24750yX.A0C(strA0L4);
                InterfaceC50449OTe interfaceC50449OTeA00 = AbstractC47124Mck.A00(strA0L4, ML4.values());
                ML4 ml4 = ML4.A0A;
                if (interfaceC50449OTeA00 == null) {
                    interfaceC50449OTeA00 = ml4;
                }
                Iterator it5 = mr9.A01.A02.iterator();
                while (true) {
                    if (it5.hasNext()) {
                        InterfaceC50518OWm interfaceC50518OWm = (InterfaceC50518OWm) it5.next();
                        if (interfaceC50518OWm.B4v() == interfaceC50449OTeA00) {
                            builderA0x2.add((Object) interfaceC50518OWm.B4u(abstractC38141kxA0V2));
                            break;
                        }
                    }
                }
            }
            immutableListBuild2 = builderA0x2.build();
            immutableListBuild3 = ImmutableList.m410of();
        } else {
            MPG mpg = this.A01;
            String strA0J2 = C0FA.A0J(abstractC88674BjA0B.A0G("country"), null);
            strA0q = AbstractC93744aC.A0q(abstractC88674BjA0B, "currency", null);
            strA0q2 = AbstractC93744aC.A0q(abstractC88674BjA0B, "account_id", null);
            countryA00 = strA0J2 == null ? null : Country.A00(null, strA0J2);
            Iterable iterableA0G3 = C0FA.A0G(abstractC88674BjA0B, "available_payment_options");
            ImmutableList.Builder builderA0x3 = AbstractC93734aB.A0x();
            Iterator it6 = iterableA0G3.iterator();
            while (it6.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V3 = AbstractC44810L6p.A0V(it6);
                AbstractC44814L6t.A1N(abstractC38141kxA0V3, "type");
                ML8 ml8A002 = ML8.A00(AbstractC93744aC.A0q(abstractC38141kxA0V3, "type", null));
                if (ml8A002 != ML8.UNKNOWN) {
                    Iterator it7 = mpg.A00.A01.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            InterfaceC50517OWl interfaceC50517OWl = (InterfaceC50517OWl) it7.next();
                            if (interfaceC50517OWl.B1o() == ml8A002) {
                                builderA0x3.add((Object) interfaceC50517OWl.B1n(abstractC38141kxA0V3));
                                break;
                            }
                        }
                    }
                }
            }
            immutableListBuild = builderA0x3.build();
            Iterable iterableA0G4 = C0FA.A0G(abstractC88674BjA0B, "available_payment_options");
            ImmutableList.Builder builderA0x4 = AbstractC93734aB.A0x();
            Iterator it8 = iterableA0G4.iterator();
            while (it8.hasNext()) {
                AbstractC38141kx abstractC38141kxA0V4 = AbstractC44810L6p.A0V(it8);
                AbstractC44814L6t.A1N(abstractC38141kxA0V4, "type");
                InterfaceC50449OTe interfaceC50449OTeA002 = AbstractC47124Mck.A00(AbstractC93744aC.A0q(abstractC38141kxA0V4, "type", null), ML4.values());
                ML4 ml42 = ML4.A0A;
                if (interfaceC50449OTeA002 != null && interfaceC50449OTeA002 != ml42) {
                    Iterator it9 = mpg.A00.A02.iterator();
                    while (true) {
                        if (it9.hasNext()) {
                            InterfaceC50518OWm interfaceC50518OWm2 = (InterfaceC50518OWm) it9.next();
                            if (interfaceC50518OWm2.B4v() == interfaceC50449OTeA002) {
                                builderA0x4.add((Object) interfaceC50518OWm2.B4u(abstractC38141kxA0V4));
                                break;
                            }
                        }
                    }
                }
            }
            ImmutableList immutableListBuild4 = builderA0x4.build();
            ImmutableList.Builder builderA0x5 = AbstractC93734aB.A0x();
            C4GG it10 = immutableListBuild4.iterator();
            while (it10.hasNext()) {
                PaymentMethod paymentMethod = (PaymentMethod) it10.next();
                if (paymentMethod.BLQ() != ML4.A0B) {
                    builderA0x5.add((Object) paymentMethod);
                }
            }
            immutableListBuild2 = builderA0x5.build();
            ImmutableList.Builder builderA0x6 = AbstractC93734aB.A0x();
            C4GG it11 = immutableListBuild4.iterator();
            while (it11.hasNext()) {
                PaymentMethod paymentMethod2 = (PaymentMethod) it11.next();
                if (paymentMethod2.BLQ() == ML4.A0B) {
                    builderA0x6.add((Object) paymentMethod2);
                }
            }
            immutableListBuild3 = builderA0x6.build();
        }
        PaymentMethodsInfo paymentMethodsInfo = new PaymentMethodsInfo();
        paymentMethodsInfo.A00 = countryA00;
        paymentMethodsInfo.A04 = strA0q;
        paymentMethodsInfo.A05 = strA0q2;
        paymentMethodsInfo.A03 = immutableListBuild2;
        paymentMethodsInfo.A02 = immutableListBuild;
        paymentMethodsInfo.A01 = immutableListBuild3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!N6H.A01(paymentItemType)) {
            return paymentMethodsInfo;
        }
        Country country = (Country) MoreObjects.firstNonNull(paymentMethodsInfo.A00, getPaymentMethodsInfoParams.A00);
        String str3 = paymentMethodsInfo.A04;
        String str4 = getPaymentMethodsInfoParams.A02;
        ImmutableList immutableList = paymentMethodsInfo.A03;
        ImmutableList immutableList2 = paymentMethodsInfo.A02;
        ImmutableList immutableList3 = paymentMethodsInfo.A01;
        PaymentMethodsInfo paymentMethodsInfo2 = new PaymentMethodsInfo();
        paymentMethodsInfo2.A00 = country;
        paymentMethodsInfo2.A04 = str3;
        paymentMethodsInfo2.A05 = str4;
        paymentMethodsInfo2.A03 = immutableList;
        paymentMethodsInfo2.A02 = immutableList2;
        paymentMethodsInfo2.A01 = immutableList3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return paymentMethodsInfo2;
    }
}
