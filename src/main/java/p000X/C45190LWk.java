package p000X;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.messaging.business.plugins.suggestedreply.model.ReplyEntry;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.facebook.payments.p093ui.PaymentsErrorView;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.model.PaymentMethodsInfo;
import com.facebook.payments.paymentmethods.picker.PaymentMethodsPickerScreenConfig;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsCoreClientData;
import com.facebook.payments.paymentmethods.picker.model.PaymentMethodsPickerRunTimeData;
import com.facebook.payments.picker.model.SimplePickerRunTimeData;
import com.facebook.payments.shipping.addresspicker.ShippingCoreClientData;
import com.facebook.payments.shipping.model.AddressFormConfig;
import com.facebook.stickers.model.StickerPack;
import com.facebook.stickers.service.models.FetchRecentStickersResult;
import com.facebook.stickers.service.models.FetchStickerPacksResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.LWk */
/* loaded from: classes9.dex */
public final class C45190LWk extends C45I {

    /* renamed from: $t */
    public final int f2741$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C45190LWk(int i, Object obj, Object obj2, Object obj3) {
        this.f2741$t = i;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj3;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) throws Resources.NotFoundException {
        C58462jc c58462jcA0K;
        C58462jc c58462jcA0K2;
        switch (this.f2741$t) {
            case 0:
                SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = (SuggestedReplyOpenTopSheetParams) obj;
                if (suggestedReplyOpenTopSheetParams != null && ((ReplyEntry) AbstractC93744aC.A0g(suggestedReplyOpenTopSheetParams.A02, 0)).A00 != 0) {
                    C41858Jqd c41858Jqd = (C41858Jqd) this.A02;
                    c41858Jqd.A01 = suggestedReplyOpenTopSheetParams;
                    C41858Jqd.A00((FbUserSession) this.A01, c41858Jqd, (EBB) this.A00);
                    break;
                }
                break;
            case 1:
                C58462jc c58462jc = (C58462jc) obj;
                if (c58462jc != null && (c58462jcA0K = C18N.A0K(c58462jc, -148662098, -1614994632)) != null) {
                    if (!AbstractC22353AkE.A1X(c58462jcA0K)) {
                        C58462jc c58462jcA0K3 = C18N.A0K(c58462jcA0K, -860066186, -1163512412);
                        A03(AnonymousClass001.A0T(c58462jcA0K3 != null ? AbstractC44810L6p.A0k(c58462jcA0K3) : "Disable pin api failed without error"));
                        break;
                    } else {
                        C46327Lwn c46327Lwn = (C46327Lwn) this.A00;
                        c46327Lwn.A00.get();
                        ((C46337Lwx) c46327Lwn.A02.get()).A07((OYj) this.A01, (InterfaceC50567OZc) this.A02);
                        break;
                    }
                } else {
                    A03(AnonymousClass001.A0T("The result for switching PIN is null."));
                    break;
                }
                break;
            case 2:
                C58462jc c58462jc2 = (C58462jc) obj;
                if (c58462jc2 != null && (c58462jcA0K2 = C18N.A0K(c58462jc2, -148662098, -1614994632)) != null) {
                    if (!AbstractC22353AkE.A1X(c58462jcA0K2)) {
                        C58462jc c58462jcA0K4 = C18N.A0K(c58462jcA0K2, -860066186, -1163512412);
                        A03(AnonymousClass001.A0T(c58462jcA0K4 != null ? AbstractC44810L6p.A0k(c58462jcA0K4) : "Disable pin api failed without error"));
                        break;
                    } else {
                        C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                        c46337Lwx.A09.A06(PaymentsFlowStep.A0j, c46337Lwx.A01, c46337Lwx.A02);
                        c46337Lwx.A07((OYj) this.A01, (InterfaceC50567OZc) this.A02);
                        break;
                    }
                } else {
                    A03(AnonymousClass001.A0T("The result for switching PIN is null."));
                    break;
                }
                break;
            case 3:
                if (!((C48200Mvp) this.A01).A0B) {
                    NPb nPb = (NPb) this.A00;
                    if (!CardFormParams.A01(nPb).cardFormStyleParams.hideLoadingState) {
                        nPb.A03.A1X();
                        break;
                    }
                }
                break;
            case 4:
                PaymentMethodsInfo paymentMethodsInfo = (PaymentMethodsInfo) obj;
                ((C49746Nwi) this.A00).A03.A00();
                OUQ ouq = (OUQ) this.A01;
                PaymentMethodsCoreClientData paymentMethodsCoreClientData = new PaymentMethodsCoreClientData();
                Preconditions.checkNotNull(paymentMethodsInfo);
                paymentMethodsCoreClientData.A00 = paymentMethodsInfo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                ouq.BzN(paymentMethodsCoreClientData);
                break;
            case 5:
                Nwp.A00((FbUserSession) this.A01, (Nwp) this.A00, (PaymentMethodsPickerRunTimeData) this.A02, (String) obj, 2);
                break;
            case 6:
                List list = (List) obj;
                if (list != null && list.size() == 2 && list.get(0) != null && list.get(1) != null && (list.get(0) instanceof ImmutableList) && (list.get(1) instanceof AddressFormConfig)) {
                    C49747Nwj c49747Nwj = (C49747Nwj) this.A00;
                    c49747Nwj.A03.A04(PaymentsFlowStep.A27, ((SimplePickerRunTimeData) this.A02).A01.B5Y().analyticsParams.paymentsLoggingSessionData, "payflows_success");
                    c49747Nwj.A06.A00();
                    OUQ ouq2 = (OUQ) this.A01;
                    ImmutableList immutableList = (ImmutableList) list.get(0);
                    AddressFormConfig addressFormConfig = (AddressFormConfig) list.get(1);
                    ShippingCoreClientData shippingCoreClientData = new ShippingCoreClientData();
                    shippingCoreClientData.A00 = addressFormConfig;
                    shippingCoreClientData.A01 = immutableList;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ouq2.BzN(shippingCoreClientData);
                    break;
                }
                break;
            case 7:
                C48633NDj.A01(PaymentsFlowStep.A0h, (PaymentsLoggingSessionData) this.A02, (C48633NDj) this.A00, null, null, false, true);
                break;
            case 8:
                AbstractC48678NGv.A01(((C49754Nxh) this.A00).A07);
                break;
            case 9:
                CallerContext callerContext = C49022NfC.A07;
                StickerPack stickerPack = (StickerPack) this.A01;
                Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.stickers.ADD_SUCCESS");
                intentA08.putExtra("stickerPack", stickerPack);
                C49022NfC c49022NfC = (C49022NfC) this.A02;
                c49022NfC.A00.Cur(intentA08);
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("stickerPack", stickerPack);
                C1ER c1erA00 = C1EO.A00(bundleA0G, fbUserSession, C49022NfC.A07, ECH.A0A(c49022NfC.A04), AbstractC93724aA.A00(37), 269007228);
                C24750yX.A0C(c1erA00);
                c1erA00.A03 = new C45216La0(c49022NfC, stickerPack);
                C1EZ c1ezA00 = C1ER.A00(c1erA00, true);
                C24750yX.A0C(c1ezA00);
                C45190LWk c45190LWk = new C45190LWk(10, stickerPack, c49022NfC, fbUserSession);
                C273418w.A0J(c49022NfC.A02, c45190LWk, c1ezA00);
                c49022NfC.A05.put(stickerPack.A0B, new C475727j(c45190LWk, c1ezA00));
                break;
            case 10:
                C49022NfC.A00((FbUserSession) this.A00, (C49022NfC) this.A02, (StickerPack) this.A01, true);
                break;
            case 11:
                ((C139266fc) this.A02).A0D(((FetchRecentStickersResult) ((OperationResult) obj).A09()).A00);
                C58832TdQ c58832TdQ = (C58832TdQ) this.A00;
                CallerContext callerContext2 = C58832TdQ.A05;
                C4G2 c4g2 = c58832TdQ.A01;
                if (c4g2 != null) {
                    c4g2.CCl(this.A01, new C47382MhD());
                    break;
                }
                break;
            default:
                ((C139266fc) this.A02).A0A(EnumC142416lP.A03, (List) ((FetchStickerPacksResult) ((OperationResult) obj).A09()).A01.get());
                C49207Njl c49207Njl = (C49207Njl) this.A00;
                CallerContext callerContext3 = C49207Njl.A05;
                C4G2 c4g22 = c49207Njl.A01;
                if (c4g22 != null) {
                    c4g22.CCl(this.A01, new C47383MhE());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x000f  */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(Throwable th) throws Resources.NotFoundException {
        String message;
        C0NH c0nhA0I;
        String str;
        String str2;
        boolean z;
        Class<C49022NfC> cls;
        StickerPack stickerPack;
        Object[] objArr;
        String str3;
        ImmutableList immutableListM411of;
        C4G2 c4g2;
        switch (this.f2741$t) {
            case 0:
                break;
            case 1:
                ((C46327Lwn) this.A00).A00.get();
                ((InterfaceC50567OZc) this.A02).BQv(ServiceException.A00(th), (OYj) this.A01, false);
                break;
            case 2:
                C46337Lwx c46337Lwx = (C46337Lwx) this.A00;
                c46337Lwx.A09.A08(PaymentsFlowStep.A0j, c46337Lwx.A01, c46337Lwx.A02, th);
                ((InterfaceC50567OZc) this.A02).BQv(ServiceException.A00(th), (OYj) this.A01, false);
                break;
            case 3:
                NPb nPb = (NPb) this.A00;
                CardFormParams cardFormParams = nPb.A02;
                if (!cardFormParams.AeC().cardFormStyleParams.hideLoadingState) {
                    nPb.A03.A1X();
                }
                C18960nH.A0H("CardFormMutatorFragment", "Card failed to update card", th);
                C18N.A0I(nPb.A07).softReport(cardFormParams.AeC().cardFormAnalyticsParams.A00, "Attempted to submit card form, but received a response with an error", th);
                C79183m8 c79183m8 = (C79183m8) AbstractC059703u.A01(C79183m8.class, th);
                if (c79183m8 != null) {
                    LTH lth = nPb.A03;
                    switch (c79183m8.AnZ().mErrorSubCode) {
                        case 2078020:
                        case 2078021:
                            immutableListM411of = ImmutableList.m412of((Object) EnumC46561MFo.EXPIRATION_DATE_FIELD, (Object) EnumC46561MFo.SECURITY_CODE_FIELD);
                            break;
                        case 2078022:
                        case 2078023:
                        default:
                            immutableListM411of = ImmutableList.m410of();
                            break;
                        case 2078024:
                            immutableListM411of = ImmutableList.m411of((Object) EnumC46561MFo.BILLING_ZIP_FIELD);
                            break;
                    }
                    lth.A1d();
                    C4GG it = immutableListM411of.iterator();
                    String string = null;
                    String string2 = null;
                    while (it.hasNext()) {
                        EnumC46561MFo enumC46561MFo = (EnumC46561MFo) it.next();
                        if (string != null || string2 != null) {
                            LTH.A03(lth);
                            break;
                        } else {
                            int iOrdinal = enumC46561MFo.ordinal();
                            if (iOrdinal != 1) {
                                if (iOrdinal != 2) {
                                    if (iOrdinal == 0 && lth.A0O.getVisibility() == 0) {
                                        lth.A0O.A0i();
                                        string = AbstractC93744aC.A05(lth).getString(2132031235);
                                    }
                                } else if (lth.A0K.getVisibility() == 0) {
                                    lth.A0P.A0i();
                                    lth.A0K.A0i();
                                    string2 = AbstractC93744aC.A05(lth).getString(2132031234, AnonymousClass001.A1Z(AbstractC22358AkJ.A06(AbstractC22356AkH.A0p(lth.A0K.A02))));
                                }
                            } else if (lth.A0P.getVisibility() == 0) {
                                lth.A0P.A0i();
                                string = AbstractC93744aC.A05(lth).getString(2132031236, AnonymousClass001.A1Z(AbstractC22358AkJ.A06(AbstractC22356AkH.A0p(lth.A0P.A02))));
                            }
                        }
                    }
                    if (string == null) {
                        if (string2 != null) {
                            PaymentsErrorView paymentsErrorView = lth.A0U;
                            if (paymentsErrorView != null) {
                                paymentsErrorView.setVisibility(0);
                                lth.A0i = true;
                            }
                            PaymentsErrorView paymentsErrorView2 = lth.A0U;
                            paymentsErrorView2.A00.setVisibility(0);
                            paymentsErrorView2.A00.setText(string2);
                            break;
                        }
                    } else {
                        PaymentsErrorView paymentsErrorView3 = lth.A0T;
                        if (paymentsErrorView3 != null) {
                            paymentsErrorView3.setVisibility(0);
                            lth.A0i = true;
                        }
                        PaymentsErrorView paymentsErrorView4 = lth.A0T;
                        paymentsErrorView4.A00.setVisibility(0);
                        paymentsErrorView4.A00.setText(string);
                        break;
                    }
                }
                break;
            case 4:
                C49746Nwi c49746Nwi = (C49746Nwi) this.A00;
                c49746Nwi.A03.A02(new C49842O0u(this, 2));
                Throwable thA01 = AbstractC059703u.A01(C79183m8.class, th);
                message = thA01 != null ? thA01.getMessage() : th.getMessage();
                c0nhA0I = C18N.A0I(c49746Nwi.A00);
                str = "PaymentMethodsPickerScreenDataFetcher";
                str2 = "Get Payment Methods Info for the logged-in user failed. ";
                c0nhA0I.DBS(str, AbstractC10760Rg.A0Z(str2, message), th);
                break;
            case 5:
                Nwp nwp = (Nwp) this.A00;
                nwp.A06.A00();
                nwp.A03.A04(PaymentsFlowStep.A06, ((PaymentMethodsPickerScreenConfig) ((SimplePickerRunTimeData) this.A02).A01).A00.analyticsParams.paymentsLoggingSessionData, "payflows_fail");
                break;
            case 6:
                C49747Nwj c49747Nwj = (C49747Nwj) this.A00;
                c49747Nwj.A03.A05(PaymentsFlowStep.A27, ((SimplePickerRunTimeData) this.A02).A01.B5Y().analyticsParams.paymentsLoggingSessionData, th);
                c49747Nwj.A06.A02(new C49842O0u(this, 4));
                Throwable thA012 = AbstractC059703u.A01(C79183m8.class, th);
                message = thA012 != null ? thA012.getMessage() : th.getMessage();
                c0nhA0I = C18N.A0I(c49747Nwj.A00);
                str = "ShippingPickerScreenDataFetcher";
                str2 = "Get mailing addresses for the logged-in user failed. ";
                c0nhA0I.DBS(str, AbstractC10760Rg.A0Z(str2, message), th);
                break;
            case 7:
                C48633NDj c48633NDj = (C48633NDj) this.A00;
                PaymentsLoggingSessionData paymentsLoggingSessionData = (PaymentsLoggingSessionData) this.A02;
                c48633NDj.A00.getString(2132033102);
                PaymentItemType paymentItemType = (PaymentItemType) this.A01;
                c48633NDj.A04.A05(PaymentsFlowStep.A0h, paymentsLoggingSessionData, th);
                c48633NDj.A05.A06(c48633NDj.A03.A02(paymentsLoggingSessionData, paymentItemType, th));
                break;
            case 8:
                C49754Nxh c49754Nxh = (C49754Nxh) this.A00;
                c49754Nxh.A02.setVisibility(8);
                c49754Nxh.A01.setAlpha(1.0f);
                c49754Nxh.A06.A01.setOnClickListener(new ViewOnClickListenerC48817NbU(18, this.A01, c49754Nxh, this.A02));
                break;
            case 9:
                z = false;
                C24750yX.A0G(th, 0);
                CallerContext callerContext = C49022NfC.A07;
                cls = C49022NfC.class;
                stickerPack = (StickerPack) this.A01;
                objArr = new Object[]{stickerPack.A0B};
                str3 = "Unable to add sticker pack %s";
                C18960nH.A08(cls, str3, th, objArr);
                C49022NfC.A00((FbUserSession) this.A00, (C49022NfC) this.A02, stickerPack, z);
                break;
            case 10:
                C24750yX.A0G(th, 0);
                CallerContext callerContext2 = C49022NfC.A07;
                cls = C49022NfC.class;
                z = true;
                stickerPack = (StickerPack) this.A01;
                objArr = new Object[]{stickerPack.A0B};
                str3 = "Unable to download sticker pack %s";
                C18960nH.A08(cls, str3, th, objArr);
                C49022NfC.A00((FbUserSession) this.A00, (C49022NfC) this.A02, stickerPack, z);
                break;
            case 11:
                C58832TdQ c58832TdQ = (C58832TdQ) this.A00;
                CallerContext callerContext3 = C58832TdQ.A05;
                c4g2 = c58832TdQ.A01;
                if (c4g2 == null) {
                    c4g2.CCM(this.A01, th);
                    break;
                }
                break;
            default:
                C49207Njl c49207Njl = (C49207Njl) this.A00;
                CallerContext callerContext4 = C49207Njl.A05;
                c4g2 = c49207Njl.A01;
                if (c4g2 == null) {
                }
                break;
        }
    }

    @Override // p000X.C45I, p000X.C4AW
    public void dispose() {
        Class<C49022NfC> cls;
        StickerPack stickerPack;
        boolean z;
        Object[] objArr;
        String str;
        switch (this.f2741$t) {
            case 9:
                super.dispose();
                CallerContext callerContext = C49022NfC.A07;
                cls = C49022NfC.class;
                stickerPack = (StickerPack) this.A01;
                z = false;
                objArr = new Object[]{stickerPack.A0B};
                str = "Add sticker pack operation for pack %s cancelled.";
                break;
            case 10:
                super.dispose();
                CallerContext callerContext2 = C49022NfC.A07;
                cls = C49022NfC.class;
                stickerPack = (StickerPack) this.A01;
                z = false;
                objArr = new Object[]{stickerPack.A0B};
                str = "Image download for pack %s cancelled.";
                break;
            default:
                super.dispose();
                return;
        }
        C18960nH.A0B(cls, str, objArr);
        C49022NfC.A00((FbUserSession) this.A00, (C49022NfC) this.A02, stickerPack, z);
    }
}
