package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.IBinder;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.payments.paymentmethods.cardform.CardFormAnalyticsParams;
import com.facebook.payments.paymentmethods.cardform.CardFormCommonParams;
import com.facebook.payments.paymentmethods.cardform.CardFormParams;
import com.facebook.payments.paymentmethods.cardform.CardFormStyle;
import com.facebook.payments.paymentmethods.cardform.protocol.model.ValidatePaymentCardBinParams;
import com.facebook.payments.paymentmethods.model.AdditionalFields;
import com.facebook.payments.paymentmethods.model.FbPaymentCard;
import com.facebook.payments.paymentmethods.model.FbPaymentCardType;
import com.facebook.payments.paymentmethods.model.NewCreditCardOption;
import com.facebook.payments.paymentmethods.model.VerifyField;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public class NPb {
    public C0M4 A00;
    public InterfaceC50842OfC A01;
    public CardFormParams A02;
    public LTH A03;
    public AbstractC48678NGv A04;
    public boolean A05;
    public final C49763Nxr A0C;
    public final C0M4 A07 = AbstractC93744aC.A0G();
    public final NMB A0A = AbstractC44814L6t.A0X();
    public final HQK A09 = new NvK(this, 10);
    public final C5EU A06 = (C5EU) AbstractC272018e.A05(67704);
    public final C0M4 A08 = AbstractC44814L6t.A0G();
    public final C49768Nxw A0E = (C49768Nxw) AbstractC272018e.A05(132241);
    public final C49765Nxt A0F = (C49765Nxt) AbstractC272018e.A05(132252);
    public final C49770Nxy A0B = (C49770Nxy) AbstractC272018e.A05(132251);
    public final C49764Nxs A0D = (C49764Nxs) AbstractC272018e.A05(132261);

    public NPb(Context context, CardFormParams cardFormParams, LTH lth, AbstractC48678NGv abstractC48678NGv) {
        this.A00 = AbstractC22352AkD.A0J(context, 132052);
        this.A0C = (C49763Nxr) AbstractC272018e.A07(context, 132253);
        this.A03 = lth;
        this.A02 = cardFormParams;
        this.A04 = abstractC48678NGv;
        C46842MSk c46842MSk = (C46842MSk) this.A00.get();
        CardFormStyle cardFormStyle = CardFormParams.A01(this).cardFormStyle;
        ImmutableMap immutableMap = c46842MSk.A02;
        InterfaceC50842OfC interfaceC50842OfC = (InterfaceC50842OfC) ((MVB) immutableMap.get(immutableMap.containsKey(cardFormStyle) ? cardFormStyle : CardFormStyle.SIMPLE)).A02.get();
        this.A01 = interfaceC50842OfC;
        interfaceC50842OfC.D2e(this.A04);
        NMB nmb = this.A0A;
        CardFormCommonParams cardFormCommonParamsA01 = CardFormParams.A01(this);
        CardFormAnalyticsParams cardFormAnalyticsParams = cardFormCommonParamsA01.cardFormAnalyticsParams;
        nmb.A02(null, cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, cardFormCommonParamsA01.paymentItemType);
    }

    private C49760Nxo A01(String str, String str2) {
        FbPaymentCard fbPaymentCard = CardFormParams.A01(this).fbPaymentCard;
        FbPaymentCardType fbPaymentCardTypeAo2 = fbPaymentCard != null ? fbPaymentCard.Ao2() : NMg.A02(str);
        C49760Nxo c49760Nxo = new C49760Nxo();
        c49760Nxo.A01 = str2;
        c49760Nxo.A00 = fbPaymentCardTypeAo2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c49760Nxo;
    }

    private void A02(FbUserSession fbUserSession, C48200Mvp c48200Mvp) {
        C0M4 c0m4 = this.A08;
        if (AbstractC36439HSu.A0b(c0m4).A09("submit_card_form_data")) {
            return;
        }
        if (!CardFormParams.A01(this).cardFormStyleParams.hideLoadingState) {
            this.A03.A1c();
        }
        AbstractC36439HSu.A0b(c0m4).A03(new C45190LWk(3, c48200Mvp, fbUserSession, this), this.A01.CXW(fbUserSession, c48200Mvp, this.A02), "submit_card_form_data");
    }

    public static void A03(LTH lth, Integer num) {
        lth.A1j(num, null, true);
    }

    public static void A04(NPb nPb, String str) {
        NMB nmb = nPb.A0A;
        CardFormAnalyticsParams cardFormAnalyticsParams = CardFormParams.A01(nPb).cardFormAnalyticsParams;
        nmb.A04(cardFormAnalyticsParams.paymentsFlowStep, cardFormAnalyticsParams.paymentsLoggingSessionData, str);
    }

    private void A05(String str) {
        boolean zA07 = A07(str);
        LTH lth = this.A03;
        Integer num = C0RG.A00;
        if (zA07) {
            A03(lth, num);
            return;
        }
        C49763Nxr c49763Nxr = this.A0C;
        CardFormParams cardFormParams = this.A02;
        lth.A1j(num, CardFormParams.A03(cardFormParams, c49763Nxr.A00).AeD(cardFormParams), false);
    }

    private boolean A06(Country country, String str) {
        if (CardFormParams.A03(this.A02, (C46842MSk) this.A00.get()).BVd(this.A02) || !A0C(country, VerifyField.ZIP)) {
            return true;
        }
        return AbstractC47331MgJ.A00(country, str);
    }

    private boolean A07(String str) {
        C49763Nxr c49763Nxr = this.A0C;
        CardFormParams cardFormParams = this.A02;
        if (C49763Nxr.A00(NMg.A00(cardFormParams.AeC().newCreditCardOption, str), str)) {
            return CardFormParams.A03(cardFormParams, c49763Nxr.A00).BXS(cardFormParams, NMg.A00(cardFormParams.AeC().newCreditCardOption, str));
        }
        return false;
    }

    public void A08() {
        ImageView imageView;
        int i;
        LTH lth = this.A03;
        boolean zA1N = AnonymousClass001.A1N(CardFormParams.A01(this).cardFormStyleParams.hideCardIcon ? 1 : 0);
        ImageView imageView2 = lth.A03;
        if (zA1N) {
            imageView2.setVisibility(8);
            imageView = lth.A03;
            i = 2;
        } else {
            imageView2.setVisibility(0);
            imageView = lth.A03;
            i = 1;
        }
        imageView.setImportantForAccessibility(i);
    }

    public void A09(FbUserSession fbUserSession, Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) {
        A04(this, "payflows_click");
        if (AbstractC36439HSu.A0b(this.A08).A07()) {
            return;
        }
        A0F(country, str, str2, str3, str4, str5, str6, str7, str8);
        if (A0D(country, null, str, str2, str3, str4, str5, str6, str7, str8)) {
            A02(fbUserSession, new C48200Mvp(country, str6, str7, str5, str4, str, str8 == null ? null : str8.trim(), str2, str3, 0, 0, z));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0A(Integer num, String str) {
        Integer num2;
        boolean z;
        ImmutableSet immutableSet;
        String strTrim;
        int length;
        LTH lth;
        String strAmg;
        LTH lth2;
        Integer num3;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            C49763Nxr c49763Nxr = this.A0C;
            CardFormParams cardFormParams = this.A02;
            FbPaymentCardType fbPaymentCardTypeA00 = NMg.A00(cardFormParams.AeC().newCreditCardOption, str);
            C46842MSk c46842MSk = c49763Nxr.A00;
            boolean zBXS = CardFormParams.A03(cardFormParams, c46842MSk).BXS(cardFormParams, fbPaymentCardTypeA00);
            LTH lth3 = this.A03;
            num2 = C0RG.A00;
            if (zBXS) {
                A03(lth3, num2);
            } else {
                CardFormParams cardFormParams2 = this.A02;
                lth3.A1j(num2, CardFormParams.A03(cardFormParams2, c46842MSk).AeD(cardFormParams2), false);
            }
            HQK hqk = this.A09;
            C46842MSk c46842MSk2 = (C46842MSk) this.A00.get();
            CardFormStyle cardFormStyle = CardFormParams.A01(this).cardFormStyle;
            ImmutableMap immutableMap = c46842MSk2.A02;
            if (!immutableMap.containsKey(cardFormStyle)) {
                cardFormStyle = CardFormStyle.SIMPLE;
            }
            C49738Nvy c49738Nvy = (C49738Nvy) ((MVB) immutableMap.get(cardFormStyle)).A04.get();
            NewCreditCardOption newCreditCardOption = CardFormParams.A01(this).newCreditCardOption;
            if (newCreditCardOption == null || ((immutableSet = newCreditCardOption.A02) != null && immutableSet.size() == 1 && immutableSet.contains(MHR.A02))) {
                C24750yX.A0G(str, 0);
                String strA15 = AbstractC44812L6r.A15(str, "[^\\d+]");
                if (strA15.length() < 6) {
                    ListenableFuture listenableFuture = c49738Nvy.A04;
                    if (listenableFuture != null) {
                        listenableFuture.cancel(true);
                        c49738Nvy.A04 = null;
                    }
                } else {
                    String strSubstring = strA15.substring(0, 6);
                    if (!strSubstring.equals(c49738Nvy.A05)) {
                        ListenableFuture listenableFuture2 = c49738Nvy.A04;
                        if (listenableFuture2 != null) {
                            listenableFuture2.cancel(true);
                            c49738Nvy.A04 = null;
                        }
                        C47816Moj c47816Moj = c49738Nvy.A03;
                        ValidatePaymentCardBinParams validatePaymentCardBinParams = new ValidatePaymentCardBinParams();
                        Preconditions.checkArgument(!AbstractC29281Ij.A0A(strSubstring));
                        Preconditions.checkArgument(strSubstring.length() == 6);
                        validatePaymentCardBinParams.A00 = strSubstring;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C2AH c2ahA00 = c47816Moj.A00.A00(validatePaymentCardBinParams);
                        c49738Nvy.A04 = c2ahA00;
                        c49738Nvy.A05 = strSubstring;
                        C1E6.A0C(c49738Nvy.A01, new C45226LaA(hqk, c49738Nvy), c2ahA00);
                    }
                }
            }
            if (!AbstractC29281Ij.A0A(str)) {
                CardFormParams cardFormParams3 = this.A02;
                if (!CardFormParams.A03(cardFormParams3, c49763Nxr.A00).BXS(cardFormParams3, NMg.A00(cardFormParams3.AeC().newCreditCardOption, str))) {
                    z = this.A05 ? false : true;
                    FbPaymentCardType fbPaymentCardTypeA002 = NMg.A00(CardFormParams.A02(this).newCreditCardOption, str);
                    if (!A07(str)) {
                        this.A03.A1j(num2, null, true);
                        this.A03.A1g(C0RG.A01);
                    } else if (str.length() == 0) {
                        this.A03.A1j(num2, null, true);
                    } else if (!AbstractC29281Ij.A0A(str) && AbstractC44812L6r.A15(str, "[^\\d+]").length() == fbPaymentCardTypeA002.mPaymentCardType.cardLength && !C49763Nxr.A00(fbPaymentCardTypeA002, str)) {
                        A05(str);
                    }
                    this.A03.A1f(fbPaymentCardTypeA002);
                }
                this.A05 = z;
                FbPaymentCardType fbPaymentCardTypeA0022 = NMg.A00(CardFormParams.A02(this).newCreditCardOption, str);
                if (!A07(str)) {
                }
                this.A03.A1f(fbPaymentCardTypeA0022);
            }
        } else if (iIntValue == 7) {
            this.A03.A1d();
            if (str == null || (strTrim = str.trim()) == null || (length = strTrim.length()) < 2 || length > 45 || !strTrim.matches("^[\\u0014-\\u007E]*$")) {
                LTH lth4 = this.A03;
                num2 = C0RG.A15;
                lth4.A1j(num2, this.A0D.A00.getString(2132019805), false);
            } else {
                LTH lth5 = this.A03;
                num2 = C0RG.A15;
                A03(lth5, num2);
            }
        } else if (iIntValue == 1) {
            this.A03.A1d();
            C49768Nxw c49768Nxw = this.A0E;
            if (c49768Nxw.BYP(new C49759Nxn(str))) {
                LTH lth6 = this.A03;
                num2 = C0RG.A01;
                lth6.A1j(num2, null, true);
                lth2 = this.A03;
                num3 = C0RG.A0C;
                lth2.A1g(num3);
            } else if (str.length() < 5) {
                LTH lth7 = this.A03;
                num2 = C0RG.A01;
                lth7.A1j(num2, null, true);
            } else {
                lth = this.A03;
                num2 = C0RG.A01;
                strAmg = c49768Nxw.Amg(new C49759Nxn(str));
                lth.A1j(num2, strAmg, false);
            }
        } else {
            if (iIntValue != 2) {
                if (iIntValue == 3) {
                    this.A03.A1d();
                    if (str.length() <= 5) {
                        this.A03.A1j(C0RG.A0N, null, true);
                    }
                    this.A03.A1i(C0RG.A0N);
                    return;
                }
                return;
            }
            this.A03.A1d();
            String strA0p = AbstractC22356AkH.A0p(this.A03.A0L.A02);
            C49765Nxt c49765Nxt = this.A0F;
            if (c49765Nxt.BYP(A01(strA0p, str))) {
                LTH lth8 = this.A03;
                num2 = C0RG.A0C;
                lth8.A1j(num2, null, true);
                lth2 = this.A03;
                num3 = C0RG.A0N;
                lth2.A1g(num3);
            } else {
                if (str.length() < (NMg.A02(strA0p) == FbPaymentCardType.A01 ? 4 : 3)) {
                    LTH lth9 = this.A03;
                    num2 = C0RG.A0C;
                    lth9.A1j(num2, null, true);
                } else {
                    lth = this.A03;
                    num2 = C0RG.A0C;
                    strAmg = c49765Nxt.Amg(A01(strA0p, str));
                    lth.A1j(num2, strAmg, false);
                }
            }
        }
        this.A03.A1i(num2);
    }

    public boolean A0B(FbUserSession fbUserSession, Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, boolean z) throws Resources.NotFoundException {
        IBinder windowToken;
        A04(this, "payflows_done_click");
        if (!CardFormParams.A01(this).shouldNotSubmitFormOnDoneClick) {
            A0F(country, str, str2, str3, str4, str5, str6, str7, str8);
            if (!A0D(country, null, str, str2, str3, str4, str5, str6, str7, str8)) {
                return false;
            }
            A02(fbUserSession, new C48200Mvp(country, str6, str7, str5, str4, str, str8 == null ? null : str8.trim(), str2, str3, 0, 0, z));
            return true;
        }
        A0F(country, str, str2, str3, str4, str5, str6, str7, str8);
        LTH lth = this.A03;
        C48351Mzo c48351Mzo = lth.A0X;
        View currentFocus = lth.getActivity().getCurrentFocus();
        if (currentFocus != null && (windowToken = currentFocus.getWindowToken()) != null) {
            c48351Mzo.A01.hideSoftInputFromWindow(windowToken, 0);
        }
        return A0D(country, null, str, str2, str3, str4, str5, str6, str7, str8);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0016 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0C(Country country, VerifyField verifyField) {
        ImmutableList immutableListBN0;
        boolean zContains;
        CardFormCommonParams cardFormCommonParamsA01 = CardFormParams.A01(this);
        NewCreditCardOption newCreditCardOption = cardFormCommonParamsA01.newCreditCardOption;
        FbPaymentCard fbPaymentCard = cardFormCommonParamsA01.fbPaymentCard;
        if (newCreditCardOption != null) {
            AdditionalFields additionalFields = newCreditCardOption.A01;
            if (additionalFields != null) {
                zContains = additionalFields.A00(country, verifyField);
                if (!zContains) {
                    return true;
                }
            }
        } else if (fbPaymentCard != null && (immutableListBN0 = fbPaymentCard.BN0()) != null) {
            zContains = immutableListBN0.contains(VerifyField.ZIP);
            if (!zContains) {
            }
        }
        return false;
    }

    public boolean A0D(Country country, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        IBinder windowToken;
        if (this instanceof Ly6) {
            return ((Ly6) this).A0E(country, str, str2, str3, str4, str5, str6, str7, str8);
        }
        boolean zA0E = A0E(country, str, str2, str3, str4, str5, str6, str7, str8);
        if (!zA0E || num == C0RG.A15) {
            return zA0E;
        }
        LTH lth = this.A03;
        C48351Mzo c48351Mzo = lth.A0X;
        View currentFocus = lth.getActivity().getCurrentFocus();
        if (currentFocus == null || (windowToken = currentFocus.getWindowToken()) == null) {
            return zA0E;
        }
        c48351Mzo.A01.hideSoftInputFromWindow(windowToken, 0);
        return zA0E;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0E(Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        boolean z;
        boolean z2;
        if (str8 != null) {
            z = this.A0D.BYP(new C49759Nxn(str8));
        }
        if (!A07(str)) {
            z2 = this.A03.A0L.A05;
        }
        return z && z2 && this.A0E.BYP(new C49759Nxn(str2)) && this.A0F.BYP(A01(str, str3)) && A06(country, str4);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0F(Country country, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) throws Resources.NotFoundException {
        Integer num;
        LTH lth;
        String strAmg;
        Resources resources;
        int i;
        if (CardFormParams.A02(this).fbPaymentCard == null && str8 != null) {
            C49764Nxs c49764Nxs = this.A0D;
            if (!c49764Nxs.BYP(new C49759Nxn(str8))) {
                LTH lth2 = this.A03;
                num = C0RG.A15;
                lth2.A1g(num);
                boolean zBYP = c49764Nxs.BYP(new C49759Nxn(str8));
                lth = this.A03;
                if (zBYP) {
                    A03(lth, num);
                    return false;
                }
                resources = c49764Nxs.A00;
                i = 2132019805;
            }
            strAmg = resources.getString(i);
        } else {
            if (CardFormParams.A02(this).fbPaymentCard == null && !A07(str)) {
                this.A03.A1g(C0RG.A00);
                A05(str);
                return false;
            }
            C49768Nxw c49768Nxw = this.A0E;
            if (c49768Nxw.BYP(new C49759Nxn(str2))) {
                C49765Nxt c49765Nxt = this.A0F;
                if (c49765Nxt.BYP(A01(str, str3))) {
                    if (A06(country, str4)) {
                        return true;
                    }
                    LTH lth3 = this.A03;
                    Integer num2 = C0RG.A0N;
                    lth3.A1g(num2);
                    boolean zA06 = A06(country, str4);
                    LTH lth4 = this.A03;
                    if (zA06) {
                        A03(lth4, num2);
                        return false;
                    }
                    C49770Nxy c49770Nxy = this.A0B;
                    C49758Nxm c49758Nxm = new C49758Nxm();
                    c49758Nxm.A01 = str4;
                    c49758Nxm.A00 = country;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lth4.A1j(num2, c49770Nxy.Amg(c49758Nxm), false);
                    return false;
                }
                LTH lth5 = this.A03;
                num = C0RG.A0C;
                lth5.A1g(num);
                boolean zBYP2 = c49765Nxt.BYP(A01(str, str3));
                lth = this.A03;
                if (zBYP2) {
                    A03(lth, num);
                    return false;
                }
                strAmg = c49765Nxt.Amg(A01(str, str3));
            } else {
                LTH lth6 = this.A03;
                num = C0RG.A01;
                lth6.A1g(num);
                boolean zBYP3 = c49768Nxw.BYP(new C49759Nxn(str2));
                lth = this.A03;
                if (zBYP3) {
                    A03(lth, num);
                    return false;
                }
                resources = c49768Nxw.A00;
                i = 2132017992;
                strAmg = resources.getString(i);
            }
        }
        lth.A1j(num, strAmg, false);
        return false;
    }
}
