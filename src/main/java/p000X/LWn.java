package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.location.Address;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.text.TextUtils;
import android.view.View;
import com.facebook.addresstypeahead.simpleaddresstypeahead.AddressTypeAheadTextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.graphql.error.GraphServicesExceptionMigrationAdapter;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.informationidentify.activity.PIIActivity;
import com.facebook.messaging.business.informationidentify.model.PIIQuestion;
import com.facebook.messaging.business.informationidentify.model.PIISinglePage;
import com.facebook.messaging.business.plugins.b2pcallconsent.threadsettingsdata.B2PCallConsentThreadSettingsData;
import com.facebook.messaging.business.plugins.p2bdifferentiation.threadsettingsdata.P2BPrivacyDisclosureThreadSettingsData;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;
import com.facebook.messaging.rtc.marketplace.plugins.calling.threadsettingsdata.MarketplaceCallingThreadSettingData;
import com.facebook.messaging.service.model.SetSettingsParams;
import com.facebook.orca.R;
import com.facebook.payments.auth.pin.model.FbpayPin;
import com.facebook.payments.invoice.protocol.InvoiceConfigResult;
import com.facebook.payments.logging.PaymentsFlowName;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.phases.PaymentPhaseActivity;
import com.facebook.payments.p2p.phases.PaymentPhaseWrapper;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.webview.PaymentsWebViewActivity;
import com.facebook.payments.webview.model.PaymentsWebViewOnlinePaymentParams;
import com.facebook.payments.webview.model.PaymentsWebViewParams;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Timer;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LWn extends C45I {

    /* renamed from: $t */
    public final int f2744$t;
    public final Object A00;

    public LWn(Object obj, int i) {
        this.f2744$t = i;
        this.A00 = obj;
    }

    public static LWn A00(Object obj, int i) {
        return new LWn(obj, i);
    }

    public static Object A01(LWn lWn, Object obj) {
        C24750yX.A0G(obj, 0);
        return lWn.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1020:0x0588  */
    /* JADX WARN: Removed duplicated region for block: B:1483:0x101d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) throws JSONException, Resources.NotFoundException {
        Object obj2;
        C0A7 c0a7A0F;
        LithoView lithoView;
        C1GB c1gbA3F;
        NLa nLa;
        CalendarExportUpsellActivity calendarExportUpsellActivity;
        int i;
        ImmutableList immutableListA0a;
        HT4 ht4;
        C58462jc c58462jcA0K;
        int i2;
        String strA0t;
        String strA0t2;
        Bundle bundleA0G;
        OUK ouk;
        C58462jc c58462jc;
        String strA0v;
        Object obj3;
        NQ6 nq6;
        String str;
        String str2;
        String str3;
        NQ6 nq62;
        String str4;
        JSONArray jSONArrayA12;
        OX0 ox0;
        String str5;
        String str6;
        Integer num;
        String str7;
        OX0 ox02;
        String str8;
        Integer num2;
        String strA0t3;
        HT4 ht42;
        HT4 ht4A0N;
        HT4 ht4A0O;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht43;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        String strA0m;
        HT4 ht44;
        JSONObject jSONObject;
        String strA0t4;
        LJJ ljj;
        NLV nlvA0M;
        String str9;
        String str10;
        String str11;
        HT4 ht45;
        TreeJNI treeJNIA0L;
        TreeJNI treeJNI;
        C194719Gl c194719Gl;
        C194709Gk c194709GkA0w;
        C45902Lm8 c45902Lm8A0w;
        C9GJ c9gjA0w;
        C45902Lm8 c45902Lm8A0w2;
        C9GL c9glA0x;
        HT4 ht4A0J5;
        C45749LjU c45749LjUA0w;
        String strA0v2;
        C47977MrS c47977MrS;
        C1CI c1ciA07;
        Runnable oe6;
        HT4 ht4A0J6;
        HT4 ht4A0K;
        C48738NPt c48738NPt;
        String string;
        C45888Lls c45888Lls;
        C45749LjU c45749LjUA0w2;
        C45890Llu c45890Llu;
        C45889Llt c45889LltA0w;
        C48738NPt c48738NPt2;
        int i3;
        Runnable oc6;
        C45751LjW c45751LjWA0w;
        C45751LjW c45751LjWA0w2;
        HT4 ht4A0J7;
        HT4 ht4A0K2;
        C45751LjW c45751LjWA0w3;
        HT4 ht46;
        HT4 ht4A0J8;
        HT4 ht4A0O2;
        HT4 ht47;
        HT4 ht4A0J9;
        HT4 ht4A0O3;
        TreeJNI treeJNIA0P;
        switch (this.f2744$t) {
            case 0:
                ImmutableCollection immutableCollection = (ImmutableCollection) obj;
                if (immutableCollection.isEmpty()) {
                    return;
                }
                LJF ljf = ((AddressTypeAheadTextView) this.A00).A03;
                int i4 = ljf.A00;
                Pattern patternCompile = Pattern.compile("^[0-9]+[ ](?:[A-Za-z0-9.-/]+[ ]?)+(?:Avenue|Ave|Boulevard|Blvd|Circle|Cir|Court|Ct|Crescent|Cres|Drive|Dr|Lane|Ln|Place|Pl|Road|Rd|Street|St|Terrace|Tr|Way).?$", 2);
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                C4GG it = immutableCollection.iterator();
                while (it.hasNext()) {
                    Address address = (Address) it.next();
                    if (address.getThoroughfare() != null && C18O.A1V(address.getThoroughfare(), patternCompile) && i4 > 0) {
                        builderA0x.add((Object) address);
                        i4--;
                    }
                }
                ljf.A03 = builderA0x.build();
                i2 = 2077982133;
                ljj = ljf;
                AbstractC17590kg.A00(ljj, i2);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                PIIActivity pIIActivity = (PIIActivity) this.A00;
                C0M4 c0m4 = pIIActivity.A0Z;
                AbstractC44810L6p.A0M(c0m4).A02("pii_single_page_query_success", null);
                View viewFindViewById = pIIActivity.findViewById(R.id._name_removed__res_0x7f0b114f);
                if (viewFindViewById != null) {
                    viewFindViewById.setVisibility(8);
                }
                Object obj4 = abstractC1519679d.A03;
                if (obj4 != null) {
                    HT4 ht48 = (HT4) obj4;
                    if (ht48.A0L(312572355, Lh1.class, -1432730225) != null && C18N.A0J(ht48, Lh1.class, 312572355, -1432730225).A0L(-907689876, Lh0.class, -1529913201) != null) {
                        if (((C48174MvI) pIIActivity.A0a.get()).A01) {
                            pIIActivity.A09.A10(PIIActivity.A1A(pIIActivity.A0A, pIIActivity, true));
                        }
                        LithoView lithoView2 = pIIActivity.A0A;
                        lithoView2.A10(pIIActivity.A3F(lithoView2.A0A, pIIActivity.A01 >= pIIActivity.A02 - 1));
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        C4GG c4ggA0h = AbstractC93754aD.A0h(C18N.A0J(C18N.A0J(ht48, Lh1.class, 312572355, -1432730225), Lh0.class, -907689876, -1529913201), C45618Lgz.class, -1782234803, 1434375173);
                        while (c4ggA0h.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                            Integer numA00 = null;
                            String strA0m2 = null;
                            String strA0q = null;
                            if (ht4A0V.A0m() != null) {
                                strA0m2 = ht4A0V.A0m();
                                C24750yX.A0G(strA0m2, 0);
                            }
                            GraphQLStringDefUtil graphQLStringDefUtilA00 = GraphQLStringDefUtil.A00();
                            String strA00 = AbstractC93724aA.A00(711);
                            Integer numA002 = ht4A0V.A0u(graphQLStringDefUtilA00, strA00) != null ? JDT.A00(ht4A0V.A0u(GraphQLStringDefUtil.A00(), strA00)) : null;
                            if (ht4A0V.A0q() != null) {
                                strA0q = ht4A0V.A0q();
                                C24750yX.A0G(strA0q, 0);
                            }
                            GraphQLStringDefUtil graphQLStringDefUtilA002 = GraphQLStringDefUtil.A00();
                            String strA002 = AbstractC93724aA.A00(710);
                            if (ht4A0V.A0v(graphQLStringDefUtilA002, strA002, -1268779017) != null) {
                                numA00 = AbstractC57498Sob.A00(ECG.A10(ht4A0V, strA002, -1268779017));
                            }
                            arrayListA0t.add(new PIIQuestion(numA00, numA002, strA0m2, String.valueOf(ht4A0V.getIntValue(-1106363674)), String.valueOf(ht4A0V.getBooleanValue(3344108)), ht4A0V.A0t(598246771), ht4A0V.A0i(), strA0q));
                        }
                        ImmutableList immutableListA02 = C1C4.A02(ImmutableList.builder(), arrayListA0t);
                        pIIActivity.A3J(immutableListA02);
                        LSs lSs = new LSs();
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelableArrayList("PII_QUESTIONS", AnonymousClass001.A0v(immutableListA02));
                        lSs.setArguments(bundleA0G2);
                        pIIActivity.A0D = lSs;
                        AbstractC44810L6p.A0M(c0m4).A00 = immutableListA02.size();
                        AbstractC44810L6p.A0M(c0m4).A02("pii_single_page_result_impression", null);
                        C0A7 c0a7A0F2 = ECF.A0F(pIIActivity.A06);
                        c0a7A0F2.A0K(pIIActivity.A0C);
                        c0a7A0F2.A0S(pIIActivity.A0D, String.valueOf(pIIActivity.A01), R.id._name_removed__res_0x7f0b08ef);
                        c0a7A0F2.A06();
                        return;
                    }
                }
                pIIActivity.A3I(pIIActivity.A0U, pIIActivity.getResources().getString(2132026272), pIIActivity.getResources().getString(2132031825));
                return;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                PIIActivity pIIActivity2 = (PIIActivity) this.A00;
                C0M4 c0m42 = pIIActivity2.A0Z;
                AbstractC44810L6p.A0M(c0m42).A02("pii_initial_query_success", null);
                if (abstractC1519679d2 == null || (obj2 = abstractC1519679d2.A03) == null) {
                    pIIActivity2.A3I(pIIActivity2.A0T, pIIActivity2.getResources().getString(2132026272), pIIActivity2.getResources().getString(2132031825));
                    AbstractC44813L6s.A12(pIIActivity2.A0d, 508639163);
                    return;
                }
                HT4 ht49 = (HT4) obj2;
                TreeJNI treeJNIA0L2 = ht49.A0L(1032873489, C58462jc.class, -340686725);
                if (treeJNIA0L2 == null || treeJNIA0L2.getBooleanValue(-958911557)) {
                    View viewFindViewById2 = pIIActivity2.findViewById(R.id._name_removed__res_0x7f0b114f);
                    if (viewFindViewById2 != null) {
                        viewFindViewById2.setVisibility(8);
                    }
                    PIISinglePage pIISinglePage = pIIActivity2.A0E;
                    AnonymousClass066.A00(pIISinglePage);
                    ImmutableList immutableListA0d = C18N.A0d(pIISinglePage.A00);
                    LSs lSs2 = new LSs();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putParcelableArrayList("PII_QUESTIONS", AnonymousClass001.A0v(immutableListA0d));
                    lSs2.setArguments(bundleA0G3);
                    pIIActivity2.A0C = lSs2;
                    HT4 ht4A0N2 = AbstractC22353AkE.A0N(ht49, C58462jc.class, -1288717908);
                    if (ht4A0N2 != null) {
                        pIIActivity2.A0I = ht4A0N2.A0l();
                        pIIActivity2.A08 = (C58462jc) ht4A0N2.A0P(C58462jc.class, 1135539834);
                    }
                    LSs lSs3 = pIIActivity2.A0C;
                    if (lSs3 != null) {
                        String str12 = pIIActivity2.A0I;
                        C58462jc c58462jc2 = pIIActivity2.A08;
                        int i5 = pIIActivity2.A01;
                        int i6 = pIIActivity2.A02;
                        lSs3.A05 = str12;
                        lSs3.A02 = c58462jc2;
                        lSs3.A00 = i5;
                        lSs3.A01 = i6;
                    }
                    lSs3.A06 = true;
                    pIIActivity2.A3J(C18N.A0d(pIIActivity2.A0E.A00));
                    HT4 ht4A0J10 = C18N.A0J(ht49, C58462jc.class, 1291510582, 1438282787);
                    AbstractC44810L6p.A0M(c0m42).A02("pii_initial_query_impression", null);
                    if (ht4A0J10 == null || pIIActivity2.A0B == C3jX.A08) {
                        c0a7A0F = ECF.A0F(pIIActivity2.A06);
                        c0a7A0F.A0S(pIIActivity2.A0C, String.valueOf(pIIActivity2.A01), R.id._name_removed__res_0x7f0b08ef);
                    } else {
                        pIIActivity2.A0Q = true;
                        C37756Hww c37756Hww = new C37756Hww();
                        Bundle bundleA0G4 = C18N.A0G();
                        bundleA0G4.putString(AbstractC36434HSp.A00(388), ht4A0J10.A0q());
                        bundleA0G4.putString(AbstractC36434HSp.A00(387), ht4A0J10.A0j());
                        bundleA0G4.putString(ECE.A00(5), ht4A0J10.A0t(-970177027));
                        bundleA0G4.putString("privacy_url", ht4A0J10.A0o());
                        c37756Hww.setArguments(bundleA0G4);
                        c0a7A0F = ECF.A0F(pIIActivity2.A06);
                        c0a7A0F.A0S(c37756Hww, "nux", R.id._name_removed__res_0x7f0b08ef);
                    }
                    c0a7A0F.A06();
                    LSs lSs4 = pIIActivity2.A0C;
                    lithoView = pIIActivity2.A0A;
                    lSs4.A03 = new C48342Mzd(lithoView, pIIActivity2, lSs4);
                    c1gbA3F = pIIActivity2.A3F(lithoView.A0A, pIIActivity2.A01 >= pIIActivity2.A02 - 1);
                } else {
                    pIIActivity2.A3I(pIIActivity2.A0V, pIIActivity2.getResources().getString(2132022822), pIIActivity2.getResources().getString(2132021806));
                    lithoView = pIIActivity2.A09;
                    c1gbA3F = PIIActivity.A1A(lithoView, pIIActivity2, false);
                }
                lithoView.A10(c1gbA3F);
                C18N.A0V(pIIActivity2.A0d).markerEnd(508639163, (short) 2);
                return;
            case 3:
                if (((AbstractC1519679d) obj).A03 == null) {
                    nlvA0M = AbstractC44810L6p.A0M(((C48094MtY) this.A00).A01);
                    str9 = "pii_form_status_mutation_success";
                    nlvA0M.A02(str9, null);
                    return;
                }
                return;
            case 4:
                nlvA0M = AbstractC44810L6p.A0M(((C48095MtZ) this.A00).A01);
                str9 = "pii_nux_mutation_success";
                nlvA0M.A02(str9, null);
                return;
            case 5:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                B2PCallConsentThreadSettingsData b2PCallConsentThreadSettingsData = (B2PCallConsentThreadSettingsData) this.A00;
                ListenableFuture listenableFuture = b2PCallConsentThreadSettingsData.A00;
                if (listenableFuture != null) {
                    if (listenableFuture.isCancelled()) {
                        return;
                    }
                    try {
                        C34131G8i c34131G8i = b2PCallConsentThreadSettingsData.A04;
                        boolean zA1V = false;
                        if (abstractC1519679d3 != null && (ht45 = (HT4) abstractC1519679d3.A03) != null && (treeJNIA0L = ht45.A0L(-1683751804, C45622LhB.class, 1357049906)) != null) {
                            zA1V = AbstractC165627oS.A1V(treeJNIA0L.getBooleanValue(-1644484996) ? 1 : 0);
                        }
                        C46764MOv c46764MOv = new C46764MOv();
                        c46764MOv.A00 = zA1V;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34131G8i.A00(c46764MOv, null);
                        return;
                    } catch (IllegalArgumentException e) {
                        e = e;
                        str10 = "Error calling B2P call consent eligibility query";
                        str11 = "B2PCallConsentThreadSettingsData";
                        C18960nH.A0H(str11, str10, e);
                        return;
                    }
                }
                C24750yX.A0O("queryFuture");
                throw C0RU.createAndThrow();
            case 6:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                P2BPrivacyDisclosureThreadSettingsData p2BPrivacyDisclosureThreadSettingsData = (P2BPrivacyDisclosureThreadSettingsData) this.A00;
                ListenableFuture listenableFuture2 = p2BPrivacyDisclosureThreadSettingsData.A00;
                if (listenableFuture2 != null) {
                    if (listenableFuture2.isCancelled()) {
                        return;
                    }
                    try {
                        C34131G8i c34131G8i2 = p2BPrivacyDisclosureThreadSettingsData.A04;
                        boolean booleanValue = (abstractC1519679d4 == null || (treeJNI = (TreeJNI) abstractC1519679d4.A03) == null) ? true : treeJNI.getBooleanValue(-1179770748);
                        FSU fsu = new FSU();
                        fsu.A00 = booleanValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34131G8i2.A00(fsu, null);
                        return;
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        str10 = "Error calling change notifier for thread settings privacy disclosure";
                        str11 = "P2BPrivacyDisclosureThreadSettingsData";
                        C18960nH.A0H(str11, str10, e);
                        return;
                    }
                }
                C24750yX.A0O("queryFuture");
                throw C0RU.createAndThrow();
            case 7:
                nLa = (NLa) this.A00;
                synchronized (nLa) {
                    nLa.A0C = null;
                    nLa.A0D = null;
                    nLa.A0A = null;
                    nLa.A01 = 4000L;
                    nLa.A00 = 0;
                    if (nLa.A0F) {
                        NLa.A00(nLa);
                    }
                    if (!nLa.A0G) {
                        nLa.A03();
                    }
                }
                return;
            case 8:
                nLa = (NLa) this.A00;
                nLa.A0F = false;
                synchronized (nLa) {
                }
                break;
            case 9:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                Object obj5 = ((AbstractC1519679d) obj).A03;
                if (obj5 != null) {
                    calendarExportUpsellActivity.A01 = (C58462jc) obj5;
                    NCL ncl = calendarExportUpsellActivity.A04;
                    AnonymousClass066.A00(calendarExportUpsellActivity.A00);
                    String str13 = calendarExportUpsellActivity.A09;
                    String str14 = calendarExportUpsellActivity.A0A;
                    AbstractC62122ri abstractC62122riA0G = ECF.A0G(C45061LNe.A00(AbstractC44810L6p.A09(ncl.A00)), "services_calendar_single_export");
                    if (abstractC62122riA0G.A0C()) {
                        abstractC62122riA0G.A09("page_id", str13);
                        abstractC62122riA0G.A09("referrer", str14);
                        abstractC62122riA0G.A03();
                    }
                    TreeJNI treeJNIA0L3 = calendarExportUpsellActivity.A01.A0L(-338933785, C58462jc.class, -502231157);
                    if (treeJNIA0L3 != null) {
                        Intent intentPutExtra = AnonymousClass001.A08(ECE.A00(427)).setData(CalendarContract.Events.CONTENT_URI).putExtra(AnonymousClass000.A00(116), treeJNIA0L3.getTimeValue(109757538) * 1000).putExtra("endTime", treeJNIA0L3.getTimeValue(100571) * 1000);
                        HT4 ht4A0J11 = C18N.A0J(calendarExportUpsellActivity.A01, C58462jc.class, -1442296241, -95213696);
                        Intent intentPutExtra2 = intentPutExtra.putExtra("title", (ht4A0J11 == null || (immutableListA0a = ht4A0J11.A0a(-936788936, C58462jc.class)) == null || immutableListA0a.isEmpty() || C18N.A0J(calendarExportUpsellActivity.A01, C58462jc.class, -1442296241, -95213696).A0a(-936788936, C58462jc.class).get(0) == 0) ? calendarExportUpsellActivity.getResources().getString(2132030064) : AbstractC165607oQ.A0G(C18N.A0J(calendarExportUpsellActivity.A01, C58462jc.class, -1442296241, -95213696).A0a(-936788936, C58462jc.class), 0).A0l()).putExtra("availability", 0);
                        HT4 ht410 = (HT4) calendarExportUpsellActivity.A01.A0V(C58462jc.class, -557887282);
                        if (ht410 != null) {
                            intentPutExtra2.putExtra("description", ht410.A0l());
                        }
                        FbUserSession fbUserSession = calendarExportUpsellActivity.A00;
                        AnonymousClass066.A00(fbUserSession);
                        if (!C1CL.A02(fbUserSession).mIsPageContext) {
                            intentPutExtra2.setType(AbstractC22351AkC.A00(199));
                        }
                        calendarExportUpsellActivity.A05.A01(calendarExportUpsellActivity.A09, 6);
                        AbstractC44812L6r.A0n(calendarExportUpsellActivity.A0F).A0A(calendarExportUpsellActivity, intentPutExtra2, 2);
                        i = 7;
                        CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i);
                        return;
                    }
                }
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                return;
            case 10:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                Object obj6 = ((AbstractC1519679d) obj).A03;
                if (obj6 != null && (ht4 = (HT4) ((HT4) obj6).A0U(C58462jc.class, 1777075783)) != null && (c58462jcA0K = C18N.A0K(ht4, -533952635, 890356049)) != null) {
                    calendarExportUpsellActivity.A02 = c58462jcA0K;
                    i = 1;
                    CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i);
                    return;
                }
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                return;
            case 11:
                AbstractC1519679d abstractC1519679d5 = (AbstractC1519679d) obj;
                MarketplaceCallingThreadSettingData marketplaceCallingThreadSettingData = (MarketplaceCallingThreadSettingData) this.A00;
                ListenableFuture listenableFuture3 = marketplaceCallingThreadSettingData.A00;
                if (listenableFuture3 != null) {
                    if (listenableFuture3.isCancelled() || abstractC1519679d5 == null || (c194719Gl = (C194719Gl) abstractC1519679d5.A03) == null || (c194709GkA0w = c194719Gl.A0w()) == null || (c45902Lm8A0w = c194709GkA0w.A0w()) == null || (c9gjA0w = c45902Lm8A0w.A0w()) == null) {
                        return;
                    }
                    C194709Gk c194709GkA0w2 = c194719Gl.A0w();
                    boolean zAreEqual = C24750yX.areEqual((c194709GkA0w2 == null || (c45902Lm8A0w2 = c194709GkA0w2.A0w()) == null || (c9glA0x = c45902Lm8A0w2.A0x()) == null || (ht4A0J5 = C18N.A0J(c9glA0x, C45641Lhb.class, -906014849, -609465631)) == null) ? null : ht4A0J5.A0m(), ((FbUserSessionImpl) marketplaceCallingThreadSettingData.A02).A02);
                    boolean booleanValue2 = zAreEqual ? c9gjA0w.getBooleanValue(518184882) : c9gjA0w.getBooleanValue(-37146948);
                    String strA0m3 = c9gjA0w.A0m();
                    boolean booleanValue3 = c9gjA0w.getBooleanValue(-489267610);
                    C34131G8i c34131G8i3 = marketplaceCallingThreadSettingData.A04;
                    Boolean boolValueOf = Boolean.valueOf(booleanValue2);
                    C46862MTl c46862MTl = new C46862MTl();
                    c46862MTl.A01 = strA0m3;
                    c46862MTl.A00 = boolValueOf;
                    c46862MTl.A02 = zAreEqual;
                    c46862MTl.A03 = booleanValue3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c34131G8i3.A00(c46862MTl, null);
                    return;
                }
                C24750yX.A0O("queryFuture");
                throw C0RU.createAndThrow();
            case 12:
                LT5 lt5 = (LT5) this.A00;
                AbstractC44811L6q.A0K(lt5).A06(PaymentsFlowStep.A1b, lt5.A0A, PaymentItemType.A0W);
                lt5.A08 = (FbpayPin) obj;
                lt5.A0I = false;
                if (lt5.mView != null) {
                    lt5.A03.setVisibility(0);
                    LT5.A07(lt5);
                    LT5.A09(lt5);
                    lt5.A1Y();
                    return;
                }
                return;
            case 13:
                Nu0 nu0 = (Nu0) this.A00;
                nu0.A02 = (InvoiceConfigResult) obj;
                Nu0.A00(nu0);
                return;
            case 14:
                ImmutableList immutableList = (ImmutableList) obj;
                Iterator it2 = ((Nu0) this.A00).A00.A00.iterator();
                while (it2.hasNext()) {
                    ((OYP) it2.next()).CSH(immutableList);
                }
                return;
            case 15:
                N0W n0w = (N0W) this.A00;
                AnonymousClass066.A00(n0w.A00);
                C58462jc c58462jcA0K2 = C18N.A0K((HT4) obj, 1705148697, -1510029212);
                if (c58462jcA0K2 != null && (strA0t = c58462jcA0K2.A0t(-2131617846)) != null && (strA0t2 = c58462jcA0K2.A0t(-198041123)) != null) {
                    n0w.A02 = strA0t2;
                    C47812Mof c47812Mof = n0w.A00;
                    PaymentsWebViewOnlinePaymentParams paymentsWebViewOnlinePaymentParams = new PaymentsWebViewOnlinePaymentParams(null, "", "", strA0t, "fb-messenger://payments/paypal_close/", false);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    PaymentsWebViewParams paymentsWebViewParams = new PaymentsWebViewParams(NDK.A00(PaymentsFlowName.P2P_SEND_OR_REQUEST), PaymentItemType.A0C, paymentsWebViewOnlinePaymentParams, AnonymousClass001.A0K(), Boolean.FALSE, "", AbstractC22362AkN.A13("paymentItemType", AbstractC22362AkN.A13("paymentsLoggingSessionData", AbstractC93764aE.A0e("paymentsWebViewOnlinePaymentParams", hashSetA0x, hashSetA0x))));
                    C45147LTb c45147LTb = c47812Mof.A00;
                    Intent intentA0E = C18N.A0E(c45147LTb.A00, PaymentsWebViewActivity.class);
                    intentA0E.putExtra("payments_webview_params", paymentsWebViewParams);
                    C18O.A0M().A0D(intentA0E, c45147LTb, 8512);
                    return;
                }
                n0w.A00.A00.A06.A00();
                C47812Mof c47812Mof2 = n0w.A00;
                ImmutableList immutableListA1K = c58462jcA0K2.A1K(2020975452, 882067735);
                C45147LTb c45147LTb2 = c47812Mof2.A00;
                c45147LTb2.A02.setNotifyOnChange(false);
                c45147LTb2.A02.clear();
                c45147LTb2.A02.addAll(immutableListA1K);
                i2 = -1296155000;
                ljj = c45147LTb2.A02;
                AbstractC17590kg.A00(ljj, i2);
                return;
            case 16:
                PaymentPhaseWrapper paymentPhaseWrapper = (PaymentPhaseWrapper) obj;
                C48698NLi c48698NLi = (C48698NLi) this.A00;
                if (paymentPhaseWrapper == null) {
                    c48698NLi.A01.CD4(null);
                    return;
                }
                c48698NLi.A02 = paymentPhaseWrapper;
                if (AbstractC44812L6r.A0t(paymentPhaseWrapper.A00).isEmpty()) {
                    C48698NLi.A00(c48698NLi);
                    return;
                } else {
                    C48698NLi.A01(c48698NLi, 0, true);
                    return;
                }
            case 17:
                ImmutableList immutableList2 = (ImmutableList) obj;
                if (immutableList2.isEmpty()) {
                    ouk = ((C48698NLi) this.A00).A01;
                    bundleA0G = null;
                } else {
                    bundleA0G = C18N.A0G();
                    PaymentPhaseWrapper paymentPhaseWrapper2 = (PaymentPhaseWrapper) C18N.A0p(immutableList2);
                    bundleA0G.putSerializable("payment_phase_style", (paymentPhaseWrapper2 == null || (c58462jc = paymentPhaseWrapper2.A00) == null || (strA0v = c58462jc.A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentPhaseType", -310905986)) == null || !strA0v.equals("IDV")) ? EnumC46558MFl.A02 : EnumC46558MFl.A03);
                    NQ3.A08(bundleA0G, "phase_list_key", immutableList2);
                    ouk = ((C48698NLi) this.A00).A01;
                }
                PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) ouk;
                if (bundleA0G != null) {
                    Intent intentA0E2 = C18N.A0E(paymentPhaseActivity, PaymentPhaseActivity.class);
                    intentA0E2.putExtras(paymentPhaseActivity.getIntent());
                    intentA0E2.putExtras(bundleA0G);
                    intentA0E2.putExtra("is_first_phase_key", false);
                    intentA0E2.addFlags(33554432);
                    AbstractC22359AkK.A16(paymentPhaseActivity, intentA0E2);
                } else {
                    paymentPhaseActivity.setResult(-1);
                }
                paymentPhaseActivity.finish();
                return;
            case 18:
                NPb nPb = (NPb) this.A00;
                LTH lth = nPb.A03;
                lth.A0h = false;
                LTH.A04(lth);
                if (CardFormParams.A01(nPb).cardFormStyleParams.hideLoadingState) {
                    return;
                }
                nPb.A03.A1X();
                return;
            case 19:
                AbstractC1519679d abstractC1519679d6 = (AbstractC1519679d) obj;
                if (abstractC1519679d6 == null || (obj3 = abstractC1519679d6.A03) == null) {
                    ((LTE) this.A00).A1X();
                    return;
                } else {
                    LTE lte = (LTE) this.A00;
                    LTE.A02((C58462jc) obj3, lte, lte.A06.A05);
                    return;
                }
            case 20:
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                ((NMB) c49755Nxi.A0A.get()).A04(PaymentsFlowStep.A1r, c49755Nxi.A0E, "payflows_success");
                AbstractC48678NGv.A01(c49755Nxi.A0I);
                return;
            case 21:
                AbstractC1519679d abstractC1519679d7 = (AbstractC1519679d) obj;
                if (abstractC1519679d7 == null || (ht46 = (HT4) abstractC1519679d7.A03) == null || (ht4A0J8 = C18N.A0J(ht46, C45729LjA.class, 3480, -743685043)) == null || (ht4A0O2 = AbstractC22353AkE.A0O(ht4A0J8, C45728Lj9.class, -204926550, 2645995, -1679727426)) == null) {
                    ((C48289Myg) this.A00).A00(ECF.A1I("Empty result"));
                    return;
                }
                C48289Myg c48289Myg = (C48289Myg) this.A00;
                HT4 ht4A0J12 = C18N.A0J(ht4A0O2, C45727Lj8.class, 264426317, -2092845199);
                if (ht4A0J12 == null) {
                    c48289Myg.A00(ECF.A1I("Could not retrieve user scope for instant game"));
                    return;
                }
                String strA0t5 = ht4A0J12.A0t(90461619);
                if (strA0t5 == null || strA0t5.equals(StrictModeDI.empty) || strA0t5.equals("")) {
                    strA0t5 = "{}";
                }
                try {
                    NQ6 nq63 = c48289Myg.A00;
                    nq63.A0T = C18N.A18(strA0t5);
                    nq63.A0I = C0RG.A0C;
                    c1ciA07 = ECF.A0M(nq63.A01);
                    oe6 = new RunnableC50017O8l(nq63);
                    c1ciA07.A06(oe6);
                    return;
                } catch (JSONException unused) {
                    NQ6.A00(c48289Myg.A00).A0J("user_scope_fetch", AbstractC10760Rg.A0Z("JSON Exception while parsing player state string: ", strA0t5));
                    c48289Myg.A00(ECF.A1I("Failed to parse fetched player data"));
                    return;
                }
            case 22:
                AbstractC1519679d abstractC1519679d8 = (AbstractC1519679d) obj;
                C47974MrP c47974MrP = (C47974MrP) A01(this, abstractC1519679d8);
                HT4 ht411 = (HT4) abstractC1519679d8.A03;
                JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                if (ht411 == null || ht411.A0T(C45742LjN.class, 56137734) == null || AbstractC22353AkE.A0N(ht411, C45742LjN.class, 56137734).A0W(C45741LjM.class, -270229262, 1833294841, 1341619325) == null) {
                    nq6 = c47974MrP.A00;
                    str = c47974MrP.A01;
                    str2 = "Failed to fetch context players";
                    str3 = "NETWORK_FAILURE";
                    NQ6.A06(nq6, str, str2, str3);
                    return;
                }
                C24750yX.A0C(AbstractC22353AkE.A0O(AbstractC22353AkE.A0N(ht411, C45742LjN.class, 56137734), C45741LjM.class, -270229262, 1833294841, 1341619325).A0c(-2036433118, C45740LjL.class, 1749644118));
                C4GG c4ggA0h2 = AbstractC93754aD.A0h(AbstractC22353AkE.A0O(AbstractC22353AkE.A0N(ht411, C45742LjN.class, 56137734), C45741LjM.class, -270229262, 1833294841, 1341619325), C45740LjL.class, -2036433118, 1749644118);
                while (c4ggA0h2.hasNext()) {
                    HT4 ht4A0V2 = AbstractC93734aB.A0V(c4ggA0h2);
                    if (ht4A0V2 != null && ht4A0V2.A0t(-1872044231) != null) {
                        try {
                            JSONObject jSONObjectA15 = AnonymousClass001.A15();
                            jSONObjectA15.put("id", ht4A0V2.A0t(-1872044231));
                            if (ht4A0V2.A0V(C45739LjK.class, -1948457399) != null) {
                                jSONObjectA15.put("name", ((HT4) ht4A0V2.A0V(C45739LjK.class, -1948457399)).A0t(1565793390));
                                if (((HT4) ht4A0V2.A0V(C45739LjK.class, -1948457399)).A0L(346045396, C45737LjI.class, -974345314) != null) {
                                    jSONObjectA15.put("photo", C18N.A0J((HT4) ht4A0V2.A0V(C45739LjK.class, -1948457399), C45737LjI.class, 346045396, -974345314).A0n());
                                } else if (((HT4) ht4A0V2.A0V(C45739LjK.class, -1948457399)).A0P(C45738LjJ.class, -528038059) != null) {
                                    jSONObjectA15.put("photo", ((HT4) ((HT4) ht4A0V2.A0V(C45739LjK.class, -1948457399)).A0P(C45738LjJ.class, -528038059)).A0n());
                                }
                            }
                            jSONArrayA122.put(jSONObjectA15);
                        } catch (JSONException e3) {
                            NQ6.A00(c47974MrP.A00).A0L("javascript_interface_error", "Could not add player to JSONArray.", e3);
                        }
                    }
                }
                nq62 = c47974MrP.A00;
                str4 = c47974MrP.A01;
                jSONObject = jSONArrayA122;
                NQ6.A05(nq62, jSONObject, str4);
                return;
            case 23:
                AbstractC1519679d abstractC1519679d9 = (AbstractC1519679d) obj;
                C48319MzD c48319MzD = (C48319MzD) this.A00;
                if (abstractC1519679d9 == null) {
                    AbstractC44810L6p.A1P("Empty result");
                    c48319MzD.A00();
                    return;
                }
                HT4 ht412 = (HT4) abstractC1519679d9.A03;
                if (ht412 != null && ht412.A0L(-2014128013, C45752LjX.class, 1486251480) != null && C18N.A0J(ht412, C45752LjX.class, -2014128013, 1486251480).A0t(-340323263) != null) {
                    NQ6.A05(c48319MzD.A00, C18N.A0J(ht412, C45752LjX.class, -2014128013, 1486251480).A0t(-340323263), c48319MzD.A01);
                    return;
                }
                nq6 = c48319MzD.A00;
                str = c48319MzD.A01;
                str2 = "Something went wrong";
                str3 = "INVALID_PARAM";
                NQ6.A06(nq6, str, str2, str3);
                return;
            case 24:
                AbstractC1519679d abstractC1519679d10 = (AbstractC1519679d) obj;
                N0L n0l = (N0L) this.A00;
                if (abstractC1519679d10 == null) {
                    n0l.A00(ECF.A1I("Empty result"));
                    return;
                }
                C45883Lln c45883Lln = (C45883Lln) abstractC1519679d10.A03;
                jSONArrayA12 = null;
                if (c45883Lln == null || c45883Lln.A0w() == null || c45883Lln.A0w().A0L(1743324417, C45723Lj4.class, -1689281204) == null || !c45883Lln.A0w().A0L(1743324417, C45723Lj4.class, -1689281204).getBooleanValue(-1302800547)) {
                    C48407N3n c48407N3n = n0l.A01;
                    C0M4 c0m43 = c48407N3n.A03;
                    c0m43.get();
                    c0m43.get();
                    ox0 = c48407N3n.A07;
                    str5 = n0l.A02;
                    str6 = "INVALID_PARAM";
                    num = C0RG.A0j;
                    str7 = "Failed to consume purchase";
                    ox0.C4g(str5, str7, num, str6);
                    return;
                }
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("consumed_entitlement", c45883Lln.A0w().A0L(1743324417, C45723Lj4.class, -1689281204).toString());
                C48407N3n c48407N3n2 = n0l.A01;
                C0M4 c0m44 = c48407N3n2.A03;
                AbstractC44810L6p.A0R(c0m44).A09(n0l.A03, mapA0w, true);
                NPc nPcA0R = AbstractC44810L6p.A0R(c0m44);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(nPcA0R.A03), "client_edit_instantgameiap_success");
                if (c62112rgA0A.isSampled()) {
                    String str15 = nPcA0R.A01;
                    NPc.A04(c62112rgA0A, nPcA0R, str15);
                    AbstractC44810L6p.A1A(C45107LOy.A00(str15), c62112rgA0A);
                    c62112rgA0A.Beo();
                }
                ox02 = c48407N3n2.A07;
                str8 = n0l.A02;
                num2 = C0RG.A0j;
                ox02.CYG(num2, jSONArrayA12, str8);
                return;
            case 25:
                AbstractC1519679d abstractC1519679d11 = (AbstractC1519679d) obj;
                C48353Mzr c48353Mzr = (C48353Mzr) this.A00;
                if (abstractC1519679d11 == null) {
                    AbstractC44810L6p.A1P("Empty result");
                    c48353Mzr.A00();
                    return;
                }
                HT4 ht413 = (HT4) abstractC1519679d11.A03;
                if (ht413 == null || ht413.A0T(C45892Llw.class, -86396688) == null || ((C45892Llw) ht413.A0T(C45892Llw.class, -86396688)).A0w() == null || ((C45892Llw) ht413.A0T(C45892Llw.class, -86396688)).A0w().A0L(-1827124451, C45754LjZ.class, -1824331711) == null) {
                    AbstractC44810L6p.A0R(c48353Mzr.A01.A03).A0A("server returned empty inventory or catalog", null, true);
                    AbstractC44810L6p.A1P("server returned empty inventory or catalog");
                    c48353Mzr.A00();
                    return;
                }
                ArrayList arrayListA0y = AbstractC22356AkH.A0y(C18N.A0J(((C45892Llw) ht413.A0T(C45892Llw.class, -86396688)).A0w(), C45754LjZ.class, -1827124451, -1824331711).A0c(555704345, C45891Llv.class, 461937147));
                HashMap mapA0w2 = AnonymousClass001.A0w();
                C4GG c4ggA0h3 = AbstractC93754aD.A0h(C18N.A0J(((C45892Llw) ht413.A0T(C45892Llw.class, -86396688)).A0w(), C45754LjZ.class, -1827124451, -1824331711), C45891Llv.class, 555704345, 461937147);
                while (c4ggA0h3.hasNext()) {
                    C45891Llv c45891Llv = (C45891Llv) c4ggA0h3.next();
                    if (c45891Llv.A0w().A0w() == null || (strA0t3 = c45891Llv.A0w().A0w().A0t(1789842481)) == null || TextUtils.isEmpty(strA0t3)) {
                        AbstractC44810L6p.A0R(c48353Mzr.A01.A03).A0A(AbstractC10760Rg.A0Z("Failed to get Google Sku from product for product_id ", c45891Llv.A0w().A0t(1753008747)), null, true);
                    } else {
                        List listA0t = (List) mapA0w2.get(strA0t3);
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            mapA0w2.put(strA0t3, listA0t);
                        }
                        listA0t.add(c45891Llv.A0w());
                        arrayListA0y.add(c45891Llv.A0w().A0t(1753008747));
                    }
                }
                if (!arrayListA0y.isEmpty()) {
                    C08060Dl c08060Dl = new C08060Dl(AnonymousClass001.A0v(mapA0w2.keySet()));
                    C48407N3n c48407N3n3 = c48353Mzr.A01;
                    ((C104794vW) c48407N3n3.A05.get()).CkM(MHC.A02, new Nv6(c48407N3n3, c48353Mzr.A02, mapA0w2), c08060Dl, null);
                    return;
                } else {
                    jSONArrayA12 = AbstractC44810L6p.A12();
                    ox02 = c48353Mzr.A01.A07;
                    str8 = c48353Mzr.A02;
                    num2 = C0RG.A01;
                    ox02.CYG(num2, jSONArrayA12, str8);
                    return;
                }
            case 26:
                AbstractC1519679d abstractC1519679d12 = (AbstractC1519679d) obj;
                C48364N0f c48364N0f = (C48364N0f) this.A00;
                C45894Lly c45894Lly = null;
                if (abstractC1519679d12 == null || (ht42 = (HT4) abstractC1519679d12.A03) == null || (ht4A0N = AbstractC22353AkE.A0N(ht42, C45765Ljk.class, -89035003)) == null || (ht4A0O = AbstractC22353AkE.A0O(ht4A0N, C45764Ljj.class, -1089019689, -1072845520, -762665717)) == null || ht4A0O.A0L(-1827124451, C45763Lji.class, -674927330) == null || (ht4A0J = C18N.A0J(ht4A0O, C45763Lji.class, -1827124451, -674927330)) == null || ht4A0J.A0L(-309474065, C45762Ljh.class, -2037820699) == null) {
                    c48364N0f.A00(ECF.A1I("Empty result"));
                    return;
                }
                HT4 ht4A0J13 = C18N.A0J(ht4A0O, C45763Lji.class, -1827124451, -674927330);
                if (ht4A0J13 != null && (ht4A0J2 = C18N.A0J(ht4A0J13, C45762Ljh.class, -309474065, -2037820699)) != null) {
                    c45894Lly = (C45894Lly) AbstractC165607oQ.A0H(ht4A0J2, C45894Lly.class, -973207924, -279408361);
                }
                if (c45894Lly == null) {
                    AbstractC44810L6p.A0R(c48364N0f.A02.A03).A07(null, c48364N0f.A04, "Failed to get product info from product id", null);
                    return;
                }
                boolean booleanValue4 = c45894Lly.getBooleanValue(1717158608);
                String strA0t6 = c45894Lly.A0w() == null ? null : c45894Lly.A0w().A0t(1789842481);
                if (booleanValue4 && !Platform.stringIsNullOrEmpty(strA0t6)) {
                    C48407N3n c48407N3n4 = c48364N0f.A02;
                    FbUserSession fbUserSession2 = c48364N0f.A01;
                    String str16 = c48364N0f.A05;
                    Activity activity = c48364N0f.A00;
                    String str17 = c48364N0f.A03;
                    C08060Dl c08060Dl2 = new C08060Dl(1);
                    Collections.addAll(c08060Dl2, strA0t6);
                    ((C104794vW) c48407N3n4.A05.get()).CkM(MHC.A02, new Nv9(activity, fbUserSession2, c45894Lly, c48407N3n4, strA0t6, str17, str16), c08060Dl2, null);
                    return;
                }
                HashMap mapA0w3 = AnonymousClass001.A0w();
                mapA0w3.put("isPurchasable", booleanValue4 ? "TRUE" : "FALSE");
                mapA0w3.put("googleSku", strA0t6);
                C48407N3n c48407N3n5 = c48364N0f.A02;
                C0M4 c0m45 = c48407N3n5.A03;
                AbstractC44810L6p.A0R(c0m45).A07(null, c48364N0f.A04, "Product is not purchasable or failed to retrieve Google Sku", mapA0w3);
                NPc nPcA0R2 = AbstractC44810L6p.A0R(c0m45);
                Boolean boolValueOf2 = Boolean.valueOf(booleanValue4);
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                linkedHashMapA10.put(MJX.A07.value, "not_purchaseable_or_null_external_product_id");
                if (boolValueOf2 != null) {
                    AbstractC93744aC.A1P("purchaseable", booleanValue4, linkedHashMapA10);
                }
                if (strA0t6 != null) {
                    linkedHashMapA10.put(MJX.A09.value, strA0t6);
                }
                NPc.A05(nPcA0R2, linkedHashMapA10);
                ox0 = c48407N3n5.A07;
                str5 = c48364N0f.A05;
                str6 = "INVALID_PARAM";
                num = C0RG.A0Y;
                str7 = "Product is not purchaseable: user has existing, active entitlement to the";
                ox0.C4g(str5, str7, num, str6);
                return;
            case 27:
                AbstractC1519679d abstractC1519679d13 = (AbstractC1519679d) obj;
                C48354Mzs c48354Mzs = (C48354Mzs) this.A00;
                if (abstractC1519679d13 == null) {
                    c48354Mzs.A00(ECF.A1I("Empty result"));
                    return;
                }
                HT4 ht414 = (HT4) abstractC1519679d13.A03;
                if (ht414 == null || ht414.A0T(C45893Llx.class, -1160118458) == null || ((C45893Llx) ht414.A0T(C45893Llx.class, -1160118458)).A0w() == null || ((C45893Llx) ht414.A0T(C45893Llx.class, -1160118458)).A0w().A0L(-1827124451, C45758Ljd.class, 84405035) == null) {
                    AbstractC44810L6p.A0R(c48354Mzs.A01.A03).A0B("Server returned null inventory or null purchases", null, true);
                    c48354Mzs.A00(ECF.A1I("Server returned null inventory or null purchases"));
                    return;
                }
                C24750yX.A0C(C18N.A0J(((C45893Llx) ht414.A0T(C45893Llx.class, -1160118458)).A0w(), C45758Ljd.class, -1827124451, 84405035).A0c(-1791517806, C45757Ljc.class, -1717257964));
                jSONArrayA12 = AbstractC44810L6p.A12();
                C4GG c4ggA0h4 = AbstractC93754aD.A0h(C18N.A0J(((C45893Llx) ht414.A0T(C45893Llx.class, -1160118458)).A0w(), C45758Ljd.class, -1827124451, 84405035), C45757Ljc.class, -1791517806, -1717257964);
                while (c4ggA0h4.hasNext()) {
                    HT4 ht4A0V3 = AbstractC93734aB.A0V(c4ggA0h4);
                    if (ht4A0V3 != null) {
                        AbstractC44811L6q.A10(ht4A0V3, C45658Lhs.class, 913316724, 1888968256);
                        JSONObject jSONObjectA01 = N6A.A01(C18N.A0I(c48354Mzs.A01.A01), (C45658Lhs) AbstractC165607oQ.A0H(ht4A0V3, C45658Lhs.class, 913316724, 1888968256));
                        if (jSONObjectA01 != null) {
                            jSONArrayA12.put(jSONObjectA01);
                        }
                    }
                }
                HashMap mapA0w4 = AnonymousClass001.A0w();
                AbstractC93744aC.A1M(jSONArrayA12, "purchases", mapA0w4);
                C48407N3n c48407N3n6 = c48354Mzs.A01;
                C0M4 c0m46 = c48407N3n6.A03;
                AbstractC44810L6p.A0R(c0m46).A0F(mapA0w4, true);
                NPc nPcA0R3 = AbstractC44810L6p.A0R(c0m46);
                String string2 = jSONArrayA12.toString();
                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(nPcA0R3.A03), C18M.A00(1112));
                if (c62112rgA0A2.isSampled()) {
                    String str18 = nPcA0R3.A01;
                    NPc.A04(c62112rgA0A2, nPcA0R3, str18);
                    C45107LOy c45107LOyA00 = C45107LOy.A00(str18);
                    AbstractC44810L6p.A1B(c45107LOyA00, "instant_game_iap_purchases");
                    AbstractC44810L6p.A1A(c45107LOyA00, c62112rgA0A2);
                    AbstractC44811L6q.A0y(c62112rgA0A2, string2 != null ? C18O.A0x("payments", string2) : C05A.A0E());
                }
                ox02 = c48407N3n6.A07;
                str8 = c48354Mzs.A02;
                num2 = C0RG.A0N;
                ox02.CYG(num2, jSONArrayA12, str8);
                return;
            case 28:
                AbstractC1519679d abstractC1519679d14 = (AbstractC1519679d) obj;
                TreeJNI treeJNIA0L4 = null;
                if (abstractC1519679d14 != null && (ht44 = (HT4) abstractC1519679d14.A03) != null) {
                    treeJNIA0L4 = ht44.A0L(-506989049, C45746LjR.class, -906466898);
                }
                if (treeJNIA0L4 == null || (ht43 = (HT4) abstractC1519679d14.A03) == null || (ht4A0J3 = C18N.A0J(ht43, C45746LjR.class, -506989049, -906466898)) == null || ht4A0J3.A0L(1622191086, C45745LjQ.class, 1772295289) == null) {
                    C48057Msr c48057Msr = (C48057Msr) this.A00;
                    AbstractC44810L6p.A1P("Failed to get queue information.");
                    C48738NPt.A06(c48057Msr.A01, c48057Msr.A02, c48057Msr.A00 + 1);
                    return;
                }
                HT4 ht4A0J14 = C18N.A0J(ht43, C45746LjR.class, -506989049, -906466898);
                if (ht4A0J14 == null || (ht4A0J4 = C18N.A0J(ht4A0J14, C45745LjQ.class, 1622191086, 1772295289)) == null || (strA0m = ht4A0J4.A0m()) == null) {
                    C48057Msr c48057Msr2 = (C48057Msr) this.A00;
                    AbstractC44810L6p.A1P("Failed to get queue information.");
                    C48738NPt.A06(c48057Msr2.A01, c48057Msr2.A02, c48057Msr2.A00 + 1);
                    return;
                } else {
                    C48057Msr c48057Msr3 = (C48057Msr) this.A00;
                    C48738NPt c48738NPt3 = c48057Msr3.A02;
                    c48738NPt3.A0J = strA0m;
                    Timer timer = new Timer();
                    c48738NPt3.A0L = timer;
                    timer.scheduleAtFixedRate(new OLG(c48057Msr3.A01, c48738NPt3), 0L, (long) Math.floor(3000.0d));
                    return;
                }
            case 29:
                ((C47844MpF) this.A00).A00.A0J = null;
                return;
            case 30:
                AbstractC1519679d abstractC1519679d15 = (AbstractC1519679d) obj;
                C46977MYw c46977MYw = null;
                c46977MYw = null;
                c46977MYw = null;
                if (((abstractC1519679d15 == null || (c45888Lls = (C45888Lls) abstractC1519679d15.A03) == null || (c45749LjUA0w2 = c45888Lls.A0w()) == null) ? null : c45749LjUA0w2.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesOfflineMatchStatusType", 1489066924)) == null) {
                    c47977MrS = (C47977MrS) this.A00;
                    AbstractC44810L6p.A1P("Failed to get offline match query result");
                } else {
                    C45888Lls c45888Lls2 = (C45888Lls) abstractC1519679d15.A03;
                    if (c45888Lls2 == null || (c45749LjUA0w = c45888Lls2.A0w()) == null || (strA0v2 = c45749LjUA0w.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGamesOfflineMatchStatusType", 1489066924)) == null) {
                        return;
                    }
                    int iHashCode = strA0v2.hashCode();
                    if (iHashCode != -1149187101) {
                        if (iHashCode == 1158493097) {
                            if (strA0v2.equals("USER_ALREADY_IN_THREAD")) {
                                c48738NPt = ((C47977MrS) this.A00).A01;
                                string = c48738NPt.A0I;
                                C48738NPt.A09(c48738NPt, string);
                                return;
                            }
                            return;
                        }
                        if (iHashCode != 2066319421 || !strA0v2.equals("FAILED")) {
                            return;
                        }
                        c47977MrS = (C47977MrS) this.A00;
                        AbstractC44810L6p.A1P("Failed to get offline match query result");
                    } else {
                        if (!strA0v2.equals("SUCCESS")) {
                            return;
                        }
                        C45749LjU c45749LjUA0w3 = c45888Lls2.A0w();
                        if (c45749LjUA0w3 != null && c45749LjUA0w3.A0L(265360233, C45748LjT.class, -593961058) != null) {
                            C45749LjU c45749LjUA0w4 = c45888Lls2.A0w();
                            if (c45749LjUA0w4 != null && (ht4A0J6 = C18N.A0J(c45749LjUA0w4, C45748LjT.class, 265360233, -593961058)) != null && (ht4A0K = AbstractC165647oU.A0K(ht4A0J6, C45781Lk0.class, -1164932365, -35878956)) != null) {
                                String strA0t7 = ht4A0K.A0t(-1687995983);
                                int intValue = ht4A0K.getIntValue(1116903569);
                                String strA0t8 = ht4A0K.A0t(1666478383);
                                Enum enumA0h = ht4A0K.A0h(MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1116948426);
                                String string3 = enumA0h != null ? enumA0h.toString() : null;
                                String strA0t9 = ht4A0K.A0t(176257872);
                                C46977MYw c46977MYw2 = new C46977MYw();
                                c46977MYw2.A01 = strA0t9;
                                c46977MYw2.A00 = intValue;
                                c46977MYw2.A02 = strA0t8;
                                c46977MYw2.A03 = string3;
                                c46977MYw2.A04 = strA0t7;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c46977MYw = c46977MYw2;
                            }
                            C47977MrS c47977MrS2 = (C47977MrS) this.A00;
                            if (c46977MYw != null) {
                                C48738NPt c48738NPt4 = c47977MrS2.A01;
                                FbUserSession fbUserSession3 = c47977MrS2.A00;
                                c1ciA07 = C273418w.A07(c48738NPt4.A05);
                                oe6 = new OE6(fbUserSession3, c46977MYw, c48738NPt4);
                                c1ciA07.A06(oe6);
                                return;
                            }
                            return;
                        }
                        c47977MrS = (C47977MrS) this.A00;
                        AbstractC44810L6p.A1P("Failed to get offline match context token");
                    }
                }
                c48738NPt = c47977MrS.A01;
                Context context = c48738NPt.A01;
                if (context != null) {
                    string = context.getResources().getString(2132031310);
                    C48738NPt.A09(c48738NPt, string);
                    return;
                }
                return;
            case 31:
                AbstractC1519679d abstractC1519679d16 = (AbstractC1519679d) obj;
                C46977MYw c46977MYw3 = null;
                c46977MYw3 = null;
                c46977MYw3 = null;
                c46977MYw3 = null;
                c46977MYw3 = null;
                if (abstractC1519679d16 == null || (c45890Llu = (C45890Llu) abstractC1519679d16.A03) == null || c45890Llu.A0w() == null || (c45889LltA0w = c45890Llu.A0w()) == null || c45889LltA0w.A0w() == null) {
                    return;
                }
                C45889Llt c45889LltA0w2 = c45890Llu.A0w();
                String strA0v3 = (c45889LltA0w2 == null || (c45751LjWA0w3 = c45889LltA0w2.A0w()) == null) ? null : c45751LjWA0w3.A0v(GraphQLStringDefUtil.A00(), "GraphQLInstantGsMatchingQueueStatus", -29061408);
                C45889Llt c45889LltA0w3 = c45890Llu.A0w();
                if (c45889LltA0w3 != null && (c45751LjWA0w = c45889LltA0w3.A0w()) != null && c45751LjWA0w.A0L(265360233, C45750LjV.class, 180702499) != null) {
                    C45889Llt c45889LltA0w4 = c45890Llu.A0w();
                    if (c45889LltA0w4 != null && (c45751LjWA0w2 = c45889LltA0w4.A0w()) != null && (ht4A0J7 = C18N.A0J(c45751LjWA0w2, C45750LjV.class, 265360233, 180702499)) != null && (ht4A0K2 = AbstractC165647oU.A0K(ht4A0J7, C45781Lk0.class, -1164932365, -35878956)) != null) {
                        String strA0m4 = ht4A0K2.A0m();
                        int intValue2 = ht4A0K2.getIntValue(1116903569);
                        String strA0t10 = ht4A0K2.A0t(1666478383);
                        Enum enumA0h2 = ht4A0K2.A0h(MJ1.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1116948426);
                        String string4 = enumA0h2 != null ? enumA0h2.toString() : null;
                        String strA0t11 = ht4A0K2.A0t(176257872);
                        C46977MYw c46977MYw4 = new C46977MYw();
                        c46977MYw4.A01 = strA0t11;
                        c46977MYw4.A00 = intValue2;
                        c46977MYw4.A02 = strA0t10;
                        c46977MYw4.A03 = string4;
                        c46977MYw4.A04 = strA0m4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c46977MYw3 = c46977MYw4;
                    }
                } else if (strA0v3 == null) {
                    return;
                }
                C47976MrR c47976MrR = (C47976MrR) this.A00;
                if (!"FULL".equals(strA0v3)) {
                    if ("FAILED".equals(strA0v3)) {
                        c48738NPt2 = c47976MrR.A01;
                        c48738NPt2.A0J = null;
                        Timer timer2 = c48738NPt2.A0L;
                        if (timer2 != null) {
                            timer2.cancel();
                        }
                        C48738NPt.A07(c48738NPt2);
                        i3 = c48738NPt2.A00;
                        if (i3 >= 0) {
                            c1ciA07 = C273418w.A07(c48738NPt2.A05);
                            oc6 = new OC6(c47976MrR.A00, c48738NPt2);
                            oe6 = oc6;
                        }
                        c48738NPt2.A00 = i3 + 1;
                        C48738NPt.A06(c47976MrR.A00, c48738NPt2, 0);
                        return;
                    }
                    return;
                }
                c48738NPt2 = c47976MrR.A01;
                Timer timer3 = c48738NPt2.A0L;
                if (timer3 != null) {
                    timer3.cancel();
                }
                C48738NPt.A07(c48738NPt2);
                if (c46977MYw3 == null) {
                    c48738NPt2.A0J = null;
                    i3 = c48738NPt2.A00;
                    if (i3 >= 0) {
                        c1ciA07 = C273418w.A07(c48738NPt2.A05);
                        oc6 = new OC5(c47976MrR.A00, c48738NPt2);
                        oe6 = oc6;
                    }
                    c48738NPt2.A00 = i3 + 1;
                    C48738NPt.A06(c47976MrR.A00, c48738NPt2, 0);
                    return;
                }
                FbUserSession fbUserSession4 = c47976MrR.A00;
                c1ciA07 = C273418w.A07(c48738NPt2.A05);
                oe6 = new OE6(fbUserSession4, c46977MYw3, c48738NPt2);
                c1ciA07.A06(oe6);
                return;
            case 32:
                AbstractC1519679d abstractC1519679d17 = (AbstractC1519679d) obj;
                C47972MrN c47972MrN = (C47972MrN) this.A00;
                if (abstractC1519679d17 == null) {
                    Throwable thA1I = ECF.A1I("Empty result");
                    NQ6 nq64 = c47972MrN.A00;
                    NQ6.A00(nq64).A0L("javascript_interface_error", "Could not fetch connected players.", thA1I);
                    NQ6.A06(nq64, c47972MrN.A01, "Failed to fetch connected players", "NETWORK_FAILURE");
                    return;
                }
                C45886Llq c45886Llq = (C45886Llq) abstractC1519679d17.A03;
                if (c45886Llq == null || c45886Llq.A0w() == null || c45886Llq.A0w().A0N(C45735LjG.class, -250594450) == null || ((HT4) c45886Llq.A0w().A0N(C45735LjG.class, -250594450)).A0L(1934313696, C45734LjF.class, -656654375) == null) {
                    nq6 = c47972MrN.A00;
                    str = c47972MrN.A01;
                    str2 = "Failed to fetch connected players";
                    str3 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    NQ6.A06(nq6, str, str2, str3);
                    return;
                }
                JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
                nq62 = c47972MrN.A00;
                nq62.A0H = AbstractC165607oQ.A0x(C18N.A0J((HT4) c45886Llq.A0w().A0N(C45735LjG.class, -250594450), C45734LjF.class, 1934313696, -656654375), C45885Llp.class, -278707588, 296595435);
                C4GG c4ggA0h5 = AbstractC93754aD.A0h(C18N.A0J((HT4) c45886Llq.A0w().A0N(C45735LjG.class, -250594450), C45734LjF.class, 1934313696, -656654375), C45885Llp.class, -278707588, 296595435);
                while (c4ggA0h5.hasNext()) {
                    C45885Llp c45885Llp = (C45885Llp) c4ggA0h5.next();
                    if (c45885Llp.A0t(-1872044231) != null) {
                        try {
                            JSONObject jSONObjectA152 = AnonymousClass001.A15();
                            jSONObjectA152.put("id", c45885Llp.A0t(-1872044231));
                            if (c45885Llp.A0w() != null) {
                                jSONObjectA152.put("name", c45885Llp.A0w().A0l());
                            }
                            if (c45885Llp.A0w() != null && c45885Llp.A0w().A0L(346045396, C45731LjC.class, 2086134937) != null) {
                                jSONObjectA152.put("photo", C18N.A0J(c45885Llp.A0w(), C45731LjC.class, 346045396, 2086134937).A0n());
                            } else if (c45885Llp.A0w() != null && c45885Llp.A0w().A0P(C45732LjD.class, -1037909773) != null) {
                                jSONObjectA152.put("photo", ((HT4) c45885Llp.A0w().A0P(C45732LjD.class, -1037909773)).A0n());
                            }
                            jSONArrayA123.put(jSONObjectA152);
                        } catch (JSONException e4) {
                            NQ6.A00(nq62).A0L("javascript_interface_error", "Could not add player to JSONArray.", e4);
                        }
                    }
                }
                str4 = c47972MrN.A01;
                jSONObject = jSONArrayA123;
                NQ6.A05(nq62, jSONObject, str4);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AbstractC1519679d abstractC1519679d18 = (AbstractC1519679d) obj;
                C47973MrO c47973MrO = (C47973MrO) A01(this, abstractC1519679d18);
                C45887Llr c45887Llr = (C45887Llr) abstractC1519679d18.A03;
                JSONObject jSONObjectA153 = AnonymousClass001.A15();
                String strA0t12 = null;
                if (c45887Llr != null) {
                    try {
                    } catch (JSONException e5) {
                        NQ6.A00(c47973MrO.A00).A0L("javascript_interface_error", "getSignedPlayerInfo JSON decoding error.", e5);
                    }
                    if (c45887Llr.A0w() != null) {
                        strA0t4 = c45887Llr.A0w().A0t(-1872044231);
                    } else {
                        strA0t4 = null;
                        if (c45887Llr != null) {
                        }
                        jSONObjectA153.put("playerID", strA0t4);
                        jSONObjectA153.put("signature", strA0t12);
                        nq62 = c47973MrO.A00;
                        str4 = c47973MrO.A01;
                        jSONObject = jSONObjectA153;
                    }
                    if (c45887Llr.A0w() != null) {
                        strA0t12 = c45887Llr.A0w().A0t(1991322732);
                    }
                    jSONObjectA153.put("playerID", strA0t4);
                    jSONObjectA153.put("signature", strA0t12);
                    nq62 = c47973MrO.A00;
                    str4 = c47973MrO.A01;
                    jSONObject = jSONObjectA153;
                }
                NQ6.A05(nq62, jSONObject, str4);
                return;
            default:
                AbstractC1519679d abstractC1519679d19 = (AbstractC1519679d) obj;
                if (abstractC1519679d19 == null || (ht47 = (HT4) abstractC1519679d19.A03) == null || (ht4A0J9 = C18N.A0J(ht47, C45814Lkc.class, 3480, -1538157823)) == null || ht4A0J9.A0W(C45813Lkb.class, 935978801, 2645995, 2122948877) == null) {
                    C47839MpA c47839MpA = (C47839MpA) this.A00;
                    AbstractC44810L6p.A1P("Empty result");
                    c1ciA07 = ECF.A0M(c47839MpA.A00.A01);
                    oe6 = new RunnableC50013O8h(c47839MpA);
                } else {
                    C47839MpA c47839MpA2 = (C47839MpA) this.A00;
                    HT4 ht4A0J15 = C18N.A0J(ht47, C45814Lkc.class, 3480, -1538157823);
                    if (ht4A0J15 == null || (ht4A0O3 = AbstractC22353AkE.A0O(ht4A0J15, C45813Lkb.class, 935978801, 2645995, 2122948877)) == null || ht4A0O3.A0t(231447402) == null) {
                        AbstractC44810L6p.A1P("Could not retrieve player token for instant game");
                        c1ciA07 = ECF.A0M(c47839MpA2.A00.A01);
                        oe6 = new RunnableC50013O8h(c47839MpA2);
                    } else {
                        NQ6 nq65 = c47839MpA2.A00;
                        Locale localeA04 = ((C1D3) nq65.A08.get()).A04();
                        nq65.A0K = AbstractC10760Rg.A0b(localeA04.getLanguage(), localeA04.getCountry(), '_');
                        nq65.A0L = ht4A0O3.A0t(231447402);
                        if (ht4A0O3.A0L(264426317, C45810LkY.class, 647263550) == null || C18N.A0J(ht4A0O3, C45810LkY.class, 264426317, 647263550).A0L(879968211, C45809LkX.class, 506320738) == null) {
                            nq65.A0M = ht4A0O3.A0t(1565793390);
                            if (ht4A0O3.A0L(346045396, C45811LkZ.class, 218407404) != null) {
                                treeJNIA0P = ht4A0O3.A0L(346045396, C45811LkZ.class, 218407404);
                            } else if (ht4A0O3.A0P(C45812Lka.class, -1631954769) != null) {
                                treeJNIA0P = ht4A0O3.A0P(C45812Lka.class, -1631954769);
                            }
                            nq65.A0N = ((HT4) treeJNIA0P).A0n();
                        } else {
                            HT4 ht4A0J16 = C18N.A0J(C18N.A0J(ht4A0O3, C45810LkY.class, 264426317, 647263550), C45809LkX.class, 879968211, 506320738);
                            nq65.A0M = ht4A0J16.A0t(1654273320);
                            if (ht4A0J16.A0L(-1397269620, C45808LkW.class, -439633406) != null) {
                                nq65.A0N = C18N.A0J(ht4A0J16, C45808LkW.class, -1397269620, -439633406).A0n();
                            }
                            ht4A0J16.A0v(GraphQLStringDefUtil.A00(), "GraphQLGamesServiceUserStatusType", -384980514);
                            nq65.A0G = new C46713MMt();
                        }
                        c1ciA07 = ECF.A0M(nq65.A01);
                        oe6 = new RunnableC50012O8g(c47839MpA2);
                    }
                }
                c1ciA07.A06(oe6);
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) throws Resources.NotFoundException {
        NLV nlvA0M;
        String str;
        NQ6 nq6;
        String str2;
        String str3;
        switch (this.f2744$t) {
            case 1:
                PIIActivity pIIActivity = (PIIActivity) this.A00;
                AbstractC44810L6p.A0M(pIIActivity.A0Z).A02("pii_single_page_query_failure", th.toString());
                pIIActivity.A3I(pIIActivity.A0U, pIIActivity.getResources().getString(2132026272), pIIActivity.getResources().getString(2132031825));
                return;
            case 2:
                PIIActivity pIIActivity2 = (PIIActivity) this.A00;
                AbstractC44810L6p.A0M(pIIActivity2.A0Z).A02("pii_initial_query_failure", th.toString());
                pIIActivity2.A3I(pIIActivity2.A0T, pIIActivity2.getResources().getString(2132026272), pIIActivity2.getResources().getString(2132031825));
                C18N.A0V(pIIActivity2.A0d).markerEnd(508639163, (short) 3);
                return;
            case 3:
                nlvA0M = AbstractC44810L6p.A0M(((C48094MtY) this.A00).A01);
                str = "pii_form_status_mutation_failure";
                nlvA0M.A02(str, th.toString());
                return;
            case 4:
                nlvA0M = AbstractC44810L6p.A0M(((C48095MtZ) this.A00).A01);
                str = "pii_nux_mutation_failure";
                nlvA0M.A02(str, th.toString());
                return;
            case 5:
            case 6:
            case 11:
            default:
                return;
            case 7:
                C24750yX.A0G(th, 0);
                NLa nLa = (NLa) this.A00;
                synchronized (nLa) {
                    nLa.A0C = null;
                    nLa.A0D = null;
                    C47935Mqm c47935Mqm = nLa.A0B;
                    if (c47935Mqm == null) {
                        c47935Mqm = new C47935Mqm();
                        nLa.A0B = c47935Mqm;
                    }
                    c47935Mqm.A01 = true;
                    SetSettingsParams setSettingsParams = nLa.A0A;
                    if (setSettingsParams == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c47935Mqm.A00 = setSettingsParams.A00;
                    nLa.A0A = null;
                    int i = nLa.A00;
                    if (i >= 5 || nLa.A0G) {
                        nLa.A00 = 0;
                        nLa.A01 = 4000L;
                    } else {
                        nLa.A00 = i + 1;
                        nLa.A01 = Math.min(2 * nLa.A01, 600000L);
                        NLa.A01(nLa);
                    }
                }
                return;
            case 8:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("PageGlobalNotificationPrefsSynchronizer", "Notification Dot Mutation failed: %s", th);
                ((NLa) this.A00).A0D = null;
                return;
            case 9:
            case 10:
                CalendarExportUpsellActivity calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                return;
            case 12:
                LT5 lt5 = (LT5) this.A00;
                AbstractC44811L6q.A0K(lt5).A08(PaymentsFlowStep.A1b, lt5.A0A, PaymentItemType.A0W, th);
                lt5.A0I = false;
                if (lt5.mView != null) {
                    ServiceException serviceExceptionA00 = ServiceException.A00(th);
                    FbUserSession fbUserSession = lt5.A06;
                    AnonymousClass066.A00(fbUserSession);
                    AbstractC48732NOf.A00(lt5.A00, fbUserSession, serviceExceptionA00, new C46344Lxa(lt5, 2));
                    return;
                }
                return;
            case 13:
                Iterator it = ((Nu0) this.A00).A00.A00.iterator();
                while (it.hasNext()) {
                    ((OYP) it.next()).Bx1();
                }
                return;
            case 14:
                Iterator it2 = ((Nu0) this.A00).A00.A00.iterator();
                while (it2.hasNext()) {
                    ((OYP) it2.next()).CSG();
                }
                return;
            case 15:
                N0W n0w = (N0W) this.A00;
                AnonymousClass066.A00(n0w.A00);
                n0w.A00.A00.A06.A00();
                C47812Mof c47812Mof = n0w.A00;
                C45147LTb c45147LTb = c47812Mof.A00;
                FbUserSession fbUserSession2 = c45147LTb.A01;
                AnonymousClass066.A00(fbUserSession2);
                AbstractC48732NOf.A01(c45147LTb.A00, fbUserSession2, new C46344Lxa(c47812Mof, 3), th);
                return;
            case 17:
                GraphQLError graphQLErrorFromException = GraphServicesExceptionMigrationAdapter.getGraphQLErrorFromException(th);
                if (graphQLErrorFromException != null && graphQLErrorFromException.apiErrorCode == 10121) {
                    PaymentPhaseActivity paymentPhaseActivity = (PaymentPhaseActivity) ((C48698NLi) this.A00).A01;
                    paymentPhaseActivity.A02.setVisibility(8);
                    paymentPhaseActivity.A03.setVisibility(8);
                    paymentPhaseActivity.A01.setVisibility(0);
                    PaymentPhaseActivity.A1A(paymentPhaseActivity);
                    FbUserSession fbUserSession3 = paymentPhaseActivity.A05;
                    AnonymousClass066.A00(fbUserSession3);
                    AbstractC93764aE.A13(fbUserSession3, paymentPhaseActivity, th);
                    AbstractC48732NOf.A01(paymentPhaseActivity, fbUserSession3, AbstractC48732NOf.A00, th);
                    return;
                }
                break;
            case 16:
                ((C48698NLi) this.A00).A01.CD4(th);
                return;
            case 18:
                NPb nPb = (NPb) this.A00;
                if (CardFormParams.A01(nPb).cardFormStyleParams.hideLoadingState) {
                    return;
                }
                nPb.A03.A1X();
                return;
            case 19:
                ((LTE) this.A00).A1X();
                return;
            case 20:
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                c49755Nxi.A05.setVisibility(8);
                c49755Nxi.A01.setAlpha(1.0f);
                ((NMB) c49755Nxi.A0A.get()).A05(PaymentsFlowStep.A1r, c49755Nxi.A0E, th);
                return;
            case 21:
                ((C48289Myg) A01(this, th)).A00(th);
                return;
            case 22:
                C47974MrP c47974MrP = (C47974MrP) A01(this, th);
                nq6 = c47974MrP.A00;
                NQ6.A00(nq6).A0L("javascript_interface_error", "Could not fetch context players.", th);
                str2 = c47974MrP.A01;
                str3 = "Failed to fetch context players";
                NQ6.A06(nq6, str2, str3, "NETWORK_FAILURE");
                return;
            case 23:
                ((C48319MzD) A01(this, th)).A00();
                return;
            case 24:
                ((N0L) A01(this, th)).A00(th);
                return;
            case 25:
                ((C48353Mzr) A01(this, th)).A00();
                return;
            case 26:
                ((C48364N0f) A01(this, th)).A00(th);
                return;
            case 27:
                ((C48354Mzs) A01(this, th)).A00(th);
                return;
            case 28:
                C48057Msr c48057Msr = (C48057Msr) A01(this, th);
                C48738NPt.A06(c48057Msr.A01, c48057Msr.A02, c48057Msr.A00 + 1);
                return;
            case 29:
            case 31:
                C24750yX.A0G(th, 0);
                return;
            case 30:
                C48738NPt c48738NPt = ((C47977MrS) A01(this, th)).A01;
                Context context = c48738NPt.A01;
                if (context != null) {
                    C48738NPt.A09(c48738NPt, context.getResources().getString(2132031310));
                    return;
                }
                return;
            case 32:
                C47972MrN c47972MrN = (C47972MrN) A01(this, th);
                nq6 = c47972MrN.A00;
                NQ6.A00(nq6).A0L("javascript_interface_error", "Could not fetch connected players.", th);
                str2 = c47972MrN.A01;
                str3 = "Failed to fetch connected players";
                NQ6.A06(nq6, str2, str3, "NETWORK_FAILURE");
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C47973MrO c47973MrO = (C47973MrO) A01(this, th);
                NQ6 nq62 = c47973MrO.A00;
                NQ6.A00(nq62).A0L("javascript_interface_error", "Could not retrieve signed player info.", th);
                NQ6.A06(nq62, c47973MrO.A01, "Could not retrieve signed player info.", "NETWORK_FAILURE");
                return;
            case 34:
                C47839MpA c47839MpA = (C47839MpA) A01(this, th);
                ECF.A0M(c47839MpA.A00.A01).A06(new RunnableC50013O8h(c47839MpA));
                return;
        }
    }
}
