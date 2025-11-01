package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.invoice.creation.p087v2.model.InvoiceData;
import com.facebook.payments.p2m.orderstatustracker.OrderStatusTrackerActivity;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorActivity;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorConfiguration;
import com.facebook.payments.p2p.messenger.core.prefs.PaymentsPreferenceActivity;
import com.facebook.payments.p2p.messenger.core.prefs.method.verification.PaymentMethodVerificationHostActivity;
import com.facebook.payments.p2p.messenger.core.share.PaymentEligibleShareExtras;
import com.facebook.payments.p2p.model.Amount;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.math.BigDecimal;
import java.net.URI;
import java.net.URISyntaxException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Currency;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.apache.http.NameValuePair;
import org.apache.http.client.utils.URLEncodedUtils;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NG7 {
    public static final Locale A0C = Locale.US;
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public C46949MXq A07;
    public C6WE A08;
    public C6UO A09;
    public J78 A0A;
    public MZF A0B;

    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
    private Intent A00(String str) {
        this.A03.get();
        Context context = this.A00;
        ?? A0Q = C24750yX.A0Q(0, context, str);
        HXU.A00(context);
        C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(A0Q == true ? 1 : 0);
        mapA0w.put("session_id", "TODO::_upl_logging");
        bitSetA1D.set(0);
        mapA0w.put("transaction_id", str);
        if (bitSetA1D.nextClearBit(0) < A0Q) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        HashMap mapA01 = C3K5.A01(mapA0w);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w4 = AnonymousClass001.A0w();
        mapA0w4.putAll(mapA0w3);
        L7Y.A02(context, c49946O5f, "com.bloks.www.fbpay.transaction_details", arrayListA0t, mapA0w4, mapA0w2, mapA01);
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public Intent A01(Intent intent, FbUserSession fbUserSession) {
        String str;
        String str2;
        Intent intent2;
        String str3;
        PaymentEligibleShareExtras paymentEligibleShareExtras;
        MH2 mh2;
        Object next;
        Uri data = intent.getData();
        Preconditions.checkNotNull(data);
        String authority = data.getAuthority();
        List<String> pathSegments = data.getPathSegments();
        String str4 = (authority.hashCode() == 3294905 && authority.equals("m.me")) ? pathSegments.get(1) : pathSegments.get(0);
        if (!str4.equals("addcard")) {
            if (str4.equals("receipt")) {
                String queryParameter = data.getQueryParameter("product_id");
                C6UO c6uo = this.A09;
                c6uo.A04(fbUserSession, LBI.RECEIPT_VIEW, LBJ.A01, EnumC46673MKz.IRIS_DELTA_DEEPLINK.mValue);
                MZp mZpA04 = C45074LNr.A04("custom");
                mZpA04.A05("iris_receipt_deeplink_click");
                mZpA04.A01(MLA.A0C);
                c6uo.A06(mZpA04);
                if (queryParameter != null) {
                    return A00(queryParameter);
                }
            } else if (str4.equals("transfers")) {
                List<String> pathSegments2 = data.getPathSegments();
                String value = EnumC46673MKz.UNKNOWN_DEEPLINK.mValue;
                try {
                    for (NameValuePair nameValuePair : URLEncodedUtils.parse(new URI(data.toString()), "UTF-8")) {
                        if (nameValuePair.getName().equals("f")) {
                            value = nameValuePair.getValue();
                        }
                    }
                } catch (URISyntaxException unused) {
                }
                C6UO c6uo2 = this.A09;
                c6uo2.A04(fbUserSession, LBI.RECEIPT_VIEW, LBJ.A01, value);
                MZp mZpA042 = C45074LNr.A04("custom");
                mZpA042.A05("deeplink_followed_mclassic");
                mZpA042.A01(MLA.A0C);
                c6uo2.A06(mZpA042);
                if (pathSegments2.size() != 1) {
                    if (C18N.A0w(pathSegments2, 1).matches("^\\d+$")) {
                        return A00(C18N.A0w(pathSegments2, 1));
                    }
                    return null;
                }
            } else {
                if (str4.equals("requests")) {
                    List<String> pathSegments3 = data.getPathSegments();
                    if (pathSegments3.size() == 1) {
                        return C18N.A0E(this.A00, PaymentsPreferenceActivity.class);
                    }
                    if (C18N.A0w(pathSegments3, 1).matches("^\\d+$")) {
                        return this.A0B.A00(SY0.A0K, MG5.P2P, C18N.A0w(pathSegments3, 1));
                    }
                    return null;
                }
                if (str4.matches("^\\d+$")) {
                    return A00(str4);
                }
                boolean zEquals = str4.equals("new");
                if (zEquals || str4.equals("pay") || str4.equals("req")) {
                    Context context = this.A00;
                    TriState triStateValueOf = TriState.UNSET;
                    try {
                        String value2 = "USD";
                        TriState triStateValueOf2 = triStateValueOf;
                        String value3 = null;
                        String value4 = null;
                        String value5 = null;
                        String value6 = null;
                        ImmutableList immutableListCopyOf = null;
                        String value7 = null;
                        boolean zBooleanValue = false;
                        for (NameValuePair nameValuePair2 : URLEncodedUtils.parse(new URI(data.toString()), "UTF-8")) {
                            if (AbstractC44810L6p.A1V(nameValuePair2.getName()) && !AbstractC29281Ij.A0A(nameValuePair2.getValue())) {
                                immutableListCopyOf = ImmutableList.copyOf(nameValuePair2.getValue().split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
                            } else if (nameValuePair2.getName().equals("a")) {
                                value3 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("m")) {
                                value4 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("cids")) {
                                String value8 = nameValuePair2.getValue();
                                if (!AbstractC29281Ij.A0A(value8)) {
                                    long j = Long.parseLong(((User) AbstractC272018e.A09(this.A06, 69404)).A17);
                                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                                    for (String str5 : value8.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                                        try {
                                            builderA0x.add((Object) ThreadKey.A0N(Long.parseLong(str5), j));
                                        } catch (Exception unused2) {
                                        }
                                    }
                                    builderA0x.build();
                                }
                            } else if (nameValuePair2.getName().equals("nt")) {
                                value5 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("f")) {
                                value6 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("c")) {
                                value2 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("default_theme_id")) {
                                value7 = nameValuePair2.getValue();
                            } else if (nameValuePair2.getName().equals("open_theme_picker")) {
                                triStateValueOf = TriState.valueOf(Boolean.parseBoolean(nameValuePair2.getValue()));
                            } else if (nameValuePair2.getName().equals("use_popover")) {
                                triStateValueOf2 = TriState.valueOf(Boolean.parseBoolean(nameValuePair2.getValue()));
                            } else if (nameValuePair2.getName().equals("animate_theme")) {
                                zBooleanValue = Boolean.valueOf(nameValuePair2.getValue()).booleanValue();
                            }
                        }
                        if (!C18N.A1X(AbstractC36439HSu.A0X(this.A03), 36312651414115722L)) {
                            return A02(fbUserSession, triStateValueOf, triStateValueOf2, immutableListCopyOf, zEquals ? ImmutableList.m412of((Object) "REQUEST", (Object) "SEND") : str4.equals("pay") ? ImmutableList.m411of((Object) "SEND") : str4.equals("req") ? ImmutableList.m411of((Object) "REQUEST") : null, value3, value4, value5, value6, value2, value7, zBooleanValue);
                        }
                        this.A04.get();
                        String strA0j = AbstractC93744aC.A0j();
                        C7BY c7by = this.A09.A00;
                        if (c7by != null && (str = c7by.A04) != null) {
                            strA0j = str;
                        }
                        if (str4.equals("pay") || str4.equals("req")) {
                            String str6 = ((FbUserSessionImpl) fbUserSession).A00;
                            ArrayList arrayListA0v = AnonymousClass001.A0v(immutableListCopyOf);
                            arrayListA0v.remove(str6);
                            Nj0.A00.A02(this.A00, fbUserSession, null, LBH.A0B.mValue, arrayListA0v, Float.parseFloat(value3));
                            return null;
                        }
                        String str7 = LBH.A0B.mValue;
                        C18Q.A0W(context, str7, strA0j);
                        N3I n3i = new N3I("com.bloks.www.p2p.payment.friendpicker");
                        n3i.A02("entry_point", str7);
                        n3i.A02("session_id", strA0j);
                        C44827L7j.A08(context, n3i);
                        return null;
                    } catch (URISyntaxException unused3) {
                        C18N.A0I(this.A01).DBI("PaymentsUriException", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", data.toString()));
                        return null;
                    }
                }
                if (str4.equals("invoice")) {
                    String queryParameter2 = data.getQueryParameter("buyer_id");
                    String queryParameter3 = data.getQueryParameter("seller_id");
                    String queryParameter4 = data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE);
                    if (!TextUtils.isEmpty(queryParameter2) && !TextUtils.isEmpty(queryParameter3) && !TextUtils.isEmpty(queryParameter4)) {
                        try {
                            NFC nfc = (NFC) this.A02.get();
                            Context context2 = this.A00;
                            long j2 = Long.parseLong(queryParameter2);
                            long j3 = Long.parseLong(queryParameter3);
                            String strA00 = ECE.A00(6);
                            String queryParameter5 = data.getQueryParameter("amount");
                            String queryParameter6 = data.getQueryParameter("memo");
                            ThreadKey threadKeyA0N = strA00.equalsIgnoreCase(strA00) ? ThreadKey.A0N(j3, j2) : ThreadKey.A0N(j2, j3);
                            ImmutableList immutableListM410of = ImmutableList.m410of();
                            String strA0e = C18O.A0e();
                            C2N6.A07(strA0e, "sessionID");
                            String strValueOf = String.valueOf(j2);
                            C2N6.A07(strValueOf, "buyerId");
                            String strValueOf2 = String.valueOf(j3);
                            C2N6.A07(strValueOf2, "sellerId");
                            InvoiceData invoiceData = new InvoiceData(null, threadKeyA0N, null, immutableListM410of, strValueOf, "THB", null, null, strA00, null, strValueOf2, strA0e, null);
                            AbstractC44812L6r.A1F(context2);
                            return NFC.A00(context2, threadKeyA0N, nfc, invoiceData, strA00, queryParameter4, queryParameter5, queryParameter6);
                        } catch (NumberFormatException unused4) {
                        }
                    }
                    return null;
                }
                if (str4.equals("order_status_tracker")) {
                    String queryParameter7 = data.getQueryParameter("product_id");
                    String queryParameter8 = data.getQueryParameter("thread_id");
                    String strA002 = AbstractC93724aA.A00(157);
                    String queryParameter9 = data.getQueryParameter(strA002);
                    if (TextUtils.isEmpty(queryParameter7) || TextUtils.isEmpty(queryParameter8) || TextUtils.isEmpty(queryParameter9)) {
                        return null;
                    }
                    Context context3 = this.A00;
                    Boolean boolValueOf = Boolean.valueOf(Boolean.parseBoolean(queryParameter9));
                    Intent intentA0E = C18N.A0E(context3, OrderStatusTrackerActivity.class);
                    intentA0E.putExtra("product_id", queryParameter7);
                    intentA0E.putExtra("thread_id", queryParameter8);
                    intentA0E.putExtra(strA002, boolValueOf);
                    return intentA0E;
                }
                if (str4.equals("referral")) {
                    String strA0w = C18N.A0w(pathSegments.subList(1, pathSegments.size()), 0);
                    char c = '\uffff';
                    switch (strA0w.hashCode()) {
                        case 504929947:
                            if (strA0w.equals("see_terms")) {
                                c = 0;
                                break;
                            }
                            break;
                        case 1460012639:
                            if (strA0w.equals("invite_friends")) {
                                c = 1;
                                break;
                            }
                            break;
                        case 1557721666:
                            if (strA0w.equals("details")) {
                                c = 2;
                                break;
                            }
                            break;
                    }
                    intent2 = null;
                    switch (c) {
                        case 0:
                            N6F.A00(this.A00, data.getQueryParameter("offer_item_id"), null);
                            return null;
                        case 1:
                            N6F.A01(this.A00, data.getQueryParameter("referral_id"), data.getQueryParameter(Property.SYMBOL_Z_ORDER_SOURCE), data.getBooleanQueryParameter("is_receiver", false), data.getBooleanQueryParameter("force_accept", false));
                            return null;
                        case 2:
                            String queryParameter10 = data.getQueryParameter("referral_id");
                            String queryParameter11 = data.getQueryParameter("sender_id");
                            Preconditions.checkNotNull(queryParameter10);
                            AbstractC47325MgD.A00(this.A00, queryParameter10, queryParameter11);
                            return null;
                    }
                }
                if (!str4.equals("shared_payments")) {
                    if (!str4.equals("split_new")) {
                        if (!str4.equals("care")) {
                            return str4.equals("settings") ? C18N.A0E(this.A00, PaymentsPreferenceActivity.class) : ((HQV) this.A05.get()).Au1(this.A00, data.toString());
                        }
                        List<String> listSubList = pathSegments.subList(1, pathSegments.size());
                        if (listSubList.isEmpty() || !C18N.A0w(listSubList, 0).equals("csat")) {
                            return null;
                        }
                        HashMap mapA0w = AnonymousClass001.A0w();
                        Iterator<String> it = data.getQueryParameterNames().iterator();
                        while (it.hasNext()) {
                            String strA0h = AnonymousClass001.A0h(it);
                            mapA0w.put(strA0h, data.getQueryParameter(strA0h));
                        }
                        N6E.A00(this.A00, fbUserSession, mapA0w);
                        return null;
                    }
                    Context context4 = this.A00;
                    C6UO c6uo3 = this.A09;
                    LBJ lbj = LBJ.A01;
                    LBI lbi = LBI.SHARED_PAYMENT_REQUEST;
                    LBH lbh = LBH.A0X;
                    c6uo3.A04(fbUserSession, lbi, lbj, lbh.mValue);
                    this.A04.get();
                    String strA0j2 = AbstractC93744aC.A0j();
                    C7BY c7by2 = c6uo3.A00;
                    if (c7by2 != null && (str2 = c7by2.A04) != null) {
                        strA0j2 = str2;
                    }
                    String str8 = lbh.mValue;
                    C24750yX.A0G(context4, 0);
                    C24750yX.A0H(str8, 1, strA0j2);
                    N3I n3i2 = new N3I("com.bloks.www.p2p.payment.split_payments_new_group_thread_share_sheet");
                    n3i2.A02("entry_point", str8);
                    n3i2.A02("session_id", strA0j2);
                    C44827L7j.A08(context4, n3i2);
                    return null;
                }
                if (!C18N.A0w(pathSegments.subList(1, pathSegments.size()), 0).equals("receipt")) {
                    return null;
                }
                Context context5 = this.A00;
                String queryParameter12 = data.getQueryParameter("product_id");
                intent2 = null;
                if (queryParameter12 != null) {
                    C6UO c6uo4 = this.A09;
                    c6uo4.A04(fbUserSession, LBI.RECEIPT_VIEW, LBJ.A01, LBH.A0B.mValue);
                    MZp mZpA043 = C45074LNr.A04("custom");
                    mZpA043.A05("iris_receipt_deeplink_click");
                    mZpA043.A01(MLA.A0C);
                    c6uo4.A06(mZpA043);
                    this.A04.get();
                    String strA0j3 = AbstractC93744aC.A0j();
                    C7BY c7by3 = c6uo4.A00;
                    if (c7by3 != null && (str3 = c7by3.A04) != null) {
                        strA0j3 = str3;
                    }
                    String str9 = LBH.A0W.mValue;
                    C24750yX.A0H(context5, 1, str9);
                    N3I n3i3 = new N3I(AbstractC165597oP.A00(467));
                    n3i3.A02("entry_point", str9);
                    n3i3.A02("transaction_id", queryParameter12);
                    if (strA0j3 != null) {
                        n3i3.A02("session_id", strA0j3);
                    }
                    C44827L7j.A08(context5, n3i3);
                    return null;
                }
            }
            return this.A0A.A00(EnumC46559MFm.PAYMENT_TRANSACTIONS);
        }
        intent2 = null;
        try {
            String value9 = null;
            String value10 = null;
            String value11 = null;
            String value12 = null;
            for (NameValuePair nameValuePair3 : URLEncodedUtils.parse(new URI(data.toString()), "UTF-8")) {
                if (nameValuePair3.getName().equals("launchmode")) {
                    value9 = nameValuePair3.getValue();
                } else if (nameValuePair3.getName().equals("sendername")) {
                    value11 = nameValuePair3.getValue();
                } else if (nameValuePair3.getName().equals("transactionid")) {
                    value12 = nameValuePair3.getValue();
                } else if (nameValuePair3.getName().equals("type")) {
                    value10 = nameValuePair3.getValue();
                }
            }
            String string = this.A00.getString(2132030185);
            try {
                String value13 = "USD";
                int i = 100;
                String value14 = null;
                String value15 = null;
                long j4 = -1;
                int i2 = 100;
                int i3 = 5;
                int i4 = 0;
                for (NameValuePair nameValuePair4 : URLEncodedUtils.parse(new URI(data.toString()), "UTF-8")) {
                    if (nameValuePair4.getName().equals("max_recipients")) {
                        i3 = Integer.parseInt(nameValuePair4.getValue());
                    } else if (nameValuePair4.getName().equals("share_caption")) {
                        string = nameValuePair4.getValue();
                    } else if (nameValuePair4.getName().equals("qp_entry_point")) {
                        value14 = nameValuePair4.getValue();
                    } else if (nameValuePair4.getName().equals("currency")) {
                        value13 = nameValuePair4.getValue();
                    } else if (nameValuePair4.getName().equals("offset")) {
                        i = Integer.parseInt(nameValuePair4.getValue());
                    } else if (nameValuePair4.getName().equals("amount_with_offset")) {
                        i2 = Integer.parseInt(nameValuePair4.getValue());
                    } else if (nameValuePair4.getName().equals("campaign_name")) {
                        value15 = nameValuePair4.getValue();
                    } else if (nameValuePair4.getName().equals("add_card_flow_type")) {
                        i4 = Integer.parseInt(nameValuePair4.getValue());
                    } else if (nameValuePair4.getName().equals("transactionid")) {
                        j4 = Long.parseLong(nameValuePair4.getValue());
                    }
                }
                if (AbstractC29281Ij.A0A(value15) || AbstractC29281Ij.A0A(value14)) {
                    paymentEligibleShareExtras = null;
                } else {
                    Amount amount = new Amount(value13, i, i2);
                    paymentEligibleShareExtras = new PaymentEligibleShareExtras();
                    paymentEligibleShareExtras.A01 = i3;
                    paymentEligibleShareExtras.A06 = string;
                    paymentEligibleShareExtras.A05 = value14;
                    paymentEligibleShareExtras.A03 = amount;
                    paymentEligibleShareExtras.A04 = value15;
                    paymentEligibleShareExtras.A00 = i4;
                    paymentEligibleShareExtras.A02 = j4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            } catch (URISyntaxException unused5) {
                C18N.A0I(this.A01).DBI("PaymentsUriException", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", data.toString()));
                paymentEligibleShareExtras = null;
            }
            if ("new".equals(value9) || "verify".equals(value9)) {
                Intent intentA0E2 = C18N.A0E(this.A00, PaymentMethodVerificationHostActivity.class);
                MH2[] mh2ArrValues = MH2.values();
                int length = mh2ArrValues.length;
                int i5 = 0;
                while (true) {
                    if (i5 >= length) {
                        mh2 = MH2.VERIFY;
                        break;
                    }
                    mh2 = mh2ArrValues[i5];
                    if (mh2.type.equals(value9)) {
                        break;
                    }
                    i5++;
                }
                intentA0E2.putExtra("launch_mode", mh2);
                C24750yX.A0G(value10, 0);
                Iterator<E> it2 = LBG.A00.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (C24750yX.areEqual(((LBG) next).type, value10)) {
                        break;
                    }
                }
                LBG lbg = (LBG) next;
                if (lbg == null) {
                    lbg = LBG.A0P;
                }
                intentA0E2.putExtra("payment_flow_type", lbg);
                intentA0E2.putExtra("sender_name", value11);
                intentA0E2.putExtra("transaction_id", value12);
                intentA0E2.putExtra("parcelable_share_extras", paymentEligibleShareExtras);
                return intentA0E2;
            }
        } catch (URISyntaxException unused6) {
            C18N.A0I(this.A01).DBI("PaymentsUriException", StringFormatUtil.formatStrLocaleSafe("Unable to parse the uri %s", data.toString()));
            return null;
        }
        return intent2;
    }

    public Intent A02(FbUserSession fbUserSession, TriState triState, TriState triState2, ImmutableList immutableList, ImmutableList immutableList2, String str, String str2, String str3, String str4, String str5, String str6, boolean z) throws Resources.NotFoundException {
        CurrencyAmount currencyAmount;
        Context context;
        Intent intentA0E;
        EnumC46592MHa enumC46592MHa;
        String str7 = str4;
        if (AbstractC29281Ij.A0A(str)) {
            currencyAmount = new CurrencyAmount(str5, BigDecimal.ZERO);
        } else {
            Locale locale = A0C;
            try {
                CurrencyAmount.A01(str5);
                currencyAmount = CurrencyAmount.A00(str, Currency.getInstance(str5), locale);
            } catch (ParseException unused) {
                currencyAmount = new CurrencyAmount(str5, BigDecimal.ZERO);
            }
        }
        this.A04.get();
        String strA0j = AbstractC93744aC.A0j();
        C6WE c6we = this.A08;
        P2pPaymentConfig p2pPaymentConfigA00 = C6WE.A00(triState, currencyAmount, LBG.A03, immutableList2, strA0j, str7, str6, z);
        if (immutableList != null) {
            context = this.A00;
            intentA0E = c6we.A01(context, currencyAmount, p2pPaymentConfigA00, c6we.A02(fbUserSession, immutableList), str2);
        } else {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListM410of = ImmutableList.m410of();
            C2N6.A07(currencyAmount, "amount");
            P2pPaymentData p2pPaymentData = new P2pPaymentData(null, currencyAmount, null, null, null, null, immutableListM410of, null, null, null, null, str2, null, null, null, AbstractC93764aE.A0e("amount", hashSetA0x, hashSetA0x));
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("p2p_payment_data", p2pPaymentData);
            bundleA0G.putParcelable("p2p_payment_config", p2pPaymentConfigA00);
            context = this.A00;
            String string = context.getResources().getString(2132029945);
            C2N6.A07(string, "activityTitle");
            PaymentContactSelectorConfiguration paymentContactSelectorConfiguration = new PaymentContactSelectorConfiguration();
            C2N6.A07(string, "activityTitle");
            paymentContactSelectorConfiguration.A00 = string;
            paymentContactSelectorConfiguration.A01 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (triState2.isSet() && triState2.asBoolean()) {
                intentA0E = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
                AbstractC44814L6t.A11(intentA0E, AbstractC10760Rg.A0Z("fb-messenger://", "mfs_contact_selector"));
            } else {
                intentA0E = C18N.A0E(context, PaymentContactSelectorActivity.class);
            }
            intentA0E.putExtra(DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, "p2p_payments");
            intentA0E.putExtra(ECE.A00(148), paymentContactSelectorConfiguration);
            intentA0E.putExtra("extras_bundle", bundleA0G);
        }
        C6UO c6uo = this.A09;
        LBJ lbj = LBJ.A01;
        LBI lbi = LBI.SEND_OR_REQUEST;
        if (str4 == null) {
            str7 = EnumC46673MKz.UNKNOWN_DEEPLINK.mValue;
        }
        c6uo.A00 = C6UO.A00(fbUserSession, lbi, c6uo, lbj, strA0j, str7);
        MZp mZpA04 = C45074LNr.A04("custom");
        mZpA04.A05("deeplink_followed_mclassic");
        mZpA04.A01(MLA.A0C);
        c6uo.A06(mZpA04);
        C46949MXq c46949MXq = this.A07;
        EnumC46592MHa[] enumC46592MHaArrValues = EnumC46592MHa.values();
        int length = enumC46592MHaArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                enumC46592MHa = EnumC46592MHa.ORION_SEND;
                break;
            }
            enumC46592MHa = enumC46592MHaArrValues[i];
            if (enumC46592MHa.mModeString.equals(str3)) {
                break;
            }
            i++;
        }
        return c46949MXq.A00(context, intentA0E, fbUserSession, enumC46592MHa);
    }
}
