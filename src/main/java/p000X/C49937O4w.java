package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.payments.plugins.invoicecreation.banner.InvoiceCreationBanner;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.messaging.photos.view.DefaultPhotoMessageItem;
import com.facebook.payments.auth.pin.newpinv2.PaymentPinV2Activity;
import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.messenger.common.contactselector.PaymentContactSelectorActivity;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import redex.C$StoreFenceHelper;

/* renamed from: X.O4w */
/* loaded from: classes9.dex */
public final class C49937O4w implements C4LW {

    /* renamed from: $t */
    public final int f3004$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;

    public C49937O4w(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        this.f3004$t = i;
        this.A04 = obj2;
        this.A03 = obj4;
        this.A00 = obj5;
        this.A02 = obj3;
        this.A05 = obj6;
        this.A01 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0111  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onFailure(Throwable th) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        C41796Jnj c41796JnjA0N;
        String message;
        switch (this.f3004$t) {
            case 0:
                C24750yX.A0G(th, 0);
                str = "MsgCaaAccountsHelper";
                str2 = "facebook_active_session";
                if (th instanceof ExecutionException) {
                    str5 = "Failed to fetch active Facebook accounts";
                    C18960nH.A0S(str, th, str5);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "fetch_failed";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                    break;
                } else if (th instanceof InterruptedException) {
                    str4 = "Interrupted when fetching active Facebook accounts";
                    C18960nH.A0S(str, th, str4);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "interrupted";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                } else {
                    if (th instanceof TimeoutException) {
                        str3 = "Timed out while fetching active FB accounts";
                        C18960nH.A0S(str, th, str3);
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                        message = "timeout";
                        c41796JnjA0N.A06(str2, message);
                        AbstractC22352AkD.A1R(this.A03);
                        ((AbstractC62992t9) this.A04).setException(th);
                    }
                    if (th instanceof Exception) {
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                        message = th.getMessage();
                        if (message == null) {
                            message = "other_exception";
                        }
                        c41796JnjA0N.A06(str2, message);
                    }
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                }
            case 1:
                C24750yX.A0G(th, 0);
                str = "MsgCaaAccountsHelper";
                str2 = "instagram_inactive_session";
                if (th instanceof ExecutionException) {
                    str5 = "Failed to fetch inactive IG accounts";
                    C18960nH.A0S(str, th, str5);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "fetch_failed";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                    break;
                } else if (th instanceof InterruptedException) {
                    str4 = "Interrupted when fetching inactive IG accounts";
                    C18960nH.A0S(str, th, str4);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "interrupted";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                } else {
                    if (th instanceof TimeoutException) {
                        str3 = "Timed out while fetching inactive IG accounts";
                        C18960nH.A0S(str, th, str3);
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                        message = "timeout";
                        c41796JnjA0N.A06(str2, message);
                        AbstractC22352AkD.A1R(this.A03);
                        ((AbstractC62992t9) this.A04).setException(th);
                    }
                    if (th instanceof Exception) {
                    }
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                }
                break;
            case 2:
                C24750yX.A0G(th, 0);
                str = "MsgCaaAccountsHelper";
                str2 = "facebook_local_auth";
                if (th instanceof ExecutionException) {
                    str5 = "Failed to fetch saved FB accounts";
                    C18960nH.A0S(str, th, str5);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "fetch_failed";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                    break;
                } else if (th instanceof InterruptedException) {
                    str4 = "Interrupted when fetching saved FB accounts";
                    C18960nH.A0S(str, th, str4);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "interrupted";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                } else {
                    if (th instanceof TimeoutException) {
                        str3 = "Timed out while fetching saved FB accounts";
                        C18960nH.A0S(str, th, str3);
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                        message = "timeout";
                        c41796JnjA0N.A06(str2, message);
                        AbstractC22352AkD.A1R(this.A03);
                        ((AbstractC62992t9) this.A04).setException(th);
                    }
                    if (th instanceof Exception) {
                    }
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                }
                break;
            case 3:
                C24750yX.A0G(th, 0);
                str = "MsgCaaAccountsHelper";
                str2 = "instagram_local_auth";
                if (th instanceof ExecutionException) {
                    str5 = "Failed to fetch saved IG accounts";
                    C18960nH.A0S(str, th, str5);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "fetch_failed";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                    break;
                } else if (th instanceof InterruptedException) {
                    str4 = "Interrupted when fetching saved IG accounts";
                    C18960nH.A0S(str, th, str4);
                    c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                    message = "interrupted";
                    c41796JnjA0N.A06(str2, message);
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                } else {
                    if (th instanceof TimeoutException) {
                        str3 = "Timed out while fetching saved IG accounts";
                        C18960nH.A0S(str, th, str3);
                        c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
                        message = "timeout";
                        c41796JnjA0N.A06(str2, message);
                        AbstractC22352AkD.A1R(this.A03);
                        ((AbstractC62992t9) this.A04).setException(th);
                    }
                    if (th instanceof Exception) {
                    }
                    AbstractC22352AkD.A1R(this.A03);
                    ((AbstractC62992t9) this.A04).setException(th);
                }
                break;
            case 4:
                ((Handler) this.A04).post(new O8E((C34820Gfu) this.A03));
                break;
            case 5:
                ((LC1) this.A05).A00();
                break;
            case 6:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q(AbstractC93724aA.A00(271), th, AbstractC165597oP.A00(330));
                break;
            case 7:
                ((C48164Mv3) this.A00).A05.A08((PaymentsFlowStep) this.A03, (PaymentsLoggingSessionData) this.A04, (PaymentItemType) this.A02, th);
                ((InterfaceC50567OZc) this.A01).BQv(ServiceException.A00(th), (OYj) this.A05, true);
                break;
            default:
                AbstractC48732NOf.A04((FbUserSession) this.A02, ServiceException.A00(th), (Context) this.A01);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        List list;
        String str;
        Object obj2;
        HT4 ht4A0J;
        EnumC45781zm enumC45781zm;
        EnumC34131dQ enumC34131dQ;
        String str2;
        switch (this.f3004$t) {
            case 0:
                list = (List) obj;
                str = "facebook_active_session";
                if (list != null) {
                    List list2 = (List) this.A00;
                    NNI nni = (NNI) this.A05;
                    C0CN c0cn = (C0CN) this.A01;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        C57E c57e = ((C58F) it.next()).A01;
                        String str3 = c57e.A00;
                        String str4 = c57e.A01.A02;
                        C03R c03rA17 = C18N.A17("uid", str4);
                        C03R c03rA172 = C18N.A17("credential_type", "facebook_active_session");
                        C03R c03rA173 = C18N.A17("token", str3);
                        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(nni.A05);
                        C28051Cd c28051Cd = AbstractC103834tM.A00;
                        String strBGH = fbSharedPreferencesA0B.BGH(MaN.A00(str4));
                        if (strBGH == null) {
                            strBGH = ConstantsKt.CAMERA_ID_FRONT;
                        }
                        list2.add(AbstractC165637oT.A10("metadata", C18O.A0x("last_access_time", strBGH), c03rA17, c03rA172, c03rA173));
                        c0cn.element++;
                    }
                    break;
                }
                break;
            case 1:
                list = (List) obj;
                str = "instagram_inactive_session";
                if (list != null) {
                    List list3 = (List) this.A00;
                    C0CN c0cn2 = (C0CN) this.A01;
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        C57E c57e2 = ((C58F) it2.next()).A01;
                        list3.add(AbstractC165637oT.A0z("token", c57e2.A00, C18N.A17("uid", c57e2.A01.A02), C18N.A17("credential_type", "instagram_inactive_session")));
                        c0cn2.element++;
                    }
                    break;
                }
                break;
            case 2:
                list = (List) obj;
                str = "facebook_local_auth";
                if (list != null) {
                    List list4 = (List) this.A00;
                    C0CN c0cn3 = (C0CN) this.A01;
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        C57E c57e3 = ((C58F) it3.next()).A01;
                        list4.add(AbstractC165637oT.A0z("token", c57e3.A00, C18N.A17("uid", c57e3.A01.A02), C18N.A17("credential_type", "facebook_local_auth")));
                        c0cn3.element++;
                    }
                    break;
                }
                break;
            case 3:
                list = (List) obj;
                str = "instagram_local_auth";
                if (list != null) {
                    List list5 = (List) this.A00;
                    C0CN c0cn4 = (C0CN) this.A01;
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        C57E c57e4 = ((C58F) it4.next()).A01;
                        list5.add(AbstractC165637oT.A0z("token", c57e4.A00, C18N.A17("uid", c57e4.A01.A02), C18N.A17("credential_type", "instagram_local_auth")));
                        c0cn4.element++;
                    }
                    break;
                }
                break;
            case 4:
                ((Handler) this.A04).post(new RunnableC28898DiZ((Context) this.A01, (FbUserSession) this.A02, (C34820Gfu) this.A03, (C27553CxM) this.A00, (C26314CbN) this.A05, (Boolean) obj));
                return;
            case 5:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                AbstractC272018e.A05(99179);
                InvoiceCreationBanner invoiceCreationBanner = (InvoiceCreationBanner) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                Context context = (Context) this.A01;
                ThreadKey threadKey = (ThreadKey) this.A04;
                LC1 lc1 = (LC1) this.A05;
                if (abstractC1519679d != null && (obj2 = abstractC1519679d.A03) != null) {
                    HT4 ht4 = (HT4) obj2;
                    if (ht4.A0L(1026442562, C45636LhW.class, -1880121896) != null && C18N.A0J(ht4, C45636LhW.class, 1026442562, -1880121896).A0L(1226297707, C45635LhV.class, -566304724) != null && (ht4A0J = C18N.A0J(C18N.A0J(C18N.A0J(ht4, C45636LhW.class, 1026442562, -1880121896), C45635LhV.class, 1226297707, -566304724), C45634LhU.class, 1885904442, -1544257092)) != null && !TextUtils.isEmpty(ht4A0J.A0q()) && !TextUtils.isEmpty(ht4A0J.A0i())) {
                        C27334Css c27334Css = null;
                        C196099Me c196099Me = null;
                        C27334Css c27334Css2 = null;
                        String strA0q = ht4A0J.A0q();
                        ECF.A1Y(strA0q);
                        String strA0i = ht4A0J.A0i();
                        String strA0t = TextUtils.isEmpty(ht4A0J.A0t(3226745)) ? null : ht4A0J.A0t(3226745);
                        if (!AbstractC93764aE.A0R(ht4A0J, -613738432).isEmpty()) {
                            ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0J, -613738432);
                            c196099Me = new C196099Me();
                            c196099Me.A00 = immutableListA0R;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                        String strA0t2 = ht4A0J.A0t(-1573201947) != null ? ht4A0J.A0t(-1573201947) : "";
                        C24750yX.A0C(ht4A0J.A0c(3063907, C45633LhT.class, 352872139));
                        for (int i = 0; i < AbstractC165607oQ.A0x(ht4A0J, C45633LhT.class, 3063907, 352872139).size(); i++) {
                            C45633LhT c45633LhT = (C45633LhT) AbstractC165607oQ.A0x(ht4A0J, C45633LhT.class, 3063907, 352872139).get(i);
                            if (!TextUtils.isEmpty(c45633LhT.A0s()) && !TextUtils.isEmpty(c45633LhT.A0o())) {
                                String strA0o = c45633LhT.A0o();
                                Integer numValueOf = Integer.MIN_VALUE;
                                MIS mis = (MIS) c45633LhT.A0h(MIS.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1390416064);
                                if (mis == null || mis.ordinal() != 5) {
                                    enumC45781zm = null;
                                    enumC34131dQ = null;
                                } else {
                                    enumC34131dQ = EnumC34131dQ.A0J;
                                    enumC45781zm = EnumC45781zm.A02;
                                    numValueOf = Integer.valueOf(C5CC.A00(C0RG.A0N));
                                }
                                String strA0s = c45633LhT.A0s();
                                int iIntValue = numValueOf.intValue();
                                ViewOnClickListenerC48807NbK viewOnClickListenerC48807NbK = new ViewOnClickListenerC48807NbK(context, fbUserSession, threadKey, invoiceCreationBanner, c45633LhT, lc1, strA0t2, strA0o);
                                C24750yX.A0G(strA0s, 0);
                                C27334Css c27334Css3 = new C27334Css();
                                c27334Css3.A04 = strA0s;
                                c27334Css3.A01 = viewOnClickListenerC48807NbK;
                                c27334Css3.A05 = true;
                                c27334Css3.A02 = enumC34131dQ;
                                c27334Css3.A03 = enumC45781zm;
                                c27334Css3.A00 = iIntValue;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                if (i == 0) {
                                    c27334Css = c27334Css3;
                                } else if (i == 1) {
                                    c27334Css2 = c27334Css3;
                                }
                            }
                        }
                        lc1.A01(new C6YA(null, null, c196099Me, null, c27334Css, c27334Css2, null, strA0t, strA0i, strA0q, null, null, 0, false));
                        invoiceCreationBanner.A01.get();
                        long jA0w = threadKey.A0w();
                        HashMap mapA0w = AnonymousClass001.A0w();
                        C24750yX.A0H(fbUserSession, 0, strA0t2);
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1115));
                        C45090LOh c45090LOh = new C45090LOh();
                        AbstractC44810L6p.A1B(c45090LOh, strA0t2);
                        Long lValueOf = Long.valueOf(jA0w);
                        c45090LOh.A06("thread_id", lValueOf);
                        c45090LOh.A06("seller_id", lValueOf);
                        c45090LOh.A01(MKI.MESSENGER, "app_platform");
                        c45090LOh.A07("country", "TH");
                        c62112rgA0A.isSampled();
                        AbstractC93734aB.A1L(c62112rgA0A, AbstractC104534v3.A01());
                        AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45090LOh, c62112rgA0A);
                        AbstractC44811L6q.A0y(c62112rgA0A, mapA0w);
                        return;
                    }
                }
                lc1.A00();
                return;
            case 6:
                Uri uri = (Uri) obj;
                if (uri != null) {
                    C39099IgW c39099IgW = (C39099IgW) this.A05;
                    FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                    String str5 = ((ImageAttachmentData) this.A01).A0C;
                    Uri uri2 = (Uri) this.A04;
                    Uri uri3 = (Uri) this.A03;
                    ImageAttachmentData imageAttachmentData = ((DefaultPhotoMessageItem) ((MediaMessageItem) this.A02)).A00;
                    C39099IgW.A00(uri, uri2, uri3, fbUserSession2, c39099IgW, str5, imageAttachmentData.A03, imageAttachmentData.A02);
                    return;
                }
                return;
            case 7:
                OperationResult operationResult = (OperationResult) obj;
                C48164Mv3 c48164Mv3 = (C48164Mv3) this.A00;
                c48164Mv3.A05.A06((PaymentsFlowStep) this.A03, (PaymentsLoggingSessionData) this.A04, (PaymentItemType) this.A02);
                if (!AbstractC29281Ij.A0A(operationResult.resultDataString)) {
                    ((N2O) c48164Mv3.A03.get()).A00(operationResult.resultDataString);
                }
                LTU ltu = (LTU) ((OYj) this.A05);
                FragmentActivity activity = ltu.getActivity();
                if (activity instanceof PaymentPinV2Activity) {
                    ((PaymentPinV2Activity) activity).A01 = true;
                }
                LTU.A04(null, ltu);
                return;
            default:
                C10230Ou c10230Ou = (C10230Ou) obj;
                if (c10230Ou == null || (str2 = (String) c10230Ou.A00) == null) {
                    AbstractC48732NOf.A03((FbUserSession) this.A02, (Context) this.A01);
                    return;
                }
                P2pPaymentData p2pPaymentData = (P2pPaymentData) this.A04;
                Parcelable.Creator creator = CurrencyAmount.CREATOR;
                CurrencyAmount currencyAmount = new CurrencyAmount(str2, p2pPaymentData.A00().A01);
                P2pPaymentConfig p2pPaymentConfig = (P2pPaymentConfig) this.A03;
                C6WE c6we = ((C46950MXr) this.A00).A02;
                Context context2 = (Context) this.A01;
                Intent intentA01 = c6we.A01(context2, currencyAmount, p2pPaymentConfig, ImmutableList.m411of(this.A05), p2pPaymentData.A0B);
                Activity activityA07 = AbstractC44812L6r.A07(context2);
                if (activityA07 instanceof PaymentContactSelectorActivity) {
                    AbstractC10200Or.A06(activityA07, intentA01, 100);
                    return;
                } else {
                    AbstractC10200Or.A09(context2, intentA01);
                    return;
                }
        }
        int i2 = ((C0CN) this.A01).element;
        C41796Jnj c41796JnjA0N = AbstractC44810L6p.A0N(this.A05);
        if (i2 == 0) {
            c41796JnjA0N.A04(str);
        } else {
            c41796JnjA0N.A05(str);
        }
        AbstractC22352AkD.A1R(this.A03);
        ECF.A1Z(this.A04, list);
    }
}
