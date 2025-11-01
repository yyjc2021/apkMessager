package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.decorator.PaymentsDecoratorAnimation;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2p.P2pPaymentActivity;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.datamodel.P2pPaymentMemoViewConfig;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import java.math.BigDecimal;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NFC {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static Intent A00(Context context, ThreadKey threadKey, NFC nfc, InvoiceData invoiceData, String str, String str2, String str3, String str4) {
        BigDecimal bigDecimal;
        String string;
        String string2;
        InvoiceData invoiceData2 = new InvoiceData(invoiceData.A00, invoiceData.A01, invoiceData.A02, invoiceData.A03, invoiceData.A04, invoiceData.A05, str2, invoiceData.A07, invoiceData.A08, invoiceData.A09, invoiceData.A0A, invoiceData.A0B, invoiceData.A0C);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Integer numValueOf = Integer.valueOf(str.equalsIgnoreCase(ECE.A00(6)) ? 2132030254 : 2132030273);
        HashSet hashSetA0e = AbstractC93764aE.A0e("memoHintRes", hashSetA0x, hashSetA0x);
        Integer numValueOf2 = Integer.valueOf(C01892.fb_ic_photo_outline_24);
        HashSet hashSetA13 = AbstractC22362AkN.A13("mediaButtonIconRes", hashSetA0e);
        P2pPaymentMemoViewConfig p2pPaymentMemoViewConfig = new P2pPaymentMemoViewConfig();
        p2pPaymentMemoViewConfig.A00 = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
        p2pPaymentMemoViewConfig.A01 = 5;
        p2pPaymentMemoViewConfig.A02 = numValueOf2;
        p2pPaymentMemoViewConfig.A03 = numValueOf;
        p2pPaymentMemoViewConfig.A04 = Collections.unmodifiableSet(hashSetA13);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        String str5 = invoiceData.A05;
        Locale locale = Locale.US;
        String upperCase = str5.toUpperCase(locale);
        C2N6.A07(upperCase, "currencyCode");
        P2pPaymentConfig p2pPaymentConfig = new P2pPaymentConfig(null, null, threadKey, null, null, PaymentsDecoratorAnimation.A01, str.equals("PAYMENT_CONFIRMATION") ? MGg.A05 : MGg.A04, LBG.A09, p2pPaymentMemoViewConfig, null, null, null, null, null, false, upperCase, null, null, "", null, null, null, null, "", AbstractC93764aE.A0e("memoViewData", hashSetA0x2, hashSetA0x2), false, false);
        HashSet hashSetA0x3 = AnonymousClass001.A0x();
        ImmutableList.m410of();
        C1CP c1cp = new C1CP();
        c1cp.A04(Long.toString(threadKey.A02));
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) new User(c1cp));
        C2N6.A07(immutableListM411of, "targetUsers");
        Parcelable.Creator creator = CurrencyAmount.CREATOR;
        if (TextUtils.isEmpty(str3)) {
            bigDecimal = BigDecimal.ZERO;
            Preconditions.checkNotNull(bigDecimal);
        } else {
            bigDecimal = new BigDecimal(str3);
        }
        P2pPaymentData p2pPaymentData = new P2pPaymentData(null, new CurrencyAmount("THB", bigDecimal), invoiceData2, null, null, null, immutableListM411of, null, null, null, null, str4, null, null, null, AbstractC93764aE.A0e("amount", hashSetA0x3, hashSetA0x3));
        long j = threadKey.A05;
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        ML2 ml2 = ML2.INVOICE;
        String str6 = invoiceData.A0B;
        C2N6.A07(str6, "sessionId");
        C2N6.A07(immutableMap, "extraData");
        C2N6.A07(str6, "sessionId");
        ND1 nd1 = (ND1) nfc.A02.get();
        C1NF c1nf = (C1NF) AbstractC93734aB.A0J(nd1.A01);
        C1OD c1od = C1OD.A02;
        C56332fO c56332fOA0I = ECF.A0I(C1NF.A00(c1nf, c1od, "em_mkt_flows_init"), 46);
        if (C0JZ.A00(c56332fOA0I)) {
            c56332fOA0I.A00.A69("client_time", Integer.valueOf((int) C18P.A0D(nd1.A00)));
            String str7 = str2;
            if (str2 == null) {
                str7 = "";
            }
            c56332fOA0I.A0C("entry_point", str7);
            c56332fOA0I.A0C(TraceFieldType.AdhocEventName, ML0.INIT.mString);
            AbstractC44815L6u.A19(c56332fOA0I, ml2, "invoice");
            c56332fOA0I.A0A("is_other_profile_test", false);
            c56332fOA0I.A00.A69("other_profile_id", Integer.valueOf((int) j));
            c56332fOA0I.A0C("other_profile_type", EnumC46671MKx.PAGE.mString);
            c56332fOA0I.A0C("product", EnumC46670MKw.NMOR_PAGES_COMMERCE.mString);
            c56332fOA0I.A0C("session_id", str6);
            if (immutableMap.isEmpty()) {
                string2 = null;
            } else {
                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                C4GG it = immutableMap.entrySet().iterator();
                while (it.hasNext()) {
                    AbstractC93764aE.A11(c2l6A0v, it);
                }
                string2 = c2l6A0v.toString();
            }
            c56332fOA0I.A0C("em_mkt_extra_data", string2);
            c56332fOA0I.A0C("order_id", "");
            c56332fOA0I.A00.A69("raw_amount", 0);
            c56332fOA0I.Beo();
        }
        ImmutableMap immutableMapM425of = ImmutableMap.m425of((Object) ML1.ENTRY_POINT.mString, (Object) str2, (Object) ML1.INVOICE_TYPE.mString, (Object) str.toLowerCase(locale));
        String str8 = invoiceData.A0B;
        C2N6.A07(str8, "sessionId");
        C2N6.A07(immutableMapM425of, "extraData");
        C2N6.A07(immutableMapM425of, "extraData");
        C2N6.A07(str8, "sessionId");
        ND1 nd12 = (ND1) nfc.A02.get();
        C56332fO c56332fOA0I2 = ECF.A0I(AbstractC93734aB.A0K(c1od, AbstractC93734aB.A0J(nd12.A01), "payflows_init"), 189);
        if (C0JZ.A00(c56332fOA0I2)) {
            String str9 = ml2.mString;
            c56332fOA0I2.A0C("pigeon_reserved_keyword_module", "payflows");
            c56332fOA0I2.A0C("event_type", "client");
            c56332fOA0I2.A0C(TraceFieldType.AdhocEventName, ML0.INIT.mString);
            c56332fOA0I2.A0C("client_time", String.valueOf(C18P.A0D(nd12.A00)));
            c56332fOA0I2.A0C("flow_name", str9);
            c56332fOA0I2.A0C("flow_step", "invoice");
            c56332fOA0I2.A0C("other_profile_id", String.valueOf(j));
            c56332fOA0I2.A0C("product", EnumC46670MKw.NMOR_PAGES_COMMERCE.mString);
            c56332fOA0I2.A0C("session_id", str8);
            if (immutableMapM425of.isEmpty()) {
                string = null;
            } else {
                C2L6 c2l6A0v2 = AbstractC93734aB.A0v();
                C4GG it2 = immutableMapM425of.entrySet().iterator();
                while (it2.hasNext()) {
                    AbstractC93764aE.A11(c2l6A0v2, it2);
                }
                string = c2l6A0v2.toString();
            }
            c56332fOA0I2.A0C("paymod_extra_data", string);
            c56332fOA0I2.A0C("order_id", "");
            c56332fOA0I2.A0C("raw_amount", String.valueOf((Object) 0));
            c56332fOA0I2.Beo();
        }
        return P2pPaymentActivity.A1A(context, p2pPaymentConfig, p2pPaymentData);
    }

    public static final NFC A01(C45U c45u) {
        NFC nfc = new NFC();
        nfc.A00 = ECG.A0F(66026);
        nfc.A01 = AbstractC93744aC.A0G();
        nfc.A02 = C271818c.A00(99840);
        nfc.A03 = C271818c.A00(131141);
        nfc.A04 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return nfc;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02(ThreadKey threadKey, ThreadSummary threadSummary, String str, String str2, String str3) {
        String strValueOf;
        String strValueOf2;
        boolean z;
        long j;
        C28231Dh.A01(AbstractC44810L6p.A05(this.A00), 66622);
        if (ThreadKey.A0q(threadKey)) {
            if (str2.equals("PAYMENT_REQUEST")) {
                strValueOf = AbstractC93734aB.A15(threadKey);
                j = threadKey.A05;
            } else {
                strValueOf = String.valueOf(threadKey.A05);
                j = threadKey.A02;
            }
            strValueOf2 = String.valueOf(j);
        } else {
            if (threadSummary == null) {
                return;
            }
            MarketplaceThreadData marketplaceThreadData = threadSummary.A0l;
            Preconditions.checkNotNull(marketplaceThreadData);
            MarketplaceThreadUserData marketplaceThreadUserData = marketplaceThreadData.A01;
            Preconditions.checkNotNull(marketplaceThreadUserData);
            MarketplaceThreadUserData marketplaceThreadUserData2 = marketplaceThreadData.A00;
            Preconditions.checkNotNull(marketplaceThreadUserData2);
            strValueOf = marketplaceThreadUserData2.A08;
            strValueOf2 = marketplaceThreadUserData.A08;
        }
        if (TextUtils.isEmpty(strValueOf2) || TextUtils.isEmpty(strValueOf)) {
            return;
        }
        ViewerContext viewerContext = (ViewerContext) AbstractC272018e.A09(this.A04, 66264);
        if (!this.A03.get().equals(C02P.A0X)) {
            z = this.A03.get().equals(C02P.A0Q);
        }
        if (!z) {
            C0NH c0nhA0I = C18N.A0I(this.A01);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AbstractC93744aC.A1N(viewerContext, "Invalid viewer context", "app: ", sbA0k);
            AnonymousClass001.A1H(sbA0k, this.A03.get());
            c0nhA0I.DBR("InvoiceCreationLauncher", sbA0k.toString());
            return;
        }
        ImmutableList immutableListM410of = ImmutableList.m410of();
        String strA0e = C18O.A0e();
        C2N6.A07(strA0e, "sessionID");
        C2N6.A07(str2, "invoiceType");
        C2N6.A07(strValueOf2, "sellerId");
        C2N6.A07(strValueOf, "buyerId");
        InvoiceData invoiceData = new InvoiceData(null, threadKey, null, immutableListM410of, strValueOf, "THB", str, null, str2, str3, strValueOf2, strA0e, null);
        C0M4 c0m4 = this.A00;
        AbstractC93744aC.A17(AbstractC44810L6p.A05(c0m4));
        Intent intentA00 = A00((Context) c0m4.get(), threadKey, this, invoiceData, str2, str, null, null);
        if (intentA00 != null) {
            intentA00.putExtra(C18M.A00(7), viewerContext);
            try {
                AbstractC10200Or.A09(AbstractC44810L6p.A05(c0m4), intentA00);
            } catch (AndroidRuntimeException e) {
                C0NH c0nhA0I2 = C18N.A0I(this.A01);
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Invalid context");
                sbA0k2.append(c0m4.get());
                sbA0k2.append("app: ");
                AnonymousClass001.A1H(sbA0k2, this.A03.get());
                c0nhA0I2.softReport("InvoiceCreationLauncher", sbA0k2.toString(), e);
            }
        }
    }
}
