package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.OOd */
/* loaded from: classes9.dex */
public final class C50367OOd extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f3052$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C50367OOd(Object obj, int i) {
        super(0);
        this.f3052$t = i;
        this.A00 = obj;
    }

    public static C2JG A00(C479229a c479229a, Object obj, int i) {
        return C2JB.A00(c479229a, new C50367OOd(obj, i));
    }

    public static C50367OOd A01(Object obj, int i) {
        return new C50367OOd(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:309:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x0706 A[PHI: r4
      0x0706: PHI (r4v1 java.lang.String) = (r4v0 java.lang.String), (r4v3 java.lang.String) binds: [B:454:0x0703, B:437:0x06c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:475:0x077e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0781 A[PHI: r0
      0x0781: PHI (r0v57 java.lang.Object) = (r0v21 java.lang.Object), (r0v58 java.lang.Object) binds: [B:474:0x077c, B:423:0x067e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        Object obj;
        MutableLiveData mutableLiveData;
        String stringExtra;
        String strA0H;
        Intent intent;
        Intent intent2;
        boolean zA0U;
        C48213Mw2 c48213Mw2;
        Function0 function0;
        C45162LUe c45162LUe;
        NG9 ng9;
        C46097Lq7 c46097Lq7;
        Integer num;
        Integer num2;
        C45167LUj c45167LUj;
        BTP btp;
        Object next;
        boolean z;
        C45033LLb c45033LLbA00;
        Function1 opb;
        C45161LUd c45161LUd;
        CardDetails cardDetails;
        ContactValuesModel contactValuesModel;
        MutableLiveData mutableLiveData2;
        String str;
        List listA0M;
        C2JG c2jg;
        Function1 function1;
        C45161LUd c45161LUd2;
        CardDetails cardDetails2;
        ContactValuesModel contactValuesModel2;
        Bundle extras;
        switch (this.f3052$t) {
            case 0:
                ContactValuesModel contactValuesModel3 = ((ContactEntryModel) this.A00).A00;
                String str2 = contactValuesModel3.A0A;
                if (str2 == null) {
                    str2 = "";
                }
                if (str2.length() != 0) {
                    return str2;
                }
                String str3 = contactValuesModel3.A0B;
                return str3 == null ? "" : str3;
            case 1:
                obj = ((ContactEntryModel) this.A00).A00.A0C;
                return obj != null ? "" : obj;
            case 2:
                obj = ((ContactEntryModel) this.A00).A00.A01;
                if (obj != null) {
                }
                break;
            case 3:
                obj = ((ContactEntryModel) this.A00).A00.A00;
                if (obj != null) {
                }
                break;
            case 4:
                obj = ((ContactEntryModel) this.A00).A00.A0F;
                if (obj != null) {
                }
                break;
            case 5:
                obj = ((ContactEntryModel) this.A00).A00.A03;
                if (obj != null) {
                }
                break;
            case 6:
                obj = ((ContactEntryModel) this.A00).A00.A0D;
                if (obj != null) {
                }
                break;
            case 7:
                C45161LUd c45161LUd3 = (C45161LUd) this.A00;
                NG9 ng92 = c45161LUd3.A01;
                ContactEntryModel contactEntryModel = c45161LUd3.A00;
                zA0U = C24750yX.A0U(ng92, contactEntryModel);
                if (contactEntryModel.A04 != null) {
                    NHD.A02(ng92.A0N, "ent Id for contact entry to save is not null");
                    c45161LUd2 = c45161LUd3;
                    c45161LUd2.A05();
                    return C0Es.A00;
                }
                Integer num3 = C0RG.A01;
                EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                Integer num4 = C0RG.A00;
                NNj.A01(ng92, new BTK(enumC99524kr, num3, num4));
                N4S.A00(new C49111Ngh(ng92, zA0U ? 1 : 0), contactEntryModel, EnumC46598MHg.A05, ng92);
                String strA00 = AbstractC47057Mbb.A00(C100314mH.A04(contactEntryModel).keySet());
                MHW mhw = MHW.A03;
                BTK btk = new BTK(enumC99524kr, num3, num4);
                C48213Mw2 c48213Mw22 = ng92.A07;
                NHE.A00(new C46101LqC(null, null, null, null, strA00, strA00, null, null, AbstractC48725NNn.A00(c48213Mw22), enumC99524kr.value, AbstractC44813L6s.A0m("presented_end_of_session", String.valueOf(c48213Mw22.A03.A07), N4V.A01(c48213Mw22)), NMV.A01(ng92)), mhw, ng92, btk, "ACCEPTED_SAVE");
                NMQ.A00(ng92);
                C41875Jqv.A00(ng92.A0H, C18N.A0t(ng92.A00, R.string._name_removed__res_0x7f1401d7), null, null).A01();
                c48213Mw2 = ng92.A07;
                c45161LUd = c45161LUd3;
                c48213Mw2.A03.A07 = zA0U;
                c45161LUd2 = c45161LUd;
                c45161LUd2.A05();
                return C0Es.A00;
            case 8:
            case 13:
            case 17:
            case 24:
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((AbstractC48413N3w) this.A00).A08(C0RG.A00);
                return C0Es.A00;
            case 9:
                C45161LUd c45161LUd4 = (C45161LUd) this.A00;
                return new IOR(c45161LUd4.A00, c45161LUd4.A01, c45161LUd4.A03);
            case 10:
                function0 = ((C46141Lrv) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 11:
                function0 = ((C46141Lrv) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 12:
                C45162LUe c45162LUe2 = (C45162LUe) this.A00;
                List list = c45162LUe2.A03;
                MutableLiveData mutableLiveData3 = c45162LUe2.A00;
                ContactEntryModel contactEntryModel2 = (ContactEntryModel) list.get(C18P.A03((Number) mutableLiveData3.getValue()));
                NG9 ng93 = c45162LUe2.A01;
                Number number = (Number) mutableLiveData3.getValue();
                int iIntValue = number != null ? number.intValue() : 0;
                Integer num5 = C0RG.A00;
                AbstractC48722NNi.A03(contactEntryModel2, ng93, new BTK(EnumC99524kr.A03, num5, num5), iIntValue, false);
                c45161LUd2 = c45162LUe2;
                c45161LUd2.A05();
                return C0Es.A00;
            case 14:
                c45162LUe = (C45162LUe) this.A00;
                ng9 = c45162LUe.A01;
                c46097Lq7 = ng9.A07.A08;
                BTP btp2 = c46097Lq7.A00;
                num = C0RG.A01;
                MbB.A00(ng9, btp2, num);
                BTP btp3 = c46097Lq7.A00;
                num2 = C0RG.A00;
                NHF.A01(ng9, new BTK(EnumC99524kr.A03, num2, num2), btp3, num);
                MutableLiveData mutableLiveData4 = c45162LUe.A00;
                int iA03 = C18P.A03((Number) mutableLiveData4.getValue());
                List list2 = c45162LUe.A03;
                Number number2 = (Number) mutableLiveData4.getValue();
                c45167LUj = new C45167LUj((ContactEntryModel) list2.get(number2 != null ? number2.intValue() : 0), ng9, iA03);
                c45162LUe.A07(c45167LUj);
                btp = c46097Lq7.A00;
                C18P.A1I(btp, num);
                C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, num2, C0RG.A07, num2, C0RG.A01);
                AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
                AbstractC47036MbG.A00(ng9, c99544ktA00, btp, null);
                AbstractC47038MbI.A00(c99544ktA00, btp);
                c99544ktA00.A01("upsert_type", num.intValue() != 0 ? "edit" : "add_new");
                NG9.A01(ng9, c99544ktA00);
                return C0Es.A00;
            case 15:
                c45162LUe = (C45162LUe) this.A00;
                ng9 = c45162LUe.A01;
                c46097Lq7 = ng9.A07.A08;
                BTP btp4 = c46097Lq7.A00;
                num = C0RG.A00;
                num2 = num;
                MbB.A00(ng9, btp4, num);
                NHF.A01(ng9, new BTK(EnumC99524kr.A03, num, num), c46097Lq7.A00, num);
                Number number3 = (Number) c45162LUe.A00.getValue();
                c45167LUj = new C45167LUj(null, ng9, number3 != null ? number3.intValue() : 0);
                c45162LUe.A07(c45167LUj);
                btp = c46097Lq7.A00;
                C18P.A1I(btp, num);
                C99544kt c99544ktA002 = AbstractC47035MbF.A00(ng9, num2, C0RG.A07, num2, C0RG.A01);
                AbstractC47037MbH.A00(ng9, c99544ktA002, btp);
                AbstractC47036MbG.A00(ng9, c99544ktA002, btp, null);
                AbstractC47038MbI.A00(c99544ktA002, btp);
                c99544ktA002.A01("upsert_type", num.intValue() != 0 ? "edit" : "add_new");
                NG9.A01(ng9, c99544ktA002);
                return C0Es.A00;
            case 16:
                C45168LUk c45168LUk = (C45168LUk) this.A00;
                MutableLiveData mutableLiveData5 = c45168LUk.A05;
                if (!C24750yX.areEqual(mutableLiveData5.getValue(), true)) {
                    mutableLiveData5.setValue(true);
                    c45168LUk.A02.setValue(false);
                    c45168LUk.A04.setValue(false);
                    CardDetails cardDetails3 = (CardDetails) c45168LUk.A0C.get(C18P.A03((Number) c45168LUk.A07.getValue()));
                    String str4 = (String) c45168LUk.A00.getValue();
                    if (str4 != null) {
                        NG9 ng94 = c45168LUk.A08;
                        LifecycleOwner lifecycleOwner = ng94.A03;
                        BTK btk2 = c45168LUk.A09;
                        int iA04 = AbstractC93754aD.A04(cardDetails3, btk2, 1);
                        C48213Mw2 c48213Mw23 = ng94.A07;
                        C99424kh c99424kh = ng94.A0D;
                        MHW mhwA00 = NQJ.A00(c48213Mw23, c99424kh);
                        String strA002 = AbstractC47055MbZ.A00(c48213Mw23, c99424kh);
                        Integer num6 = C0RG.A00;
                        NHE.A02(NNm.A00(c48213Mw23, num6), mhwA00, ng94, "SUBMITTED_CVV_VERIFICATION", strA002);
                        C46102LqD c46102LqD = c48213Mw23.A0A;
                        c46102LqD.A00++;
                        if (!c46102LqD.A0B) {
                            N4U.A00(ng94, btk2, cardDetails3, num6);
                        }
                        EnumC99524kr enumC99524kr2 = EnumC99524kr.A06;
                        C24750yX.A0G(num6, iA04);
                        Integer num7 = C0RG.A0N;
                        Integer num8 = C0RG.A0Y;
                        Integer num9 = C0RG.A01;
                        C99544kt c99544ktA003 = AbstractC47035MbF.A00(ng94, num7, num8, num9, num7);
                        BTP btpA00 = NG9.A00(ng94, c99544ktA003);
                        AbstractC47039MbJ.A00(c99544ktA003, btk2, null, num6);
                        AbstractC47036MbG.A00(ng94, c99544ktA003, btpA00, null);
                        AbstractC47038MbI.A00(c99544ktA003, btpA00);
                        AbstractC48724NNl.A01(ng94, c99544ktA003);
                        NMT.A03(ng94, c99544ktA003, null);
                        NG9.A01(ng94, c99544ktA003);
                        if (c48213Mw23.A0N.A01 && NQC.A00(c48213Mw23, cardDetails3) != null) {
                            NMS.A01(enumC99524kr2, EnumC46598MHg.A02, ng94.A0J, null, num9, c48213Mw23.A03.A03, null, AbstractC48419N4h.A00(cardDetails3));
                        }
                        if (lifecycleOwner == null) {
                            NHD.A01(ng94.A0N, num6, C0RG.A0C);
                        } else if (C24750yX.areEqual(cardDetails3.A02, false)) {
                            String str5 = (String) c45168LUk.A06.getValue();
                            if (str5 != null) {
                                StringBuilder sbA0k = AnonymousClass001.A0k();
                                int length = str5.length();
                                for (int i = 0; i < length; i++) {
                                    AbstractC22364AkP.A19(str5, sbA0k, i);
                                }
                                String string = sbA0k.toString();
                                if (string != null) {
                                    OMP omp = new OMP(c45168LUk, 0);
                                    LDK ldk = new LDK(c45168LUk, 6);
                                    C24750yX.A0G(btk2, 7);
                                    if (NQ7.A0C(cardDetails3, string)) {
                                        C48357Mzv c48357MzvA00 = NDW.A04.A00();
                                        C17980lP c17980lP = C17980lP.A00;
                                        C24750yX.A0C(c17980lP);
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        String str6 = cardDetails3.A0B;
                                        if (str6 != null) {
                                            c45033LLbA00 = new C45033LLb(((N0Y) c48357MzvA00.A02.get()).A04.A08(str6, string, "IAB_AUTOFILL"));
                                            opb = new OPD(c45033LLbA00, lifecycleOwner, c48357MzvA00, ng94, btk2, ldk, c17980lP, omp, str6, str4, 0, jCurrentTimeMillis);
                                            c45033LLbA00.observe(lifecycleOwner, new HUD(opb, 3));
                                        }
                                        NHD.A01(ng94.A0N, num9, num9);
                                    }
                                }
                            }
                        } else {
                            OMP omp2 = new OMP(c45168LUk, 1);
                            LDK ldk2 = new LDK(c45168LUk, 7);
                            C24750yX.A0G(btk2, 6);
                            C48357Mzv c48357MzvA002 = NDW.A04.A00();
                            C17980lP c17980lP2 = C17980lP.A00;
                            C24750yX.A0C(c17980lP2);
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            String str7 = cardDetails3.A0B;
                            if (str7 != null) {
                                C48213Mw2 c48213Mw24 = ng94.A07;
                                Iterator itA10 = AbstractC22353AkE.A10(c48213Mw24.A0F.A00);
                                while (true) {
                                    if (itA10.hasNext()) {
                                        next = itA10.next();
                                        if (C24750yX.areEqual(((W3CCardDetail) next).A00.A0B, str7)) {
                                        }
                                    } else {
                                        next = null;
                                    }
                                }
                                W3CCardDetail w3CCardDetail = (W3CCardDetail) next;
                                String strA01 = c48357MzvA002.A01();
                                if (w3CCardDetail != null && !w3CCardDetail.A06) {
                                    String str8 = w3CCardDetail.A02;
                                    C24750yX.A0C(str8);
                                    if (!AbstractC18130li.A0Q(str8)) {
                                        strA01 = str8;
                                    }
                                }
                                N4Y.A01(ng94, btk2, num6, str7);
                                NMR.A01(ng94, str7);
                                String str9 = w3CCardDetail != null ? w3CCardDetail.A05 : null;
                                if (!c48213Mw24.A0N.A01 || w3CCardDetail == null) {
                                    z = false;
                                    c45033LLbA00 = C48357Mzv.A00(c48357MzvA002, str7, str4, strA01, str9, z);
                                    opb = new OPB(lifecycleOwner, c45033LLbA00, ng94, c17980lP2, str7, ldk2, omp2, 1, jCurrentTimeMillis2);
                                    c45033LLbA00.observe(lifecycleOwner, new HUD(opb, 3));
                                } else {
                                    z = true;
                                    if (w3CCardDetail.A05 == null) {
                                    }
                                    c45033LLbA00 = C48357Mzv.A00(c48357MzvA002, str7, str4, strA01, str9, z);
                                    opb = new OPB(lifecycleOwner, c45033LLbA00, ng94, c17980lP2, str7, ldk2, omp2, 1, jCurrentTimeMillis2);
                                    c45033LLbA00.observe(lifecycleOwner, new HUD(opb, 3));
                                }
                            }
                            NHD.A01(ng94.A0N, num9, num9);
                        }
                    }
                }
                return C0Es.A00;
            case 18:
                C45168LUk c45168LUk2 = (C45168LUk) this.A00;
                ng9 = c45168LUk2.A08;
                C46102LqD c46102LqD2 = ng9.A07.A0A;
                BTP btp5 = c46102LqD2.A01;
                num = C0RG.A00;
                num2 = num;
                MbB.A00(ng9, btp5, num);
                NHF.A01(ng9, new BTK(EnumC99524kr.A06, num, num), c46102LqD2.A01, num);
                c45168LUk2.A07(new C45166LUi(ng9, num));
                btp = c46102LqD2.A01;
                C18P.A1I(btp, num);
                C99544kt c99544ktA0022 = AbstractC47035MbF.A00(ng9, num2, C0RG.A07, num2, C0RG.A01);
                AbstractC47037MbH.A00(ng9, c99544ktA0022, btp);
                AbstractC47036MbG.A00(ng9, c99544ktA0022, btp, null);
                AbstractC47038MbI.A00(c99544ktA0022, btp);
                c99544ktA0022.A01("upsert_type", num.intValue() != 0 ? "edit" : "add_new");
                NG9.A01(ng9, c99544ktA0022);
                return C0Es.A00;
            case 19:
                function0 = ((C46143Lrx) this.A00).A0B;
                function0.invoke();
                return C0Es.A00;
            case 20:
                function0 = ((C46143Lrx) this.A00).A0C;
                function0.invoke();
                return C0Es.A00;
            case 21:
                mutableLiveData = ((C46143Lrx) this.A00).A03;
                return AbstractC22353AkE.A0q(AbstractC22359AkK.A1Y(mutableLiveData.getValue()));
            case 22:
                mutableLiveData = ((C46143Lrx) this.A00).A04;
                return AbstractC22353AkE.A0q(AbstractC22359AkK.A1Y(mutableLiveData.getValue()));
            case 23:
                C45164LUg c45164LUg = (C45164LUg) this.A00;
                if (C18O.A1Y(c45164LUg.A00.getValue(), true)) {
                    NG9 ng95 = c45164LUg.A03;
                    cardDetails = c45164LUg.A05;
                    ContactEntryModel contactEntryModel3 = c45164LUg.A01;
                    C24750yX.A0I(ng95, cardDetails);
                    if (contactEntryModel3 != null && NPe.A06(contactEntryModel3, ng95) && (contactValuesModel = contactEntryModel3.A00) != null) {
                        Address addressA04 = AbstractC100254m8.A04(contactValuesModel);
                        NE6 ne6 = new NE6(cardDetails);
                        ne6.A00 = addressA04;
                        cardDetails = new CardDetails(ne6);
                    }
                } else {
                    cardDetails = c45164LUg.A05;
                }
                NG9 ng96 = c45164LUg.A03;
                ContactEntryModel contactEntryModel4 = c45164LUg.A02;
                zA0U = false;
                BTK btk3 = new BTK(EnumC99524kr.A04, C0RG.A01, C0RG.A00, c45164LUg.A04());
                C24750yX.A0G(ng96, 0);
                C24750yX.A0H(cardDetails, 1, contactEntryModel4);
                NNj.A01(ng96, btk3);
                c48213Mw2 = ng96.A07;
                N4d.A01(c48213Mw2, btk3, C0RG.A0C);
                NHD.A00(c48213Mw2, ng96.A0D, btk3, null, ng96.A0N, "onHybridSaveAccepted");
                if (!AbstractC48725NNn.A04(contactEntryModel4, ng96)) {
                    N4S.A00(new C49111Ngh(ng96, 0), contactEntryModel4, EnumC46598MHg.A05, ng96);
                }
                NHC.A02(ng96, btk3, cardDetails);
                c45161LUd = c45164LUg;
                c48213Mw2.A03.A07 = zA0U;
                c45161LUd2 = c45161LUd;
                c45161LUd2.A05();
                return C0Es.A00;
            case 25:
                function0 = ((C46142Lrw) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 26:
                function0 = ((C46142Lrw) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 27:
                C46142Lrw c46142Lrw = (C46142Lrw) this.A00;
                return new IOR(c46142Lrw.A02, c46142Lrw.A03, c46142Lrw.A05);
            case 28:
                mutableLiveData2 = ((C46142Lrw) this.A00).A00;
                Boolean bool = (Boolean) mutableLiveData2.getValue();
                mutableLiveData2.postValue(bool != null ? AbstractC22353AkE.A0q(bool.booleanValue()) : null);
                return C0Es.A00;
            case 29:
                C45165LUh c45165LUh = (C45165LUh) this.A00;
                NG9 ng97 = c45165LUh.A04;
                NE6 ne62 = new NE6(c45165LUh.A06);
                Integer num10 = c45165LUh.A07;
                Integer num11 = C0RG.A00;
                if (num10 == num11 || num10 == C0RG.A0C) {
                    ne62.A0C = (String) c45165LUh.A00.getValue();
                }
                Integer num12 = C0RG.A01;
                if ((num10 == num12 || num10 == C0RG.A0C) && (str = (String) c45165LUh.A01.getValue()) != null && (listA0M = AbstractC18130li.A0M(str, new char[]{'/'}, 0)) != null && listA0M.size() == 2) {
                    ne62.A04 = ECG.A0n(C18N.A0w(listA0M, 0));
                    ne62.A05 = AbstractC48417N4f.A00(ECG.A0n(C18N.A0w(listA0M, 1)));
                }
                CardDetails cardDetails4 = new CardDetails(ne62);
                C24750yX.A0G(ng97, 0);
                EnumC99524kr enumC99524krA00 = NNm.A00(ng97.A07, num11);
                NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524krA00 != null ? enumC99524krA00.value : null, NEQ.A00.A00(ng97, null), false), ng97, "ACCEPTED_CONFIRM_DETAILS_SAVE");
                Integer num13 = C0RG.A0N;
                C99544kt c99544ktA004 = AbstractC47035MbF.A00(ng97, num13, C0RG.A15, num12, num13);
                BTP btp6 = ng97.A07.A09.A01;
                AbstractC47037MbH.A00(ng97, c99544ktA004, btp6);
                AbstractC47039MbJ.A00(c99544ktA004, new BTK(EnumC99524kr.A06, num12, num11), false, null);
                AbstractC47038MbI.A00(c99544ktA004, btp6);
                NG9.A01(ng97, c99544ktA004);
                NHC.A01(null, EnumC46598MHg.A05, ng97, null, cardDetails4, null);
                c45161LUd2 = c45165LUh;
                c45161LUd2.A05();
                return C0Es.A00;
            case 31:
                function0 = ((C38487INg) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 32:
                function0 = ((C38487INg) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C45166LUi c45166LUi = (C45166LUi) this.A00;
                NG9 ng98 = c45166LUi.A00;
                NHF.A02(ng98, ng98.A07.A08.A00, C0RG.A15);
                c45166LUi.A06();
                return C0Es.A00;
            case 34:
                function0 = ((C46136Lrq) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c2jg = (C2JG) this.A00;
                function1 = OPV.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 36:
                C45163LUf c45163LUf = (C45163LUf) this.A00;
                if (AbstractC22359AkK.A1Y(c45163LUf.A00.getValue())) {
                    NG9 ng99 = c45163LUf.A02;
                    cardDetails2 = c45163LUf.A04;
                    ContactEntryModel contactEntryModel5 = c45163LUf.A01;
                    C24750yX.A0I(ng99, cardDetails2);
                    if (contactEntryModel5 != null && NPe.A06(contactEntryModel5, ng99) && (contactValuesModel2 = contactEntryModel5.A00) != null) {
                        Address addressA042 = AbstractC100254m8.A04(contactValuesModel2);
                        NE6 ne63 = new NE6(cardDetails2);
                        ne63.A00 = addressA042;
                        cardDetails2 = new CardDetails(ne63);
                    }
                } else {
                    cardDetails2 = c45163LUf.A04;
                }
                NHC.A02(c45163LUf.A02, new BTK(EnumC99524kr.A06, C0RG.A01, C0RG.A00, c45163LUf.A04()), cardDetails2);
                c45161LUd2 = c45163LUf;
                c45161LUd2.A05();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((C46140Lru) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C46140Lru) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                mutableLiveData2 = ((C46140Lru) this.A00).A00;
                Boolean bool2 = (Boolean) mutableLiveData2.getValue();
                mutableLiveData2.postValue(bool2 != null ? AbstractC22353AkE.A0q(bool2.booleanValue()) : null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                mutableLiveData2 = ((ILI) this.A00).A00;
                Boolean bool22 = (Boolean) mutableLiveData2.getValue();
                mutableLiveData2.postValue(bool22 != null ? AbstractC22353AkE.A0q(bool22.booleanValue()) : null);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return this.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c2jg = (C2JG) this.A00;
                function1 = OPW.A00;
                c2jg.A05(function1);
                return C0Es.A00;
            case 44:
                InterfaceC50561OYr interfaceC50561OYr = (InterfaceC50561OYr) this.A00;
                C24750yX.A0F(interfaceC50561OYr);
                Intent intent3 = interfaceC50561OYr.getIntent();
                if (intent3 != null && (extras = intent3.getExtras()) != null) {
                    extras.getBoolean("BrowserLiteIntent.EXTRA_IS_LOGGING_ENABLED");
                }
                CallerContext.A06(Nj1.class);
                AbstractC42441ti.A00();
                C95914eP.A0F(C95914eP.A0C());
                C06D.A03(null, "FBPayCoroutines Factory is not provided!");
                throw C0RU.createAndThrow();
            case 45:
                InterfaceC12540aG interfaceC12540aGA0K = AbstractC93754aD.A0K();
                InterfaceC50561OYr interfaceC50561OYr2 = ((NH4) this.A00).mFragmentController;
                String stringExtra2 = (interfaceC50561OYr2 == null || (intent2 = interfaceC50561OYr2.getIntent()) == null) ? null : intent2.getStringExtra("tracking_codes");
                String strA012 = AbstractC104534v3.A01();
                if (interfaceC50561OYr2 == null || (intent = interfaceC50561OYr2.getIntent()) == null) {
                    stringExtra = null;
                    if (interfaceC50561OYr2 == null) {
                        strA0H = null;
                    }
                    String strA003 = AbstractC47069Mbn.A00(strA0H);
                    String strA013 = AbstractC48728NNx.A01(interfaceC50561OYr2 != null ? interfaceC50561OYr2.getIntent() : null, stringExtra2);
                    Long lA0g = strA013 == null ? AbstractC18180ln.A0g(strA013) : null;
                    String strA02 = (stringExtra2 != null || stringExtra2.length() == 0) ? null : AbstractC48728NNx.A02(stringExtra2);
                    C48131MuJ c48131MuJ = new C48131MuJ();
                    c48131MuJ.A04 = strA012;
                    c48131MuJ.A01 = stringExtra;
                    c48131MuJ.A02 = strA003;
                    c48131MuJ.A00 = lA0g;
                    c48131MuJ.A03 = strA02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return new NKm(interfaceC12540aGA0K, c48131MuJ);
                }
                stringExtra = intent.getStringExtra("session_id");
                LVK lvkBKL = interfaceC50561OYr2.BKL();
                if (lvkBKL != null) {
                    strA0H = lvkBKL.A0H();
                }
                String strA0032 = AbstractC47069Mbn.A00(strA0H);
                String strA0132 = AbstractC48728NNx.A01(interfaceC50561OYr2 != null ? interfaceC50561OYr2.getIntent() : null, stringExtra2);
                if (strA0132 == null) {
                }
                if (stringExtra2 != null) {
                }
                C48131MuJ c48131MuJ2 = new C48131MuJ();
                c48131MuJ2.A04 = strA012;
                c48131MuJ2.A01 = stringExtra;
                c48131MuJ2.A02 = strA0032;
                c48131MuJ2.A00 = lA0g;
                c48131MuJ2.A03 = strA02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new NKm(interfaceC12540aGA0K, c48131MuJ2);
            case 46:
                obj = this.A00;
                if (obj == null) {
                    Context context = AbstractC47483Mis.A00;
                    return new NM0(AnonymousClass001.A09(), AbstractC47074Mbs.A00());
                }
            case 47:
                return BitmapFactory.decodeResource(((C37090HiN) this.A00).A01.getResources(), C01892.fb_ic_square_outline_24);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new PorterDuffColorFilter(((Paint) ((C37090HiN) this.A00).A04.getValue()).getColor(), PorterDuff.Mode.SRC_IN);
            default:
                Paint paint = new Paint();
                paint.setColor(AbstractC22353AkE.A03(((C37090HiN) this.A00).A01, EnumC41571rt.A1U));
                paint.setTextSize(32.0f);
                paint.setStrokeWidth(4.0f);
                paint.setStyle(Paint.Style.STROKE);
                return paint;
        }
    }
}
