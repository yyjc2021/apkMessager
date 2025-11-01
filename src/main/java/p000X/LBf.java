package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.plugins.adminactions.mutedmemberbanner.MutedMemberBannerImplementation;
import com.facebook.messaging.communitymessaging.plugins.communityinfo.secondarydata.communitydata.CommunityData;
import com.facebook.messaging.communitymessaging.plugins.events.secondarydata.eventsdata.EventsData;
import com.facebook.messaging.communitymessaging.plugins.threadsettings.communitydata.ChannelCommunityData;
import com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation;
import com.facebook.messaging.data.repository.threadsummary.interfaces.ThreadSummaryDataModel;
import com.facebook.messaging.data.repository.user.UserDataModel;
import com.facebook.messaging.interop.plugins.banner.xacsunset.XacSunsetImplementation;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.orca.R;
import com.facebook.p116ui.legacynavbar.LegacyNavigationBar;
import com.facebook.payments.auth.AuthenticationActivity;
import com.facebook.payments.auth.pin.newpinv2.PaymentsPinHeaderV2View;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.offsite.models.message.CheckoutShutdownRequest;
import com.facebookpay.offsite.models.message.GsonUtils;
import com.facebookpay.offsite.models.message.MessageType$Companion;
import com.facebookpay.offsite.models.message.PaymentResponseWithAdditionalData;
import com.facebookpay.paypal.model.PaypalConsentLaunchParams;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LBf implements Observer {

    /* renamed from: $t */
    public final int f2686$t;
    public final Object A00;

    public LBf(SettableFuture settableFuture, int i) {
        this.f2686$t = i;
        if (53 - i != 0) {
            this.A00 = settableFuture;
        } else {
            this.A00 = settableFuture;
        }
    }

    public static LBf A00(Object obj, int i) {
        return new LBf(obj, i);
    }

    public static String A01(CharSequence charSequence, String str) {
        return TextUtils.isEmpty(charSequence) ? "" : str;
    }

    public static void A02(LifecycleOwner lifecycleOwner, LiveData liveData, int i) {
        liveData.observe(lifecycleOwner, new LBf(lifecycleOwner, i));
    }

    public static void A03(LifecycleOwner lifecycleOwner, LiveData liveData, Object obj, int i) {
        liveData.observe(lifecycleOwner, new LBf(obj, i));
    }

    public static final void A04(C46101LqC c46101LqC, NG9 ng9, String str) {
        NOT notA00 = NOT.A00();
        Context context = ng9.A00;
        C48213Mw2 c48213Mw2 = ng9.A07;
        C99424kh c99424kh = ng9.A0D;
        notA00.A07(ng9.A01, N4V.A00(context, c46101LqC, c48213Mw2, c99424kh, null, str, NQJ.A00(c48213Mw2, c99424kh).value));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1067:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:787:0x0633  */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0707  */
    /* JADX WARN: Removed duplicated region for block: B:882:0x090a  */
    /* JADX WARN: Removed duplicated region for block: B:893:0x092d  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onChanged(Object obj) throws NumberFormatException {
        LVK lvkBKL;
        C34131G8i c34131G8i;
        String str;
        LiveData liveData;
        LiveData liveData2;
        C49850O1c c49850O1c;
        boolean zBooleanValue;
        EditText editText;
        C45035LLd c45035LLd;
        C48193Mvh c48193Mvh;
        String message;
        Object obj2;
        String message2;
        C28471Ev c28471Ev;
        InterfaceC90164Io interfaceC90164Io;
        C1DO c1do;
        MZY mzy;
        LVK lvkBKL2;
        String str2;
        Runnable odb;
        Long l;
        C45034LLc c45034LLc;
        ThreadSummary threadSummary;
        TextView textView;
        String str3;
        Map map;
        LLJ llj;
        MediatorLiveData mediatorLiveData;
        NPO npoA03;
        Object objA02;
        Fragment fragment;
        EditText editText2;
        List list;
        Object objValueOf;
        Exception excA06;
        LLI lli;
        String str4;
        Exception excA062;
        AbstractC62992t9 abstractC62992t9;
        Throwable th;
        Observer observer;
        Object obj3;
        C48371N0o c48371N0o;
        Fragment fragment2;
        NPO npo;
        Bundle bundleA0G;
        TextView textView2;
        String str5;
        MediatorLiveData mediatorLiveData2;
        MutableLiveData mutableLiveData;
        MediatorLiveData mediatorLiveData3;
        MutableLiveData mutableLiveData2;
        switch (this.f2686$t) {
            case 0:
                ((InterfaceC89424Fb) this.A00).DGA(obj);
                return;
            case 1:
                NPO npo2 = (NPO) obj;
                C24750yX.A0G(npo2, 0);
                if (NPO.A05(npo2) || (obj2 = npo2.A01) == null) {
                    NG9 ng9 = (NG9) this.A00;
                    NHE.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A0E(), false), NQJ.A00(ng9.A07, ng9.A0D), ng9, null, "INVALID_CARD_FETCH_RESPONSE");
                    Throwable th2 = npo2.A02;
                    if (th2 == null || (message = th2.getMessage()) == null) {
                        return;
                    }
                    AbstractC99534ks.A00(EnumC99524kr.A06, ng9.A0J, null, null, ng9.A07.A03.A03, message);
                    return;
                }
                List list2 = (List) obj2;
                if (list2 != null) {
                    NG9 ng92 = (NG9) this.A00;
                    C99434ki c99434ki = ng92.A0J;
                    C48213Mw2 c48213Mw2 = ng92.A07;
                    String str6 = c48213Mw2.A03.A03;
                    Map mapA08 = NQC.A08(list2);
                    C24750yX.A0G(c99434ki, 0);
                    C18P.A1I(str6, mapA08);
                    Integer num = C0RG.A01;
                    Integer num2 = C0RG.A1G;
                    Integer num3 = C0RG.A00;
                    C99544kt c99544kt = new C99544kt(num2, num2, num3, num, str6);
                    c99544kt.A01("fetch_type", C24750yX.A04("Payment"));
                    c99544kt.A01("fetched_fields", C5I4.A03.A01(mapA08, new C111075It(C5IV.A01, OIQ.A00)));
                    AbstractC44810L6p.A1D(c99544kt, c99434ki);
                    C22571Anq c22571Anq = c48213Mw2.A0F;
                    List listA0s = AbstractC12100Xa.A0s(list2, new LAc(new C50194OGc(5), 0));
                    C24750yX.A0G(listA0s, 0);
                    c22571Anq.A00 = listA0s;
                    AbstractC44810L6p.A1D(AbstractC47035MbF.A00(ng92, C0RG.A02, C0RG.A04, num3, num3), ng92.A0J);
                    InterfaceC50561OYr interfaceC50561OYr = ng92.A0K;
                    if (interfaceC50561OYr != null && interfaceC50561OYr.getActivity() != null) {
                        NEQ neq = NEQ.A00;
                        A04(new C46101LqC(null, null, null, null, null, null, null, null, null, null, neq.A00(ng92, null), false), ng92, "BIO_CHECK_INIT");
                        try {
                            Integer num4 = C0RG.A0C;
                            C48688NKo c48688NKo = new C48688NKo(num4, num4, C0RG.A0N);
                            ng92.A07.A06.A00 = c48688NKo;
                            A04(new C46101LqC(null, null, null, null, null, null, null, null, null, null, C05A.A05(C05A.A07(AbstractC22356AkH.A1b("bio_type", C48688NKo.A00(c48688NKo), C18N.A17("bio_permission", C48688NKo.A01(c48688NKo)))), neq.A00(ng92, null)), false), ng92, "BIO_CHECK_SUCCESS");
                        } catch (Exception e) {
                            message2 = e.getMessage();
                            if (message2 == null) {
                                message2 = "Unknown error occurred during biometric check";
                            }
                        }
                        C99424kh c99424kh = ng92.A0D;
                        c28471Ev = AbstractC47622MlR.A04;
                        interfaceC90164Io = c99424kh.A00;
                        c1do = C1DO.A0A;
                        if (interfaceC90164Io.AcC(c28471Ev, c1do)) {
                            C28471Ev c28471Ev2 = AbstractC47622MlR.A02;
                            InterfaceC90164Io interfaceC90164Io2 = c99424kh.A00;
                            if (interfaceC90164Io2.AcC(c28471Ev2, c1do) || interfaceC90164Io2.AcC(AbstractC47622MlR.A03, c1do)) {
                                C44832L7p.A01(ng92, ng92.A0S, 44);
                            } else {
                                MbC.A00(ng92);
                            }
                        }
                        if (NHG.A02(ng92) || (mzy = ng92.A0B) == null) {
                            return;
                        }
                        mzy.A02();
                        return;
                    }
                    message2 = "Activity is null";
                    A04(new C46101LqC(null, null, null, null, null, null, null, null, null, null, AbstractC44813L6s.A0m("ERROR_MSG", message2, NEQ.A00.A00(ng92, null)), false), ng92, "BIO_CHECK_FAIL");
                    C99424kh c99424kh2 = ng92.A0D;
                    c28471Ev = AbstractC47622MlR.A04;
                    interfaceC90164Io = c99424kh2.A00;
                    c1do = C1DO.A0A;
                    if (interfaceC90164Io.AcC(c28471Ev, c1do)) {
                    }
                    if (NHG.A02(ng92)) {
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 2:
                LVA lva = (LVA) this.A00;
                C24750yX.areEqual(lva.A06, null);
                InterfaceC50561OYr interfaceC50561OYr2 = lva.mFragmentController;
                if (interfaceC50561OYr2 != null && (lvkBKL = interfaceC50561OYr2.BKL()) != null && lvkBKL.A0H() != null) {
                    LVA.A03(lva);
                }
                LVA.A02(lva);
                return;
            case 3:
                String strA0v = AbstractC22356AkH.A0v(obj);
                LVA lva2 = (LVA) this.A00;
                InterfaceC50561OYr interfaceC50561OYr3 = lva2.mFragmentController;
                if (interfaceC50561OYr3 == null || (lvkBKL2 = interfaceC50561OYr3.BKL()) == null || lvkBKL2.A0H() == null) {
                    return;
                }
                if (C18N.A1X(NOo.A00(), 36322731696803164L)) {
                    NH4.A08(lva2);
                    throw AnonymousClass001.A0R("getSelectedProductConfig");
                }
                CheckoutShutdownRequest checkoutShutdownRequest = new CheckoutShutdownRequest(strA0v, MessageType$Companion.CHECKOUT_SHUTDOWN_REQUEST, System.currentTimeMillis());
                C46942MXj c46942MXj = lva2.A03;
                if (c46942MXj == null) {
                    str2 = "jSInjector";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                String toJson = GsonUtils.INSTANCE.getToJson(checkoutShutdownRequest);
                WeakReference weakReference = c46942MXj.A03;
                if (weakReference != null) {
                    LVK lvk = (LVK) weakReference.get();
                    Locale locale = Locale.ROOT;
                    Charset charset = StandardCharsets.UTF_8;
                    C24750yX.A0D(charset);
                    C49069Nfz c49069Nfz = new C49069Nfz(C18N.A0x(locale, "fbpay.sendMessage(\"%s\")", AbstractC44811L6q.A1a(AbstractC44811L6q.A0l(AbstractC93744aC.A1Z(toJson, charset)), 1)));
                    if (lvk != null) {
                        odb = new ODB(c49069Nfz, c46942MXj, lvk);
                        N7R.A00(odb);
                        return;
                    }
                    return;
                }
                str2 = "browserLiteWebView";
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 4:
                BugReportFragment bugReportFragment = (BugReportFragment) this.A00;
                String str7 = (String) obj;
                bugReportFragment.A03.A0X = str7;
                BugReportFragment.A05(bugReportFragment);
                BugReportFragment.A06(bugReportFragment, str7);
                return;
            case 5:
                EnumC40006IyV enumC40006IyV = (EnumC40006IyV) obj;
                C24750yX.A0G(enumC40006IyV, 0);
                ((C46944MXl) this.A00).A00(enumC40006IyV);
                return;
            case 6:
                ((C2JG) this.A00).A05(new HV6(obj, 49));
                return;
            case 7:
                Community community = (Community) obj;
                C24750yX.A0G(community, 0);
                Boolean bool = community.A0N;
                if (bool == null || (l = community.A0Q) == null || !bool.equals(false)) {
                    return;
                }
                MutedMemberBannerImplementation mutedMemberBannerImplementation = (MutedMemberBannerImplementation) this.A00;
                long jLongValue = l.longValue();
                if (jLongValue > AbstractC93734aB.A07(C18P.A0P().now()) || jLongValue == -1) {
                    mutedMemberBannerImplementation.A01 = true;
                    mutedMemberBannerImplementation.A06.CrY("cm_channel_list_muted_member_banner", null, false);
                    return;
                } else {
                    if (mutedMemberBannerImplementation.A01) {
                        mutedMemberBannerImplementation.A01 = false;
                        mutedMemberBannerImplementation.A06.Br8("cm_channel_list_muted_member_banner");
                        return;
                    }
                    return;
                }
            case 8:
                C24750yX.A0G(obj, 0);
                c34131G8i = ((CommunityData) this.A00).A02;
                str = null;
                c34131G8i.A00(obj, str);
                return;
            case 9:
                C24750yX.A0G(obj, 0);
                c34131G8i = ((EventsData) this.A00).A04;
                str = "event_list";
                c34131G8i.A00(obj, str);
                return;
            case 10:
                C24750yX.A0G(obj, 0);
                c34131G8i = ((ChannelCommunityData) this.A00).A04;
                str = null;
                c34131G8i.A00(obj, str);
                return;
            case 11:
                ThreadSummaryDataModel threadSummaryDataModel = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel, 0);
                SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = (SecretConversationLegacyOpenThreadBannerImplementation) this.A00;
                SecretConversationLegacyOpenThreadBannerImplementation.A01(secretConversationLegacyOpenThreadBannerImplementation, threadSummaryDataModel.A00, secretConversationLegacyOpenThreadBannerImplementation.A00);
                return;
            case 12:
                ThreadSummary threadSummary2 = ((ThreadSummaryDataModel) obj).A00;
                if (threadSummary2 != null) {
                    c45034LLc = (C45034LLc) this.A00;
                    c45034LLc.A04 = threadSummary2;
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C4GG c4ggA0e = C18N.A0e(threadSummary2.A1B);
                    while (c4ggA0e.hasNext()) {
                        hashSetA0x.add(((ThreadParticipant) c4ggA0e.next()).A05.A0G);
                    }
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    HashMap map2 = c45034LLc.A05;
                    Iterator itA0t = C18O.A0t(map2);
                    while (itA0t.hasNext()) {
                        Object objA0o = C18N.A0o(itA0t);
                        if (!hashSetA0x.contains(objA0o)) {
                            linkedHashSetA1B.add(objA0o);
                        }
                    }
                    for (Object obj4 : linkedHashSetA1B) {
                        c45034LLc.A06.remove(obj4);
                        LiveData liveData3 = (LiveData) c45034LLc.A05.remove(obj4);
                        if (liveData3 != null) {
                            c45034LLc.removeSource(liveData3);
                        }
                    }
                    LinkedHashSet<UserKey> linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                    Iterator itA0z = C18N.A0z(hashSetA0x);
                    while (itA0z.hasNext()) {
                        Object objA0o2 = C18N.A0o(itA0z);
                        if (!map2.containsKey(objA0o2)) {
                            linkedHashSetA1B2.add(objA0o2);
                        }
                    }
                    for (UserKey userKey : linkedHashSetA1B2) {
                        LiveData liveDataA00 = c45034LLc.A02.A00(userKey);
                        c45034LLc.A05.put(userKey, liveDataA00);
                        c45034LLc.addSource(liveDataA00, A00(c45034LLc, 13));
                    }
                    threadSummary = c45034LLc.A04;
                    if (threadSummary == null) {
                        HashMap map3 = c45034LLc.A06;
                        if (map3.size() >= threadSummary.A1B.size()) {
                            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                            Iterator itA10 = AnonymousClass001.A10(map3);
                            while (itA10.hasNext()) {
                                builderA0x.add(C18P.A0g(itA10));
                            }
                            c45034LLc.setValue(new BTS(threadSummary, C1C4.A01(builderA0x)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 13:
                User user = ((UserDataModel) obj).A00;
                if (user == null) {
                    return;
                }
                c45034LLc = (C45034LLc) this.A00;
                HashMap map4 = c45034LLc.A05;
                UserKey userKey2 = user.A0n;
                if (!map4.containsKey(userKey2)) {
                    return;
                }
                c45034LLc.A06.put(userKey2, user);
                threadSummary = c45034LLc.A04;
                if (threadSummary == null) {
                }
                break;
            case 14:
                ThreadSummaryDataModel threadSummaryDataModel2 = (ThreadSummaryDataModel) obj;
                C24750yX.A0G(threadSummaryDataModel2, 0);
                XacSunsetImplementation xacSunsetImplementation = (XacSunsetImplementation) this.A00;
                XacSunsetImplementation.A00(xacSunsetImplementation.A03, xacSunsetImplementation, threadSummaryDataModel2.A00, xacSunsetImplementation.A00);
                return;
            case 15:
                NPO npo3 = (NPO) obj;
                if (NPO.A05(npo3)) {
                    AuthenticationActivity authenticationActivity = (AuthenticationActivity) this.A00;
                    C48315Mz9 c48315Mz9 = authenticationActivity.A0F;
                    AnonymousClass066.A00(authenticationActivity.A01);
                    c48315Mz9.A00();
                    Throwable th3 = npo3.A02;
                    if (th3 != null) {
                        C18960nH.A08(AuthenticationActivity.class, "User cancel error!", th3, C18N.A1Z());
                    }
                } else if (NPO.A07(npo3)) {
                    C48315Mz9 c48315Mz92 = ((AuthenticationActivity) this.A00).A0F;
                    MGQ mgq = MGQ.PLATFORM_TRUST_TOKEN;
                    Object obj5 = npo3.A01;
                    C06D.A02(obj5);
                    String str8 = (String) obj5;
                    Preconditions.checkNotNull(str8);
                    c48315Mz92.A01.Cur(AbstractC44813L6s.A04(str8, mgq));
                }
                AuthenticationActivity.A1A((AuthenticationActivity) this.A00);
                return;
            case 16:
                NPO npo4 = (NPO) obj;
                if (NPO.A05(npo4)) {
                    NOm nOm = (NOm) this.A00;
                    nOm.A07.A04.A00();
                    Throwable th4 = npo4.A02;
                    if (th4 != null) {
                        C18960nH.A08(NOm.class, "User cancel error!", th4, C18N.A1Z());
                        NNb nNb = nOm.A06;
                        MV9 mv9 = nOm.A07;
                        nNb.A08(PaymentsFlowStep.A1j, mv9.A02, mv9.A03, th4);
                    }
                } else if (NPO.A07(npo4)) {
                    NOm nOm2 = (NOm) this.A00;
                    NNb nNb2 = nOm2.A06;
                    MV9 mv92 = nOm2.A07;
                    nNb2.A06(PaymentsFlowStep.A1j, mv92.A02, mv92.A03);
                    NEb nEb = nOm2.A07.A04;
                    MGQ mgq2 = MGQ.PLATFORM_TRUST_TOKEN;
                    Object obj6 = npo4.A01;
                    C06D.A02(obj6);
                    String str9 = (String) obj6;
                    Preconditions.checkNotNull(str9);
                    C46349Lxf c46349Lxf = nEb.A00;
                    c46349Lxf.A06.A00(mgq2, str9);
                    c46349Lxf.A0A.set(MG4.SUCCESS);
                }
                NOm.A01((NOm) this.A00);
                return;
            case 17:
                C46896MVe c46896MVe = (C46896MVe) obj;
                LTU ltu = (LTU) this.A00;
                View viewA01 = AbstractC07540Bh.A01(ltu.mView, R.id._name_removed__res_0x7f0b171c);
                if (viewA01 != null) {
                    String str10 = c46896MVe.A06;
                    if (viewA01 instanceof LegacyNavigationBar) {
                        ((LegacyNavigationBar) viewA01).D5Z(str10);
                    }
                }
                PaymentsPinHeaderV2View paymentsPinHeaderV2View = ltu.A0G;
                if (paymentsPinHeaderV2View != null) {
                    paymentsPinHeaderV2View.A00.setText(c46896MVe.A05);
                    String str11 = c46896MVe.A03;
                    MX3 mx3 = c46896MVe.A00;
                    if (mx3 != null) {
                        List list3 = mx3.A01;
                        if (list3.isEmpty()) {
                            PaymentsPinHeaderV2View paymentsPinHeaderV2View2 = ltu.A0G;
                            AnonymousClass066.A00(ltu.A0A);
                            paymentsPinHeaderV2View2.A01.setText(str11);
                        } else {
                            MT8 mt8 = (MT8) list3.get(0);
                            PaymentsPinHeaderV2View paymentsPinHeaderV2View3 = ltu.A0G;
                            AnonymousClass066.A00(ltu.A0A);
                            int i = mt8.A01;
                            String strSubstring = str11.substring(i, mt8.A00 + i);
                            String str12 = mt8.A02;
                            if (TextUtils.isEmpty(str12)) {
                                str12 = "https://www.facebook.com/help/663265547498941";
                            }
                            paymentsPinHeaderV2View3.A01(new C49845O0x(ltu, 0), str11, strSubstring, str12);
                        }
                    }
                    textView.setText(str3);
                    return;
                }
                textView = ltu.A08;
                if (textView != null) {
                    str3 = c46896MVe.A02;
                    textView.setText(str3);
                    return;
                }
                return;
            case 18:
                str3 = (String) obj;
                textView = ((LTU) this.A00).A0I;
                textView.setText(str3);
                return;
            case 19:
                PaymentResponseWithAdditionalData paymentResponseWithAdditionalData = (PaymentResponseWithAdditionalData) obj;
                if (paymentResponseWithAdditionalData == null || (map = paymentResponseWithAdditionalData.additionalData) == null) {
                    return;
                }
                C47902MqC c47902MqC = (C47902MqC) this.A00;
                if (map.get("UNINJECT_MERCHANT_JS") != null) {
                    LVA lva3 = c47902MqC.A00;
                    if (lva3.A08 != null) {
                        NH4.A08(lva3);
                        throw AnonymousClass001.A0R("clear");
                    }
                    C46942MXj c46942MXj2 = lva3.A03;
                    if (c46942MXj2 != null) {
                        WeakReference weakReference2 = c46942MXj2.A03;
                        if (weakReference2 != null) {
                            LVK lvk2 = (LVK) weakReference2.get();
                            if (lvk2 != null) {
                                odb = new O7R(lvk2);
                                N7R.A00(odb);
                                return;
                            }
                            return;
                        }
                        str2 = "browserLiteWebView";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    return;
                }
                return;
            case 20:
                NPO npo5 = (NPO) obj;
                C24750yX.A0G(npo5, 0);
                Integer num5 = npo5.A00;
                int iIntValue = num5 == null ? -1 : num5.intValue();
                str2 = "launchParams";
                if (iIntValue == 1) {
                    O1H o1h = C95914eP.A08().A02;
                    llj = (LLJ) this.A00;
                    LoggingContext loggingContext = llj.A05;
                    if (loggingContext != null) {
                        PaypalConsentLaunchParams paypalConsentLaunchParams = llj.A06;
                        if (paypalConsentLaunchParams != null) {
                            long j = Long.parseLong(paypalConsentLaunchParams.A05);
                            Throwable th5 = npo5.A02;
                            LinkedHashMap linkedHashMapA10 = C18N.A10();
                            if (th5 != null) {
                                linkedHashMapA10.put("error_message", AbstractC22810u3.A00(th5));
                            }
                            O1H.A00(ECF.A0I(C18O.A0A(o1h.A00, "client_submit_ecppaypalconversion_fail"), 38), loggingContext, new C29714Dx7(7, j, linkedHashMapA10, loggingContext));
                            mediatorLiveData = llj.A09;
                            npoA03 = NPO.A03(null, th5);
                            mediatorLiveData.setValue(npoA03);
                            LLJ.A02(llj, false);
                            Fragment fragment3 = llj.mParentFragment;
                            C24750yX.A0K(fragment3, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                            ((C09Z) fragment3).A0z();
                            return;
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("loggingContext");
                } else {
                    if (iIntValue != 0) {
                        return;
                    }
                    O1H o1h2 = C95914eP.A08().A02;
                    llj = (LLJ) this.A00;
                    LoggingContext loggingContext2 = llj.A05;
                    if (loggingContext2 != null) {
                        PaypalConsentLaunchParams paypalConsentLaunchParams2 = llj.A06;
                        if (paypalConsentLaunchParams2 != null) {
                            O1H.A00(ECF.A0I(C18O.A0A(o1h2.A00, "client_submit_ecppaypalconversion_success"), 40), loggingContext2, new C29714Dx7(9, Long.parseLong(paypalConsentLaunchParams2.A05), null, loggingContext2));
                            mediatorLiveData = llj.A09;
                            npoA03 = NPO.A02(null);
                            mediatorLiveData.setValue(npoA03);
                            LLJ.A02(llj, false);
                            Fragment fragment32 = llj.mParentFragment;
                            C24750yX.A0K(fragment32, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                            ((C09Z) fragment32).A0z();
                            return;
                        }
                        C24750yX.A0O(str2);
                    }
                    C24750yX.A0O("loggingContext");
                }
                throw C0RU.createAndThrow();
            case 21:
                liveData = ((LLs) ((O1Z) this.A00).A00).A03;
                liveData.setValue(obj);
                return;
            case 22:
                liveData2 = ((LLs) this.A00).A03;
                liveData2.postValue(obj);
                return;
            case 23:
                NPO npo6 = (NPO) obj;
                if (NPO.A07(npo6)) {
                    O1V o1v = (O1V) this.A00;
                    Object obj7 = npo6.A01;
                    C06D.A02(obj7);
                    O1V.A00(o1v, (MPZ) obj7);
                    return;
                }
                if (NPO.A05(npo6)) {
                    C45044LLm c45044LLm = ((O1V) this.A00).A02;
                    objA02 = npo6.A02;
                    C06D.A02(objA02);
                    mutableLiveData = c45044LLm.A01;
                    objValueOf = new ND8(objA02);
                    mutableLiveData2 = mutableLiveData;
                    mutableLiveData2.postValue(objValueOf);
                    return;
                }
                return;
            case 24:
                C82663sU c82663sU = (C82663sU) obj;
                LLC llc = (LLC) this.A00;
                String string = llc.requireArguments().getString("AUTH_EXTENSION_ID");
                C48643NDz c48643NDz = (C48643NDz) c82663sU.A00;
                if (TextUtils.isEmpty(string)) {
                    llc.AUg((Bundle) c82663sU.A01, c48643NDz, null);
                    return;
                }
                C06D.A02(c48643NDz);
                Object obj8 = c82663sU.A01;
                N3L n3lA09 = C95914eP.A09();
                llc.requireArguments();
                MPW mpw = n3lA09.A05;
                if (string.equals("ENABLE_PIN")) {
                    N2K n2k = mpw.A00;
                    C49850O1c c49850O1c2 = new C49850O1c();
                    c49850O1c2.A00 = n2k;
                    c49850O1c = c49850O1c2;
                } else {
                    if (!string.equals("DISABLE_PIN")) {
                        throw AbstractC10760Rg.A06("extension not found ", string);
                    }
                    N2K n2k2 = mpw.A00;
                    C49849O1b c49849O1b = new C49849O1b();
                    c49849O1b.A00 = n2k2;
                    c49850O1c = c49849O1b;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                llc.A02 = c49850O1c;
                LiveData liveDataDBk = c49850O1c.DBk(llc.requireArguments(), c48643NDz);
                liveDataDBk.observe(llc, new C48886Nci(5, c48643NDz, obj8, liveDataDBk, llc));
                return;
            case 25:
                ((LLC) this.A00).AUg(null, null, (Throwable) obj);
                return;
            case 26:
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
            default:
                c48371N0o = (C48371N0o) obj;
                fragment2 = (Fragment) this.A00;
                c48371N0o.A01(fragment2);
                return;
            case 27:
                C82663sU c82663sU2 = (C82663sU) obj;
                Fragment fragment4 = (Fragment) this.A00;
                N3L n3lA092 = C95914eP.A09();
                Object obj9 = c82663sU2.A00;
                C06D.A02(obj9);
                Fragment fragmentA00 = n3lA092.A08.A00((Bundle) c82663sU2.A01, (String) obj9);
                C0A7 c0a7A0L = AbstractC22358AkJ.A0L(fragment4);
                c0a7A0L.A0P(fragmentA00, R.id._name_removed__res_0x7f0b018f);
                c0a7A0L.A06();
                return;
            case 28:
                Throwable th6 = (Throwable) obj;
                if (th6 != null) {
                    LLM llm = (LLM) this.A00;
                    LLM.A03(llm, llm.A01.A03() ? "fbpay_verify_paypa_fail" : "fbpay_verify_cvv_fail");
                }
                if ((th6 instanceof OKB) && ((OKB) th6).mNumRemainingAttempts <= 0) {
                    fragment = (Fragment) this.A00;
                } else {
                    if (th6 == null) {
                        return;
                    }
                    fragment = (Fragment) this.A00;
                    Bundle bundleRequireArguments = fragment.requireArguments();
                    C06D.A02(bundleRequireArguments);
                    if (!bundleRequireArguments.getBoolean("AUTH_FLOW_UTIL_SHOULD_OPEN_PAYPAL_LOGIN_DIRECTLY", false)) {
                        return;
                    }
                }
                LifecycleOwner lifecycleOwner = fragment.mParentFragment;
                if (lifecycleOwner instanceof InterfaceC50543OXt) {
                    ((InterfaceC50543OXt) lifecycleOwner).C6N(th6);
                    return;
                }
                return;
            case 29:
                LLM llm2 = (LLM) this.A00;
                View view = llm2.A00.A01;
                zBooleanValue = ((Boolean) obj).booleanValue();
                view.setVisibility(AbstractC165627oS.A01(zBooleanValue ? 1 : 0));
                editText = llm2.A00.A03;
                editText.setEnabled(!zBooleanValue);
                return;
            case 30:
                NPO npo7 = (NPO) obj;
                if (NPO.A07(npo7)) {
                    LLM llm3 = (LLM) this.A00;
                    LLM.A03(llm3, llm3.A01.A03() ? "fbpay_verify_paypal_success" : "fbpay_verify_cvv_success");
                    N6Y.A00(llm3.A00.A03);
                    Object obj10 = npo7.A01;
                    C06D.A02(obj10);
                    C48643NDz c48643NDz2 = (C48643NDz) ((C82663sU) obj10).A00;
                    Object obj11 = npo7.A01;
                    C06D.A02(obj11);
                    Bundle bundle = (Bundle) ((C82663sU) obj11).A01;
                    LifecycleOwner lifecycleOwner2 = llm3.mParentFragment;
                    if (lifecycleOwner2 instanceof InterfaceC50543OXt) {
                        ((InterfaceC50543OXt) lifecycleOwner2).C6M(bundle, c48643NDz2);
                        return;
                    }
                    return;
                }
                return;
            case 31:
                C82663sU c82663sU3 = (C82663sU) obj;
                C46895MVd c46895MVd = (C46895MVd) c82663sU3.A00;
                if (c46895MVd != null) {
                    LLM llm4 = (LLM) this.A00;
                    Toolbar toolbar = llm4.A00.A09;
                    String str13 = c46895MVd.A06;
                    C06D.A02(str13);
                    AbstractC47408Mhd.A00(llm4.requireArguments(), toolbar, str13, NOo.A02());
                    TextView textView3 = llm4.A00.A08;
                    String str14 = c46895MVd.A04;
                    C06D.A02(str14);
                    textView3.setText(StringFormatUtil.formatStrLocaleSafe(str14, llm4.requireArguments().getString(llm4.A01.A03() ? "PAYPAL_HIDDEN_EMAIL" : "CARD_INFO", "")));
                    TextView textView4 = llm4.A00.A04;
                    String str15 = c46895MVd.A02;
                    if (!TextUtils.isEmpty(str15)) {
                        textView4.setText(str15);
                    }
                    Button button = llm4.A00.A02;
                    String str16 = c46895MVd.A01;
                    if (!TextUtils.isEmpty(str16)) {
                        button.setText(str16);
                    }
                    TextView textView5 = llm4.A00.A07;
                    String str17 = c46895MVd.A03;
                    if (!TextUtils.isEmpty(str17)) {
                        textView5.setText(str17);
                    }
                    MX3 mx3A00 = c46895MVd.A00;
                    if (mx3A00 == null) {
                        String str18 = c46895MVd.A05;
                        MT8 mt82 = new MT8();
                        mt82.A00 = 0;
                        mt82.A01 = 0;
                        mt82.A02 = "https://www.facebook.com/help/pay?ref=learn_more";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        mx3A00 = AbstractC47410Mhf.A00(str18, Collections.singletonList(mt82));
                    }
                    llm4.A00.A06.setText(mx3A00.A00(new C49854O1g(this)));
                    AbstractC36439HSu.A1E(llm4.A00.A06);
                    if (c82663sU3.A01 == null || (list = c46895MVd.A07) == null || list.isEmpty()) {
                        llm4.A00.A05.setVisibility(8);
                    } else {
                        llm4.A00.A05.setVisibility(0);
                        llm4.A00.A05.setText(StringFormatUtil.formatStrLocaleSafe(C18N.A0w(list, 0), llm4.requireArguments().getString(llm4.A01.A03() ? "PAYPAL_HIDDEN_EMAIL" : "CARD_INFO", "")));
                    }
                    llm4.A00.A03.requestFocus();
                    llm4.A00.A03.setFocusable(true);
                    editText2 = llm4.A00.A03;
                    N6Y.A01(editText2);
                    return;
                }
                return;
            case 32:
                npo = (NPO) obj;
                mediatorLiveData2 = ((LLr) this.A00).A02;
                objValueOf = Boolean.valueOf(NPO.A06(npo));
                mutableLiveData2 = mediatorLiveData2;
                mutableLiveData2.postValue(objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                bundleA0G = C18N.A0G();
                LLr lLr = (LLr) this.A00;
                String str19 = lLr.A09;
                if (str19 != null) {
                    bundleA0G.putString("AUTH_FLOW_UTIL_CVV_CREDENTIAL_ENTERED", str19);
                }
                mediatorLiveData3 = lLr.A03;
                objA02 = NPO.A02(new C82663sU(obj, bundleA0G));
                mutableLiveData = mediatorLiveData3;
                objValueOf = new ND8(objA02);
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.postValue(objValueOf);
                return;
            case 34:
                NPO npo8 = (NPO) obj;
                if (NPO.A05(npo8)) {
                    LLr lLr2 = (LLr) this.A00;
                    if (lLr2.A08 != null && (excA06 = C95914eP.A0A().A01.A06(lLr2.A08.A03)) != null) {
                        C18960nH.A0H("DefaultAuthTicketManager", "Delete AT from ATM func", excA06);
                    }
                    MediatorLiveData mediatorLiveData4 = lLr2.A04;
                    objValueOf = npo8.A02;
                    C06D.A02(objValueOf);
                    mutableLiveData2 = mediatorLiveData4;
                    mutableLiveData2.postValue(objValueOf);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                LLI lli2 = (LLI) this.A00;
                C46910MVx c46910MVx = lli2.A00;
                C06D.A02(c46910MVx);
                View view2 = c46910MVx.A00;
                zBooleanValue = ((Boolean) obj).booleanValue();
                view2.setVisibility(AbstractC165627oS.A01(zBooleanValue ? 1 : 0));
                editText = lli2.A00.A02;
                editText.setEnabled(!zBooleanValue);
                return;
            case 36:
                NPO npo9 = (NPO) obj;
                if (NPO.A07(npo9)) {
                    lli = (LLI) this.A00;
                    C46910MVx c46910MVx2 = lli.A00;
                    C06D.A02(c46910MVx2);
                    N6Y.A00(c46910MVx2.A02);
                    Object obj12 = npo9.A01;
                    C06D.A02(obj12);
                    C48643NDz c48643NDz3 = (C48643NDz) ((C82663sU) obj12).A00;
                    Object obj13 = npo9.A01;
                    C06D.A02(obj13);
                    Bundle bundle2 = (Bundle) ((C82663sU) obj13).A01;
                    LifecycleOwner lifecycleOwner3 = lli.mParentFragment;
                    if (lifecycleOwner3 instanceof InterfaceC50543OXt) {
                        ((InterfaceC50543OXt) lifecycleOwner3).C6M(bundle2, c48643NDz3);
                    }
                    Object obj14 = npo9.A01;
                    C06D.A02(obj14);
                    if (((C82663sU) obj14).A00 != null) {
                        str4 = "fbpay_verify_pin_success";
                        LLI.A01(lli, str4);
                        return;
                    }
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                lli = (LLI) this.A00;
                if (!lli.A01.A05() || obj == null) {
                    return;
                }
                str4 = "fbpay_verify_pin_fail";
                LLI.A01(lli, str4);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C48193Mvh c48193Mvh2 = (C48193Mvh) obj;
                LLI lli3 = (LLI) this.A00;
                C46910MVx c46910MVx3 = lli3.A00;
                C06D.A02(c46910MVx3);
                c46910MVx3.A00.setVisibility(8);
                Toolbar toolbar2 = lli3.A00.A0A;
                String str20 = c48193Mvh2.A06;
                String strA01 = A01(str20, str20);
                C06D.A02(strA01);
                AbstractC47408Mhd.A00(lli3.requireArguments(), toolbar2, strA01, NOo.A02());
                TextView textView6 = lli3.A00.A09;
                String str21 = c48193Mvh2.A05;
                textView6.setText(A01(str21, str21));
                lli3.A00.A04.setText(c48193Mvh2.A00.A00(new C49855O1h(this)));
                AbstractC36439HSu.A1E(lli3.A00.A04);
                String str22 = c48193Mvh2.A01;
                if (!TextUtils.isEmpty(A01(str22, str22))) {
                    C46910MVx c46910MVx4 = lli3.A00;
                    C06D.A02(c46910MVx4);
                    TextView textView7 = c46910MVx4.A08;
                    String str23 = c48193Mvh2.A01;
                    textView7.setText(A01(str23, str23));
                }
                TextView textView8 = lli3.A00.A05;
                String str24 = c48193Mvh2.A02;
                textView8.setVisibility(TextUtils.isEmpty(A01(str24, str24)) ? 8 : 0);
                TextView textView9 = lli3.A00.A05;
                String str25 = c48193Mvh2.A02;
                textView9.setText(A01(str25, str25));
                boolean zA04 = lli3.A01.A04();
                C46910MVx c46910MVx5 = lli3.A00;
                C06D.A02(c46910MVx5);
                if (zA04) {
                    Button button2 = c46910MVx5.A01;
                    String str26 = c48193Mvh2.A07;
                    button2.setText(A01(str26, str26));
                    textView2 = lli3.A00.A07;
                    str5 = c48193Mvh2.A03;
                } else {
                    textView2 = c46910MVx5.A06;
                    str5 = c48193Mvh2.A04;
                }
                textView2.setText(A01(str5, str5));
                C46910MVx c46910MVx6 = lli3.A00;
                C06D.A02(c46910MVx6);
                c46910MVx6.A02.requestFocus();
                lli3.A00.A02.setFocusable(true);
                EditText editText3 = lli3.A00.A02;
                editText3.setImeOptions(editText3.getImeOptions() | 33554432);
                editText2 = lli3.A00.A02;
                N6Y.A01(editText2);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                npo = (NPO) obj;
                mediatorLiveData2 = ((LLt) this.A00).A02;
                objValueOf = Boolean.valueOf(NPO.A06(npo));
                mutableLiveData2 = mediatorLiveData2;
                mutableLiveData2.postValue(objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                bundleA0G = null;
                mediatorLiveData3 = ((LLt) this.A00).A03;
                objA02 = NPO.A02(new C82663sU(obj, bundleA0G));
                mutableLiveData = mediatorLiveData3;
                objValueOf = new ND8(objA02);
                mutableLiveData2 = mutableLiveData;
                mutableLiveData2.postValue(objValueOf);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                NPO npo10 = (NPO) obj;
                if (NPO.A05(npo10)) {
                    LLt lLt = (LLt) this.A00;
                    if (lLt.A08 != null && (excA062 = C95914eP.A0A().A01.A06(lLt.A08.A03)) != null) {
                        C18960nH.A0H("DefaultAuthTicketManager", "Delete AT from ATM func", excA062);
                    }
                    Throwable th7 = npo10.A02;
                    if ((th7 instanceof OKB) && ((OKB) th7).mNumRemainingAttempts == 0) {
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putBoolean("AUTH_FLOW_UTIL_PIN_LOCKED", true);
                        ND8.A00(lLt.A03, NPO.A02(new C82663sU(null, bundleA0G2)));
                    }
                    MediatorLiveData mediatorLiveData5 = lLt.A04;
                    C06D.A02(th7);
                    mediatorLiveData5.postValue(th7);
                    return;
                }
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c45035LLd = (C45035LLd) this.A00;
                c45035LLd.A01 = (Throwable) obj;
                C45035LLd.A00(c45035LLd);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                MVN mvn = (MVN) obj;
                c48193Mvh = new C48193Mvh();
                c48193Mvh.A06 = mvn.A06;
                c48193Mvh.A05 = mvn.A05;
                String str27 = mvn.A01;
                c48193Mvh.A00 = AbstractC47410Mhf.A00(A01(str27, str27), Collections.emptyList());
                c48193Mvh.A01 = mvn.A02;
                c48193Mvh.A07 = mvn.A00;
                c48193Mvh.A03 = mvn.A04;
                List list4 = c48193Mvh.A08;
                list4.clear();
                String str28 = mvn.A03;
                if (!TextUtils.isEmpty(str28)) {
                    list4.add(str28);
                }
                c45035LLd = (C45035LLd) this.A00;
                c45035LLd.A00 = c48193Mvh;
                C45035LLd.A00(c45035LLd);
                return;
            case 44:
                C46896MVe c46896MVe2 = (C46896MVe) obj;
                c48193Mvh = new C48193Mvh();
                c48193Mvh.A06 = c46896MVe2.A06;
                c48193Mvh.A05 = c46896MVe2.A05;
                MX3 mx3A002 = c46896MVe2.A00;
                if (mx3A002 == null) {
                    String str29 = c46896MVe2.A03;
                    mx3A002 = AbstractC47410Mhf.A00(A01(str29, str29), Collections.emptyList());
                }
                c48193Mvh.A00 = mx3A002;
                c48193Mvh.A01 = c46896MVe2.A04;
                c48193Mvh.A04 = c46896MVe2.A02;
                List list5 = c48193Mvh.A08;
                list5.clear();
                List list6 = c46896MVe2.A07;
                if (list6 != null) {
                    list5.addAll(list6);
                }
                c45035LLd = (C45035LLd) this.A00;
                c45035LLd.A00 = c48193Mvh;
                C45035LLd.A00(c45035LLd);
                return;
            case 45:
                NNO nno = (NNO) this.A00;
                c48371N0o = (C48371N0o) obj;
                fragment2 = nno.A00;
                if (fragment2 == null) {
                    FragmentActivity fragmentActivity = nno.A01;
                    C06D.A02(fragmentActivity);
                    C46883MUi c46883MUi = c48371N0o.A02;
                    if (c46883MUi == null) {
                        N3L n3lA093 = C95914eP.A09();
                        new NNO(NNO.A07, null, fragmentActivity, n3lA093, n3lA093.A0A).A03(c48371N0o.A04, c48371N0o.A05, c48371N0o.A06);
                        return;
                    }
                    C06D.A02(fragmentActivity);
                    Executor executor = c48371N0o.A06;
                    AbstractC57294Skh abstractC57294Skh = c48371N0o.A00;
                    C06D.A02(abstractC57294Skh);
                    C48701NLn c48701NLn = new C48701NLn(abstractC57294Skh, fragmentActivity, executor);
                    c48371N0o.A03 = c48701NLn;
                    C58563TSr c58563TSr = c48371N0o.A01;
                    C06D.A02(c58563TSr);
                    c48701NLn.A02(c58563TSr, c46883MUi);
                    C95914eP.A09().A04.Beu("display_biometric_dialog", NHS.A02(c48371N0o.A05.A00));
                    return;
                }
                c48371N0o.A01(fragment2);
                return;
            case 46:
                liveData2 = (LiveData) this.A00;
                liveData2.postValue(obj);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                Throwable th8 = ((NPO) obj).A02;
                if (!(th8 instanceof OKB) || ((OKB) th8).mNumRemainingAttempts != 0) {
                    return;
                }
                break;
            case 47:
                M7G m7g = ((N0O) this.A00).A01.A02;
                NKp.A02(m7g.A03.A00, m7g);
                return;
            case 49:
                C95914eP.A09().A02((Fragment) this.A00).A03(null, (MPX) obj, null);
                return;
            case 51:
                MYx mYx = (MYx) obj;
                Fragment fragment5 = (Fragment) this.A00;
                HT8 ht8 = new HT8(fragment5.requireActivity());
                ht8.A0M(mYx.A03);
                ht8.A05(mYx.A00);
                ht8.A0D(new NQZ(mYx, fragment5, 16), mYx.A02);
                ht8.A0B(new NQZ(mYx, fragment5, 15), mYx.A01);
                AbstractC22355AkG.A17(ht8);
                return;
            case 52:
                C45047LLp c45047LLp = (C45047LLp) this.A00;
                MediatorLiveData mediatorLiveData6 = c45047LLp.A03;
                mediatorLiveData6.removeSource(c45047LLp.A01);
                objValueOf = new ND8(obj);
                mutableLiveData2 = mediatorLiveData6;
                mutableLiveData2.postValue(objValueOf);
                return;
            case 53:
                abstractC62992t9 = (AbstractC62992t9) this.A00;
                NPO npo11 = (NPO) obj;
                if (NPO.A07(npo11)) {
                    Object obj15 = npo11.A01;
                    C06D.A02(obj15);
                    abstractC62992t9.set(((MX4) obj15).A00);
                    return;
                } else {
                    if (NPO.A05(npo11)) {
                        if (npo11 == null) {
                            abstractC62992t9.setException(AnonymousClass001.A0R("fbpayResourceWrapper in PTT validation is null"));
                        }
                        th = npo11.A02;
                        C06D.A02(th);
                        abstractC62992t9.setException(th);
                        return;
                    }
                    return;
                }
            case 54:
                OXB oxb = (OXB) this.A00;
                NPO npo12 = (NPO) obj;
                if (NPO.A07(npo12)) {
                    Object obj16 = npo12.A01;
                    C06D.A02(obj16);
                    oxb.CN9((String) obj16);
                    return;
                } else {
                    Throwable c46678MLg = npo12.A02;
                    if (c46678MLg == null) {
                        c46678MLg = new C46678MLg("An unknown error was thrown during the authorization process");
                    }
                    oxb.CN7(null, null, c46678MLg);
                    return;
                }
            case 55:
                ND8 nd8 = (ND8) obj;
                if (nd8 == null || nd8.A00) {
                    return;
                }
                nd8.A00 = true;
                Object obj17 = nd8.A01;
                if (obj17 != null) {
                    ((Observer) this.A00).onChanged(obj17);
                    return;
                }
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                NPO npo13 = (NPO) obj;
                if (NPO.A07(npo13)) {
                    AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A00;
                    Object obj18 = npo13.A01;
                    C06D.A02(obj18);
                    abstractC62992t92.set(obj18);
                    return;
                }
                if (NPO.A05(npo13)) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    th = npo13.A02;
                    if (th == null) {
                        throw AnonymousClass001.A0O();
                    }
                    abstractC62992t9.setException(th);
                    return;
                }
                return;
            case 57:
                NPO npo14 = (NPO) obj;
                if (NPO.A07(npo14)) {
                    observer = (Observer) this.A00;
                    obj3 = npo14.A01;
                    observer.onChanged(obj3);
                    return;
                }
                return;
            case 58:
                NPO npo15 = (NPO) obj;
                if (NPO.A05(npo15)) {
                    observer = (Observer) this.A00;
                    obj3 = npo15.A02;
                    observer.onChanged(obj3);
                    return;
                }
                return;
            case 59:
                C24750yX.A0G(obj, 0);
                liveData = ((C48372N0p) this.A00).A02;
                liveData.setValue(obj);
                return;
        }
    }

    public LBf(Object obj, int i) {
        this.f2686$t = i;
        this.A00 = obj;
    }
}
