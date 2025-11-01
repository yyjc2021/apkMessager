package p000X;

import android.content.Context;
import android.telephony.TelephonyManager;
import android.util.SparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import com.google.common.base.Function;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NHC {
    public static final void A00(ContactEntryModel contactEntryModel, NG9 ng9, BTP btp, CardDetails cardDetails) {
        C24750yX.A0I(ng9, cardDetails);
        C24750yX.A0G(btp, 3);
        if (NPe.A07(ng9, cardDetails)) {
            contactEntryModel = AbstractC44812L6r.A0L(AbstractC100254m8.A02(cardDetails.A00));
        }
        C45163LUf c45163LUf = new C45163LUf();
        c45163LUf.A02 = ng9;
        c45163LUf.A04 = cardDetails;
        c45163LUf.A01 = contactEntryModel;
        MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B(AbstractC22353AkE.A0q(NPe.A07(ng9, cardDetails)));
        c45163LUf.A00 = mutableLiveDataA0B;
        boolean z = ng9.A07.A05.A08;
        c45163LUf.A05 = z;
        C50367OOd c50367OOdA01 = C50367OOd.A01(c45163LUf, 36);
        C50367OOd c50367OOdA012 = C50367OOd.A01(c45163LUf, 37);
        C46140Lru c46140Lru = new C46140Lru();
        c46140Lru.A02 = ng9;
        c46140Lru.A03 = cardDetails;
        c46140Lru.A01 = contactEntryModel;
        c46140Lru.A00 = mutableLiveDataA0B;
        c46140Lru.A04 = c50367OOdA01;
        c46140Lru.A05 = c50367OOdA012;
        c46140Lru.A06 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c45163LUf.A03 = c46140Lru;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        MTP mtpA00 = AbstractC47066Mbk.A00(ng9, c45163LUf);
        if (mtpA00 == null) {
            NNj.A04(ng9, btp, C0RG.A0j);
            return;
        }
        AbstractC48413N3w.A02(mtpA00);
        EnumC99524kr enumC99524kr = EnumC99524kr.A06;
        NMP.A01(enumC99524kr, ng9, mtpA00, null, btp, null);
        C48389N2c c48389N2cA00 = N4O.A00(ng9, AbstractC47046MbQ.A00(AbstractC47062Mbg.A00(ng9, cardDetails)), "PAYMENT_AUTOFILL");
        c48389N2cA00.A0K = !ng9.A07.A05.A06;
        Set setKeySet = AbstractC100254m8.A06(contactEntryModel != null ? contactEntryModel.A00 : null).keySet();
        if (setKeySet == null) {
            setKeySet = C18170lm.A00;
        }
        c48389N2cA00.A04 = AbstractC47057Mbb.A00(AbstractC061104s.A00(NMz.A0G, setKeySet));
        c48389N2cA00.A0A = enumC99524kr.value;
        AbstractC48422N4k.A00(ng9, c48389N2cA00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b1  */
    /* JADX WARN: Type inference failed for: r0v115, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v116, types: [X.NDv] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(MH5 mh5, EnumC46598MHg enumC46598MHg, NG9 ng9, BTK btk, CardDetails cardDetails, Function2 function2) {
        LifecycleOwner lifecycleOwner;
        Integer num;
        int iIntValue;
        int length;
        ListenableFuture listenableFutureA00;
        Function h78;
        Executor executor;
        String string;
        String strA0r;
        ListenableFuture listenableFutureA02;
        Object value;
        String str;
        C17980lP c17980lP = C17980lP.A00;
        C24750yX.A0C(c17980lP);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C48372N0p c48372N0p = ng9.A0O;
        if (c48372N0p != null) {
            CardDetails cardDetails2 = cardDetails;
            MutableLiveData mutableLiveData = new MutableLiveData();
            try {
                num = cardDetails.A05;
            } catch (IllegalArgumentException e) {
                C46812MRc c46812MRc = new C46812MRc();
                c46812MRc.A00 = null;
                c46812MRc.A01 = e;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mutableLiveData.postValue(c46812MRc);
            }
            if (num == null || num.intValue() < 2000) {
                throw AnonymousClass001.A0L("expiryYear is not defined");
            }
            Integer num2 = cardDetails.A04;
            if (num2 == null || 1 > (iIntValue = num2.intValue()) || iIntValue >= 13) {
                throw AnonymousClass001.A0L("expiryMonth is not defined");
            }
            String str2 = cardDetails.A0C;
            if (str2 == null || 3 > (length = AbstractC93744aC.A0r(str2).length()) || length >= 5) {
                throw AnonymousClass001.A0L("csc is not defined");
            }
            String str3 = cardDetails.A0A;
            if (str3 == null || AbstractC18130li.A0Q(str3)) {
                throw AnonymousClass001.A0L("pan is not defined");
            }
            Context applicationContext = c48372N0p.A00.getApplicationContext();
            boolean zA1X = C18N.A1X(NOo.A00(), 36310512530948509L);
            Address address = cardDetails.A00;
            CardDetails cardDetails3 = null;
            if (zA1X && (address == null || (str = address.A02) == null || AbstractC18130li.A0Q(str))) {
                TelephonyManager telephonyManager = (TelephonyManager) applicationContext.getSystemService("phone");
                String simCountryIso = telephonyManager == null ? "" : telephonyManager.getSimCountryIso();
                if (simCountryIso.isEmpty()) {
                    TelephonyManager telephonyManager2 = (TelephonyManager) applicationContext.getSystemService("phone");
                    simCountryIso = telephonyManager2 == null ? "" : telephonyManager2.getNetworkCountryIso();
                    if (simCountryIso.isEmpty()) {
                        simCountryIso = AbstractC165617oR.A0A(applicationContext).locale.getCountry();
                        if (simCountryIso.isEmpty()) {
                            simCountryIso = Locale.getDefault().getCountry();
                        }
                    }
                }
                C24750yX.A0C(simCountryIso);
                String strA0t = AbstractC93754aD.A0t(simCountryIso);
                NDv nDv = address != null ? new NDv(address) : new Object();
                nDv.A02 = strA0t;
                Address address2 = new Address(nDv);
                NE6 ne6 = new NE6(cardDetails);
                ne6.A00 = address2;
                cardDetails3 = new CardDetails(ne6);
            }
            C48357Mzv c48357Mzv = c48372N0p.A06;
            if (c48357Mzv == null) {
                C24750yX.A0O("w3cAppRepo");
                throw C0RU.createAndThrow();
            }
            if (cardDetails3 != null) {
                cardDetails2 = cardDetails3;
            }
            N0Y n0y = (N0Y) c48357Mzv.A02.get();
            W3CCardDetail w3CCardDetail = new W3CCardDetail(cardDetails2, null, "", null, null, null, false);
            FBCreditCardFormApi fBCreditCardFormApiA00 = n0y.A00.A00();
            SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
            CardDetails cardDetails4 = w3CCardDetail.A00;
            Integer num3 = cardDetails4.A04;
            Integer num4 = cardDetails4.A05;
            sparseArrayA0f.append(14, AbstractC93744aC.A0v("%02d%02d", Arrays.copyOf(new Object[]{num3, num4 != null ? Integer.valueOf(num4.intValue() % 100) : null}, 2)));
            sparseArrayA0f.append(15, cardDetails4.A0C);
            sparseArrayA0f.append(13, cardDetails4.A0A);
            Address address3 = cardDetails4.A00;
            if (address3 != null) {
                String str4 = address3.A00;
                if (str4 != null && !AbstractC18130li.A0Q(str4)) {
                    sparseArrayA0f.append(2, str4);
                }
                String str5 = address3.A05;
                if (str5 != null && !AbstractC18130li.A0Q(str5)) {
                    sparseArrayA0f.append(5, str5);
                }
                String str6 = address3.A06;
                if (str6 != null && !AbstractC18130li.A0Q(str6)) {
                    sparseArrayA0f.append(6, str6);
                }
                String str7 = address3.A01;
                if (str7 != null && !AbstractC18130li.A0Q(str7)) {
                    sparseArrayA0f.append(7, str7);
                }
                String str8 = address3.A04;
                if (str8 != null && !AbstractC18130li.A0Q(str8)) {
                    sparseArrayA0f.append(8, str8);
                }
                String str9 = address3.A02;
                if (str9 != null && !AbstractC18130li.A0Q(str9)) {
                    sparseArrayA0f.append(21, str9);
                }
                String str10 = address3.A07;
                if (str10 != null && !AbstractC18130li.A0Q(str10)) {
                    sparseArrayA0f.append(9, str10);
                }
            }
            if (sparseArrayA0f.get(12) == null) {
                boolean zA1V = C18N.A1V(C1DO.A09, AbstractC93744aC.A0L(BlueFBPayGatingProvider.A00(fBCreditCardFormApiA00.A00).A00), 36311728009514822L);
                FbUserSession fbUserSession = fBCreditCardFormApiA00.A01;
                if (zA1V) {
                    listenableFutureA02 = C18N.A0f();
                    AbstractC42681u7.A02(null, null, new C22561Ang(fBCreditCardFormApiA00, sparseArrayA0f, listenableFutureA02, fbUserSession, (InterfaceC09350Kg) null, 12), AbstractC43061un.A01(AbstractC43031uk.A00()), 3);
                    C45033LLb c45033LLb = new C45033LLb(new C49870O1w(new C49872O1y(C49872O1y.A03, listenableFutureA02), new C36872Heh(new C36872Heh(n0y, 21), 19)));
                    LifecycleOwner lifecycleOwner2 = c48372N0p.A01;
                    C36872Heh c36872Heh = new C36872Heh(mutableLiveData, 20);
                    C24750yX.A0G(lifecycleOwner2, 1);
                    C48882Nce c48882Nce = new C48882Nce();
                    c48882Nce.A00 = c45033LLb;
                    c48882Nce.A01 = c36872Heh;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c45033LLb.observe(lifecycleOwner2, c48882Nce);
                    value = c45033LLb.getValue();
                    if (value != null) {
                        c48882Nce.onChanged(value);
                    }
                    NMS.A01(EnumC99524kr.A06, enumC46598MHg, ng9.A0J, btk, C0RG.A01, ng9.A07.A03.A03, null, AbstractC48419N4h.A00(cardDetails));
                    C48891Ncn c48891Ncn = new C48891Ncn(0, mh5, mutableLiveData, function2, ng9, cardDetails, btk);
                    lifecycleOwner = ng9.A03;
                    if (lifecycleOwner == null) {
                        mutableLiveData.observe(lifecycleOwner, c48891Ncn);
                    } else {
                        NHD.A02(ng9.A0N, "lifecycleOwner is null");
                    }
                    mutableLiveData.observeForever(new C48892Nco(mutableLiveData, enumC46598MHg, ng9, c17980lP, btk, cardDetails, c48372N0p, jCurrentTimeMillis));
                }
                EZI eziA01 = FBCreditCardFormApi.A01(sparseArrayA0f, fBCreditCardFormApiA00);
                String strA0k = AbstractC44814L6t.A0k(sparseArrayA0f, 13);
                listenableFutureA00 = C2AA.A02(new L7T((Function1) new C43993Koo(32, fBCreditCardFormApiA00, eziA01), 16), FBCreditCardFormApi.A02(sparseArrayA0f, fBCreditCardFormApiA00), fBCreditCardFormApiA00.A07);
                h78 = new H78(strA0k, fBCreditCardFormApiA00, 0);
                NCU ncuA0D = C95914eP.A0D();
                C24750yX.A0C(ncuA0D);
                executor = ncuA0D.A00.A03;
            } else {
                EZI ezi = new EZI(66);
                Object obj = sparseArrayA0f.get(22);
                C03R c03rA04 = FBCreditCardFormApi.A04(AbstractC44814L6t.A0k(sparseArrayA0f, 14));
                String strA0k2 = AbstractC44814L6t.A0k(sparseArrayA0f, 15);
                String strA0k3 = AbstractC44814L6t.A0k(sparseArrayA0f, 13);
                String strA0k4 = AbstractC44814L6t.A0k(sparseArrayA0f, 20);
                C24750yX.A0G(strA0k3, 0);
                AbstractC44812L6r.A15(strA0k3, "\\s+");
                ezi.A0A("credit_card_id", strA0k4);
                ezi.A0A("expiry_month", (String) c03rA04.first);
                ezi.A0A("expiry_year", (String) c03rA04.second);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
                c58472jeA0H.A0A("sensitive_string_value", strA0k2);
                ezi.A06(c58472jeA0H, "csc");
                AbstractC44813L6s.A11(ezi, fBCreditCardFormApiA00.A08);
                ezi.A0A("logging_id", String.valueOf(obj));
                ezi.A06(FBCreditCardFormApi.A00(sparseArrayA0f, fBCreditCardFormApiA00, false), "billing_address");
                Object obj2 = sparseArrayA0f.get(2);
                if (obj2 != null && (string = obj2.toString()) != null && (strA0r = AbstractC93744aC.A0r(string)) != null && !AbstractC18130li.A0Q(strA0r)) {
                    ezi.A0A("cardholder_name", strA0r);
                }
                ((Lag) fBCreditCardFormApiA00.A06).A00 = AbstractC47330MgI.A00();
                listenableFutureA00 = L7R.A00(fBCreditCardFormApiA00.A07, fBCreditCardFormApiA00, ezi, 12);
                h78 = O4A.A00;
                executor = C1E5.A01;
            }
            listenableFutureA02 = C2AA.A02(h78, listenableFutureA00, executor);
            C45033LLb c45033LLb2 = new C45033LLb(new C49870O1w(new C49872O1y(C49872O1y.A03, listenableFutureA02), new C36872Heh(new C36872Heh(n0y, 21), 19)));
            LifecycleOwner lifecycleOwner22 = c48372N0p.A01;
            C36872Heh c36872Heh2 = new C36872Heh(mutableLiveData, 20);
            C24750yX.A0G(lifecycleOwner22, 1);
            C48882Nce c48882Nce2 = new C48882Nce();
            c48882Nce2.A00 = c45033LLb2;
            c48882Nce2.A01 = c36872Heh2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c45033LLb2.observe(lifecycleOwner22, c48882Nce2);
            value = c45033LLb2.getValue();
            if (value != null) {
            }
            NMS.A01(EnumC99524kr.A06, enumC46598MHg, ng9.A0J, btk, C0RG.A01, ng9.A07.A03.A03, null, AbstractC48419N4h.A00(cardDetails));
            C48891Ncn c48891Ncn2 = new C48891Ncn(0, mh5, mutableLiveData, function2, ng9, cardDetails, btk);
            lifecycleOwner = ng9.A03;
            if (lifecycleOwner == null) {
            }
            mutableLiveData.observeForever(new C48892Nco(mutableLiveData, enumC46598MHg, ng9, c17980lP, btk, cardDetails, c48372N0p, jCurrentTimeMillis));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(NG9 ng9, BTK btk, CardDetails cardDetails) {
        boolean z;
        MTP mtpA00;
        Integer num;
        boolean zA0Q = C24750yX.A0Q(0, ng9, cardDetails);
        EnumC99524kr enumC99524kr = (EnumC99524kr) btk.A01;
        if (enumC99524kr != EnumC99524kr.A04) {
            C48213Mw2 c48213Mw2 = ng9.A07;
            N4d.A01(c48213Mw2, btk, C0RG.A0C);
            NHD.A00(c48213Mw2, ng9.A0D, btk, null, ng9.A0N, "onPaymentSaveAccepted");
            NNj.A01(ng9, btk);
        }
        C48213Mw2 c48213Mw22 = ng9.A07;
        c48213Mw22.A09.A03 = zA0Q;
        boolean zA07 = NQ7.A07(cardDetails);
        C24750yX.A0G(enumC99524kr, zA0Q ? 1 : 0);
        C48213Mw2 c48213Mw23 = ng9.A07;
        if (zA07 == zA0Q) {
            C46082Lpj c46082Lpj = c48213Mw23.A05;
            MHL mhl = c46082Lpj.A04;
            NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524kr.value, NEQ.A00.A00(ng9, null), NMV.A01(ng9)), ng9, mhl == MHL.A02 ? "ACCEPTED_SAVE" : (mhl == MHL.A04 && c46082Lpj.A08) ? "ACCEPTED_RE_OPT_IN" : "ACCEPTED_ADD_NEW_CARD");
            A01(null, EnumC46598MHg.A05, ng9, btk, cardDetails, null);
            c48213Mw22.A03.A07 = false;
        } else {
            String str = c48213Mw23.A05.A04 == MHL.A02 ? "ACCEPTED_PARTIAL_SAVE" : "ACCEPTED_PARTIAL_ADD_NEW_CARD";
            String str2 = enumC99524kr.value;
            boolean zA01 = NMV.A01(ng9);
            NEQ neq = NEQ.A00;
            NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, str2, neq.A00(ng9, null), zA01), ng9, str);
            Integer num2 = C0RG.A00;
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A15, num2, num2);
            BTP btp = ng9.A07.A09.A01;
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            Integer num3 = C0RG.A01;
            AbstractC47039MbJ.A00(c99544ktA00, new BTK(enumC99524kr, num3, num2), null, null);
            AbstractC47038MbI.A00(c99544ktA00, btp);
            NG9.A01(ng9, c99544ktA00);
            C45165LUh c45165LUh = new C45165LUh();
            c45165LUh.A04 = ng9;
            c45165LUh.A06 = cardDetails;
            boolean zA08 = NQ7.A08(cardDetails);
            if (!NQ7.A0A(cardDetails) || (num = cardDetails.A05) == null || num.intValue() < 2000) {
                z = true;
                if (!zA08) {
                    num2 = num3;
                } else if (z) {
                    num2 = C0RG.A0C;
                }
                c45165LUh.A07 = num2;
                MutableLiveData mutableLiveDataA0B = AbstractC22352AkD.A0B("");
                c45165LUh.A00 = mutableLiveDataA0B;
                MutableLiveData mutableLiveDataA0B2 = AbstractC22352AkD.A0B(false);
                c45165LUh.A02 = mutableLiveDataA0B2;
                MutableLiveData mutableLiveDataA0B3 = AbstractC22352AkD.A0B("");
                c45165LUh.A01 = mutableLiveDataA0B3;
                MutableLiveData mutableLiveDataA0B4 = AbstractC22352AkD.A0B(false);
                c45165LUh.A03 = mutableLiveDataA0B4;
                C50367OOd c50367OOdA01 = C50367OOd.A01(c45165LUh, 29);
                C50367OOd c50367OOdA012 = C50367OOd.A01(c45165LUh, 30);
                C24750yX.A0G(num2, 3);
                C38487INg c38487INg = new C38487INg();
                c38487INg.A04 = ng9;
                c38487INg.A05 = cardDetails;
                c38487INg.A06 = num2;
                c38487INg.A00 = mutableLiveDataA0B;
                c38487INg.A02 = mutableLiveDataA0B2;
                c38487INg.A01 = mutableLiveDataA0B3;
                c38487INg.A03 = mutableLiveDataA0B4;
                c38487INg.A07 = c50367OOdA01;
                c38487INg.A08 = c50367OOdA012;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c45165LUh.A05 = c38487INg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mtpA00 = AbstractC47066Mbk.A00(ng9, c45165LUh);
                if (mtpA00 != null) {
                    AbstractC47033MbD.A00(enumC99524kr, ng9, num3, num3, null);
                } else {
                    AbstractC48413N3w.A02(mtpA00);
                    NMP.A01(enumC99524kr, ng9, mtpA00, null, ng9.A07.A09.A01, null);
                    NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524kr.value, neq.A00(ng9, null), false), ng9, "PROMPTED_CONFIRM_DETAILS_SAVE");
                }
            } else {
                z = false;
                if (!NQ7.A09(cardDetails)) {
                }
                if (!zA08) {
                }
                c45165LUh.A07 = num2;
                MutableLiveData mutableLiveDataA0B5 = AbstractC22352AkD.A0B("");
                c45165LUh.A00 = mutableLiveDataA0B5;
                MutableLiveData mutableLiveDataA0B22 = AbstractC22352AkD.A0B(false);
                c45165LUh.A02 = mutableLiveDataA0B22;
                MutableLiveData mutableLiveDataA0B32 = AbstractC22352AkD.A0B("");
                c45165LUh.A01 = mutableLiveDataA0B32;
                MutableLiveData mutableLiveDataA0B42 = AbstractC22352AkD.A0B(false);
                c45165LUh.A03 = mutableLiveDataA0B42;
                C50367OOd c50367OOdA013 = C50367OOd.A01(c45165LUh, 29);
                C50367OOd c50367OOdA0122 = C50367OOd.A01(c45165LUh, 30);
                C24750yX.A0G(num2, 3);
                C38487INg c38487INg2 = new C38487INg();
                c38487INg2.A04 = ng9;
                c38487INg2.A05 = cardDetails;
                c38487INg2.A06 = num2;
                c38487INg2.A00 = mutableLiveDataA0B5;
                c38487INg2.A02 = mutableLiveDataA0B22;
                c38487INg2.A01 = mutableLiveDataA0B32;
                c38487INg2.A03 = mutableLiveDataA0B42;
                c38487INg2.A07 = c50367OOdA013;
                c38487INg2.A08 = c50367OOdA0122;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c45165LUh.A05 = c38487INg2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mtpA00 = AbstractC47066Mbk.A00(ng9, c45165LUh);
                if (mtpA00 != null) {
                }
            }
        }
        NMQ.A01(ng9);
    }
}
