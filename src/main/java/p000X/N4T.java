package p000X;

import android.content.Context;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.orca.R;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes9.dex */
public abstract class N4T {
    /* JADX WARN: Removed duplicated region for block: B:329:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:553:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0447  */
    /* JADX WARN: Removed duplicated region for block: B:559:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0477  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x047a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final BTN A00(ContactEntryModel contactEntryModel, NG9 ng9, BTP btp) {
        MHL mhl;
        MHL mhl2;
        BTN btn;
        Integer num;
        CardDetails cardDetailsA03;
        boolean z;
        EnumC99524kr enumC99524kr;
        C41875Jqv c41875Jqv;
        String strA00;
        C03R c03rA17;
        L73 l73;
        int i;
        String str;
        String str2;
        C48213Mw2 c48213Mw2;
        String str3;
        String str4;
        MH5 mh5;
        Address address;
        NDv nDv;
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw22 = ng9.A07;
        BSQ bsqA00 = AbstractC48416N4e.A00(c48213Mw22);
        if (bsqA00 == null) {
            return new BTN(1, (Object) C0RG.A1O, false);
        }
        CardDetails cardDetailsA00 = NQ7.A00(AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A09) ? AbstractC48421N4j.A01(ng9) : null, bsqA00);
        long jCurrentTimeMillis = System.currentTimeMillis();
        C48213Mw2 c48213Mw23 = ng9.A07;
        C46100LqB c46100LqB = c48213Mw23.A02;
        BSQ bsq = c46100LqB.A01;
        if (bsq != null) {
            Long l = c46100LqB.A05;
            long jLongValue = l != null ? jCurrentTimeMillis - l.longValue() : 0L;
            MHW mhwA00 = NQJ.A00(c48213Mw23, ng9.A0D);
            if (MHW.A03 != mhwA00 && NQJ.A0F(c48213Mw23, bsq)) {
                NHE.A00(new C46101LqC(null, null, null, Long.valueOf(jLongValue), null, null, null, null, null, null, C05A.A0E(), false), mhwA00, ng9, null, "FORM_COMPLETION");
            }
        }
        C48213Mw2 c48213Mw24 = ng9.A07;
        BSQ bsq2 = c48213Mw24.A02.A01;
        if (bsq2 != null && MHW.A03 != NQJ.A00(c48213Mw24, ng9.A0D) && NQJ.A0F(c48213Mw24, bsq2)) {
            C99544kt c99544ktA00 = AbstractC47035MbF.A00(ng9, C0RG.A15, C0RG.A0u, C0RG.A01, C0RG.A0N);
            AbstractC47038MbI.A00(c99544ktA00, btp);
            AbstractC47037MbH.A00(ng9, c99544ktA00, btp);
            NMT.A01(ng9, c99544ktA00);
            NG9.A01(ng9, c99544ktA00);
        }
        boolean z2 = c48213Mw22.A09.A04;
        boolean z3 = c48213Mw22.A05.A08;
        C48213Mw2 c48213Mw25 = ng9.A07;
        BSQ bsqA002 = AbstractC48416N4e.A00(c48213Mw25);
        if (bsqA002 == null) {
            num = C0RG.A1O;
        } else {
            C99424kh c99424kh = ng9.A0D;
            if (!AbstractC47061Mbf.A00(c48213Mw25, c99424kh)) {
                num = C0RG.A15;
            } else if (AbstractC47059Mbd.A00(ng9)) {
                num = C0RG.A04;
            } else if (z2) {
                num = C0RG.A05;
            } else {
                CardDetails cardDetailsA002 = NQ7.A00(null, bsqA002);
                boolean zA07 = NQ7.A07(cardDetailsA002);
                if (zA07 || NQ7.A06(cardDetailsA002)) {
                    C48213Mw2 c48213Mw26 = ng9.A07;
                    String str5 = c48213Mw26.A0A.A06;
                    if (str5 != null) {
                        List listA00 = C48213Mw2.A00(c48213Mw26);
                        if (!(listA00 instanceof Collection) || !listA00.isEmpty()) {
                            Iterator it = listA00.iterator();
                            while (it.hasNext()) {
                                CardDetails cardDetails = ((W3CCardDetail) it.next()).A00;
                                if (C24750yX.areEqual(cardDetails.A0B, str5) && C24750yX.areEqual(cardDetails.A06, EnumC99904lX.A02.value)) {
                                    num = C0RG.A0J;
                                    break;
                                }
                            }
                            if (zA07 || (cardDetailsA03 = NQ7.A03(cardDetailsA002, NQC.A02(C48213Mw2.A00(c48213Mw25)))) == null || cardDetailsA03.A0B == null || cardDetailsA002.A0A == null) {
                                mhl = c48213Mw25.A05.A04;
                                mhl2 = MHL.A04;
                                if (mhl != mhl2 && !z3) {
                                    num = C0RG.A03;
                                } else if (c99424kh.A02(true)) {
                                    num = C0RG.A1G;
                                } else if (mhl != mhl2) {
                                    if (NQ7.A03(cardDetailsA002, NQC.A06(ng9.A07, ng9.A0D)) != null) {
                                        num = C0RG.A02;
                                    } else {
                                        C48213Mw2 c48213Mw27 = ng9.A07;
                                        BT0 bt0 = c48213Mw27.A0N;
                                        if (bt0.A00 != null) {
                                            CardDetails cardDetailsA032 = NQ7.A03(cardDetailsA002, NQC.A05(c48213Mw27, ng9.A0D));
                                            if (C24750yX.areEqual(cardDetailsA032 != null ? cardDetailsA032.A0B : null, bt0.A00)) {
                                                num = C0RG.A09;
                                            }
                                        } else if (zA07 && !c48213Mw25.A03.A07 && AbstractC48726NNo.A03(c48213Mw25, c99424kh, true)) {
                                            num = C0RG.A01;
                                        } else if (c48213Mw25.A09.A05 && (zA07 || NQ7.A07(NQ7.A02(ng9, cardDetailsA002)))) {
                                            num = C0RG.A07;
                                        } else {
                                            btn = new BTN(1, (Object) null, true);
                                        }
                                    }
                                }
                            } else {
                                num = C0RG.A08;
                            }
                        } else if (zA07) {
                            mhl = c48213Mw25.A05.A04;
                            mhl2 = MHL.A04;
                            if (mhl != mhl2) {
                                if (c99424kh.A02(true)) {
                                }
                            }
                        }
                    }
                    if (!btn.A01) {
                        if (contactEntryModel == null || !(!AbstractC48725NNn.A04(contactEntryModel, ng9))) {
                            NHC.A00(contactEntryModel, ng9, btp, cardDetailsA00);
                        } else {
                            Mb3.A00(contactEntryModel, ng9, btp, cardDetailsA00);
                        }
                        C48213Mw2 c48213Mw28 = ng9.A07;
                        AbstractC48416N4e.A01(c48213Mw28);
                        C99424kh c99424kh2 = ng9.A0D;
                        C24750yX.A0G(c48213Mw28, 0);
                        C24750yX.A0G(c99424kh2, 1);
                        if (!AbstractC48726NNo.A02(c48213Mw28, c99424kh2, false) || AbstractC48726NNo.A03(c48213Mw28, c99424kh2, false) || !NQ7.A07(cardDetailsA00) || contactEntryModel == null) {
                            return btn;
                        }
                        NMU.A00(c48213Mw28);
                        return btn;
                    }
                    Number number = (Number) btn.A00;
                    if (number == null) {
                        number = C0RG.A00;
                    }
                    int iA04 = AbstractC93754aD.A04(number, cardDetailsA00, 1);
                    N4P.A00(ng9, ng9.A07.A02.A03, cardDetailsA00, "PAGE_START");
                    int iIntValue = number.intValue();
                    if (iIntValue != 1) {
                        if (iIntValue == 16) {
                            CardDetails cardDetailsA033 = NQ7.A03(cardDetailsA00, NQC.A02(C48213Mw2.A00(ng9.A07)));
                            if (cardDetailsA033 == null || (str = cardDetailsA033.A0B) == null || (str2 = cardDetailsA00.A0A) == null) {
                                return btn;
                            }
                            new C45033LLb(((N0Y) NDW.A04.A00().A02.get()).A04.A08(str, str2, "IAB_AUTOFILL_SILENT_BINDING"));
                            return btn;
                        }
                        if (iIntValue == 15) {
                            if (!NQ7.A07(cardDetailsA00)) {
                                cardDetailsA00 = NQ7.A02(ng9, cardDetailsA00);
                            }
                            c48213Mw2 = ng9.A07;
                            c48213Mw2.A09.A06 = true;
                            NHC.A01(null, EnumC46598MHg.A06, ng9, null, cardDetailsA00, null);
                        } else {
                            if (iIntValue != 10 || (str3 = cardDetailsA00.A0A) == null || (str4 = cardDetailsA00.A0C) == null) {
                                return btn;
                            }
                            c48213Mw2 = ng9.A07;
                            CardDetails cardDetailsA034 = NQ7.A03(cardDetailsA00, NQC.A07(C48213Mw2.A00(c48213Mw2)));
                            if (cardDetailsA034 == null) {
                                return btn;
                            }
                            NE6 ne6 = new NE6(cardDetailsA034);
                            ne6.A0A = str3;
                            ne6.A0C = str4;
                            CardDetails cardDetails2 = new CardDetails(ne6);
                            Address address2 = cardDetailsA00.A00;
                            C99424kh c99424kh3 = ng9.A0D;
                            C28471Ev c28471Ev = AbstractC99644l3.A08;
                            if (!AbstractC44810L6p.A1T(c99424kh3, c28471Ev) || !NPe.A08(cardDetails2.A00, address2)) {
                                return btn;
                            }
                            if (address2 != null) {
                                String str6 = address2.A05;
                                if (str6 != null) {
                                    boolean z4 = true;
                                    if (!(!AbstractC18130li.A0Q(str6))) {
                                        z4 = false;
                                        address = cardDetails2.A00;
                                        NE6 ne62 = new NE6(cardDetails2);
                                        if (address != null) {
                                            nDv = new NDv(address2);
                                        } else {
                                            nDv = new NDv(address);
                                            String str7 = address2.A00;
                                            if (str7 == null) {
                                                str7 = address.A00;
                                            }
                                            nDv.A00 = str7;
                                            if (str6 == null) {
                                                str6 = address.A05;
                                            }
                                            nDv.A05 = str6;
                                            nDv.A06 = z4 ? address2.A06 : address.A06;
                                            String str8 = address2.A01;
                                            if (str8 == null) {
                                                str8 = address.A01;
                                            }
                                            nDv.A01 = str8;
                                            String str9 = address2.A04;
                                            if (str9 == null) {
                                                str9 = address.A04;
                                            }
                                            nDv.A04 = str9;
                                            String str10 = address2.A07;
                                            if (str10 == null) {
                                                str10 = address.A07;
                                            }
                                            nDv.A07 = str10;
                                        }
                                        ne62.A00 = new Address(nDv);
                                        cardDetails2 = new CardDetails(ne62);
                                    } else {
                                        Address address3 = cardDetails2.A00;
                                        if (C24750yX.areEqual(address3 != null ? address3.A05 : null, str6)) {
                                        }
                                        address = cardDetails2.A00;
                                        NE6 ne622 = new NE6(cardDetails2);
                                        if (address != null) {
                                        }
                                        ne622.A00 = new Address(nDv);
                                        cardDetails2 = new CardDetails(ne622);
                                    }
                                }
                            }
                            c48213Mw2.A09.A06 = true;
                            if (AbstractC44810L6p.A1T(ng9.A0D, c28471Ev) && NPe.A08(cardDetails2.A00, address2)) {
                                Address address4 = cardDetails2.A00;
                                List listA1H = AbstractC16250gj.A1H(C18N.A17(address4 != null ? address4.A00 : null, address2 != null ? address2.A00 : null), C18N.A17(address4 != null ? address4.A05 : null, address2 != null ? address2.A05 : null), C18N.A17(address4 != null ? address4.A01 : null, address2 != null ? address2.A01 : null), C18N.A17(address4 != null ? address4.A04 : null, address2 != null ? address2.A04 : null), C18N.A17(address4 != null ? address4.A07 : null, address2 != null ? address2.A07 : null));
                                if (!(listA1H instanceof Collection) || !listA1H.isEmpty()) {
                                    Iterator it2 = listA1H.iterator();
                                    while (it2.hasNext()) {
                                        C03R c03rA12 = AbstractC22353AkE.A12(it2);
                                        String str11 = (String) c03rA12.first;
                                        String str12 = (String) c03rA12.second;
                                        if (str11 == null || AbstractC18130li.A0Q(str11)) {
                                            if (str12 != null && !AbstractC18130li.A0Q(str12)) {
                                                mh5 = MH5.A02;
                                                break;
                                            }
                                        }
                                    }
                                }
                                mh5 = MH5.A03;
                                NHC.A01(mh5, EnumC46598MHg.A06, ng9, null, cardDetails2, null);
                            } else {
                                mh5 = MH5.A02;
                                NHC.A01(mh5, EnumC46598MHg.A06, ng9, null, cardDetails2, null);
                            }
                        }
                        AbstractC48416N4e.A01(c48213Mw2);
                        return btn;
                    }
                    if (contactEntryModel != null) {
                        z = !AbstractC48725NNn.A04(contactEntryModel, ng9);
                        if (z) {
                            enumC99524kr = EnumC99524kr.A04;
                        }
                        boolean zA01 = AbstractC48420N4i.A01(enumC99524kr, ng9);
                        C48213Mw2 c48213Mw29 = ng9.A07;
                        String str13 = 1 - (c48213Mw29.A05.A04 == MHL.A03 ? C0RG.A0C : C0RG.A01).intValue() == 0 ? "SHOW_OPT_IN_DIALOG" : "SHOW_SAVE_DIALOG";
                        Integer num2 = C0RG.A01;
                        N4O.A01(enumC99524kr, ng9, num2, str13);
                        NMU.A02(c48213Mw29, !z ? contactEntryModel.A00 : null, enumC99524kr);
                        if (z) {
                            if (zA01) {
                                NNj.A04(ng9, btp, C0RG.A0u);
                                c41875Jqv = ng9.A0H;
                                strA00 = AbstractC48726NNo.A00(ng9);
                                c03rA17 = C18N.A17(ng9.A00.getString(R.string._name_removed__res_0x7f1401df), new C22368AkU(3, ng9, btp, cardDetailsA00, contactEntryModel));
                                l73 = new L73(44, btp, ng9);
                                i = 45;
                                C41875Jqv.A01(ng9, c41875Jqv, strA00, c03rA17, l73, new L73(i, btp, ng9), null);
                                return btn;
                            }
                            NNj.A04(ng9, btp, num2);
                            return btn;
                        }
                        if (zA01) {
                            NNj.A04(ng9, btp, C0RG.A0u);
                            c41875Jqv = ng9.A0H;
                            C24750yX.A0G(contactEntryModel, iA04);
                            strA00 = AbstractC48726NNo.A00(ng9);
                            c03rA17 = C18N.A17(ng9.A00.getString(R.string._name_removed__res_0x7f1401df), new C22368AkU(iA04, ng9, btp, cardDetailsA00, contactEntryModel));
                            l73 = new L73(42, btp, ng9);
                            i = 43;
                            C41875Jqv.A01(ng9, c41875Jqv, strA00, c03rA17, l73, new L73(i, btp, ng9), null);
                            return btn;
                        }
                        NNj.A04(ng9, btp, num2);
                        return btn;
                    }
                    z = false;
                    enumC99524kr = EnumC99524kr.A06;
                    boolean zA012 = AbstractC48420N4i.A01(enumC99524kr, ng9);
                    C48213Mw2 c48213Mw292 = ng9.A07;
                    if (1 - (c48213Mw292.A05.A04 == MHL.A03 ? C0RG.A0C : C0RG.A01).intValue() == 0) {
                    }
                    Integer num22 = C0RG.A01;
                    N4O.A01(enumC99524kr, ng9, num22, str13);
                    NMU.A02(c48213Mw292, !z ? contactEntryModel.A00 : null, enumC99524kr);
                    if (z) {
                    }
                } else {
                    num = C0RG.A06;
                }
            }
        }
        btn = new BTN(1, (Object) num, false);
        if (!btn.A01) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:187:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x02d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(ContactEntryModel contactEntryModel, NG9 ng9, BTP btp) {
        Integer num;
        String str;
        boolean z;
        Integer num2;
        boolean z2;
        Integer num3;
        BTN btn;
        MYN mynA01;
        Integer num4;
        Context context;
        int i;
        Object next;
        ContactValuesModel contactValuesModelA00 = AbstractC100254m8.A00(contactEntryModel.A00);
        if (AbstractC100254m8.A09(contactValuesModelA00)) {
            num = C0RG.A0I;
        } else {
            ContactEntryModel contactEntryModel2 = new ContactEntryModel(contactValuesModelA00, null, EnumC99904lX.A03, null, null, null, null, null, null);
            C48213Mw2 c48213Mw2 = ng9.A07;
            C46114Lqg c46114Lqg = c48213Mw2.A0O;
            InterfaceC50550OYb interfaceC50550OYb = ng9.A0L;
            if (interfaceC50550OYb == null || (str = ((LLK) interfaceC50550OYb).A0l) == null) {
                str = "";
            }
            c46114Lqg.A01 = str;
            String strA03 = NQ1.A03(str);
            Map map = c48213Mw2.A08.A04;
            if (!map.containsKey(strA03)) {
                boolean z3 = NNm.A03(c48213Mw2, new BTK(EnumC99524kr.A03, C0RG.A00, C0RG.A01));
                boolean z4 = map.containsKey(strA03) && C18O.A1Y(map.get(strA03), true);
                Integer num5 = (Integer) btp.A00;
                C24750yX.A0G(num5, 1);
                C48213Mw2 c48213Mw22 = ng9.A07;
                String str2 = c48213Mw22.A08.A01;
                ContactEntryModel contactEntryModelA00 = null;
                if (str2 != null) {
                    Iterator itA10 = AbstractC22353AkE.A10(c48213Mw22.A0K.A01);
                    while (true) {
                        if (itA10.hasNext()) {
                            next = itA10.next();
                            if (C24750yX.areEqual(((ContactEntryModel) next).A04, str2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ContactEntryModel contactEntryModel3 = (ContactEntryModel) next;
                    if (contactEntryModel3 != null) {
                        contactEntryModelA00 = NHH.A00(contactEntryModel3, ng9, num5);
                    }
                }
                C99424kh c99424kh = ng9.A0D;
                if (AbstractC47061Mbf.A00(c48213Mw2, c99424kh)) {
                    C48213Mw2 c48213Mw23 = ng9.A07;
                    String str3 = c48213Mw23.A08.A01;
                    if (str3 != null) {
                        List<ContactEntryModel> list = (List) c48213Mw23.A0K.A01;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            for (ContactEntryModel contactEntryModel4 : list) {
                                if (C24750yX.areEqual(contactEntryModel4.A04, str3) && contactEntryModel4.A02 == EnumC99904lX.A02) {
                                    num2 = C0RG.A0J;
                                    break;
                                }
                            }
                            if (z3) {
                                z = false;
                                boolean z5 = !z4 && (contactEntryModelA00 == null || (AbstractC100254m8.A0A(contactEntryModelA00.A00, contactEntryModel2.A00) ^ true));
                                if (!z || z5) {
                                    num2 = C0RG.A0D;
                                } else if (!z3) {
                                    boolean z6 = AbstractC48725NNn.A04(contactEntryModel2, ng9);
                                    if (!z4 || contactEntryModelA00 == null) {
                                        z2 = false;
                                        num2 = (!z6 || z2) ? C0RG.A0B : C0RG.A0E;
                                    } else {
                                        z2 = true;
                                        if (!AbstractC100254m8.A0A(contactEntryModelA00.A00, contactEntryModel2.A00)) {
                                        }
                                        if (z6) {
                                        }
                                    }
                                }
                            } else {
                                if (((List) c48213Mw2.A0K.A01).isEmpty()) {
                                    C24750yX.A0G(c99424kh, 0);
                                    if (!c48213Mw2.A03.A07) {
                                        if (!AbstractC48726NNo.A02(c48213Mw2, c99424kh, true)) {
                                            C22571Anq c22571Anq = c48213Mw2.A0G;
                                            Map map2 = (Map) c22571Anq.A00;
                                            EnumC99524kr enumC99524kr = EnumC99524kr.A06;
                                            if (map2.containsKey(enumC99524kr)) {
                                                BTS btsA0Z = AbstractC44812L6r.A0Z(c22571Anq, enumC99524kr);
                                                if ((btsA0Z != null ? btsA0Z.A01 : null) == C0RG.A01) {
                                                }
                                                btn = new BTN(1, (Object) num3, false);
                                                if (btn.A01) {
                                                }
                                                AbstractC48422N4k.A01(ng9, mynA01);
                                                return;
                                            }
                                            if (AbstractC48420N4i.A00(contactEntryModel2)) {
                                            }
                                        }
                                        num3 = C0RG.A01;
                                        btn = new BTN(1, (Object) num3, false);
                                        if (btn.A01) {
                                        }
                                        AbstractC48422N4k.A01(ng9, mynA01);
                                        return;
                                    }
                                    if (AbstractC48420N4i.A00(contactEntryModel2)) {
                                        num3 = C0RG.A0A;
                                        btn = new BTN(1, (Object) num3, false);
                                        if (btn.A01) {
                                        }
                                        AbstractC48422N4k.A01(ng9, mynA01);
                                        return;
                                    }
                                    btn = new BTN((Integer) null, (DefaultConstructorMarker) null, 2, 1, true);
                                    if (btn.A01) {
                                        EnumC46581MGk enumC46581MGk = (EnumC46581MGk) btp.A01;
                                        Integer num6 = C0RG.A01;
                                        BTN btnA00 = A00(contactEntryModel2, ng9, new BTP(enumC46581MGk, num6, btp.A02));
                                        Integer num7 = C0RG.A00;
                                        if (btnA00.A01(num7) == num6) {
                                            return;
                                        }
                                        if (!btnA00.A01 && btnA00.A01(num7) != C0RG.A07) {
                                            N4S.A01(contactEntryModel2, ng9, btp);
                                            return;
                                        }
                                        C48243Mxl c48243Mxl = ng9.A06;
                                        C48389N2c c48389N2cA00 = C48243Mxl.A00(c48243Mxl, "PROMPTED_SAVE");
                                        c48389N2cA00.A06 = c48213Mw2.A02.A07;
                                        c48389N2cA00.A0K = NMV.A01(ng9);
                                        c48243Mxl.A01(c48389N2cA00);
                                        mynA01 = c48389N2cA00.A01();
                                    } else {
                                        Integer num8 = (Integer) btn.A00;
                                        if (num8 == null) {
                                            num8 = C0RG.A00;
                                        }
                                        num = C0RG.A01;
                                        if (num8 != num) {
                                            NNj.A04(ng9, btp, num8);
                                        }
                                        int iIntValue = num8.intValue();
                                        if (iIntValue == 20) {
                                            num4 = C0RG.A0C;
                                        } else if (iIntValue == 21) {
                                            num4 = C0RG.A0N;
                                        } else {
                                            if (iIntValue != 1) {
                                                return;
                                            }
                                            EnumC99524kr enumC99524kr2 = EnumC99524kr.A03;
                                            N4O.A01(enumC99524kr2, ng9, num, "SHOW_SAVE_DIALOG");
                                            BTN btnA002 = A00(contactEntryModel2, ng9, new BTP((EnumC46581MGk) btp.A01, num, btp.A02));
                                            Integer num9 = C0RG.A00;
                                            if (btnA002.A01(num9) == num || btnA002.A01 || btnA002.A01(num9) == C0RG.A07) {
                                                return;
                                            }
                                            NMU.A02(ng9.A07, contactEntryModel2.A00, enumC99524kr2);
                                            if (AbstractC48420N4i.A01(enumC99524kr2, ng9)) {
                                                NNj.A04(ng9, btp, C0RG.A0u);
                                                C41875Jqv c41875Jqv = ng9.A0H;
                                                String strA0v = C18N.A0v(ng9.A0D.A00, 36874677961687464L);
                                                C24750yX.A0F(strA0v);
                                                if (C24750yX.areEqual(strA0v, "with_meta_pay")) {
                                                    context = ng9.A00;
                                                    i = R.string._name_removed__res_0x7f1401dc;
                                                } else {
                                                    C24750yX.areEqual(strA0v, "simple");
                                                    context = ng9.A00;
                                                    i = R.string._name_removed__res_0x7f1401db;
                                                }
                                                C41875Jqv.A01(ng9, c41875Jqv, C18N.A0t(context, i), C18N.A17(ng9.A00.getString(R.string._name_removed__res_0x7f1401df), new L8D(8, ng9, contactEntryModel2, btp)), new L73(40, btp, ng9), new L73(41, btp, ng9), null);
                                                return;
                                            }
                                        }
                                        C24750yX.A0G(num4, 2);
                                        if (NMV.A01(ng9)) {
                                            return;
                                        }
                                        C48243Mxl c48243Mxl2 = ng9.A06;
                                        Integer num10 = C0RG.A0C;
                                        C48389N2c c48389N2cA002 = C48243Mxl.A00(c48243Mxl2, num4 == num10 ? "PROMPTED_UPDATE" : "PROMPTED_OVERWRITE");
                                        c48243Mxl2.A01(c48389N2cA002);
                                        BTN btnA003 = A00(contactEntryModel2, ng9, new BTP((EnumC46581MGk) btp.A01, num, btp.A02));
                                        Integer num11 = C0RG.A00;
                                        if (btnA003.A01(num11) == num) {
                                            return;
                                        }
                                        if (!btnA003.A01 && btnA003.A01(num11) != C0RG.A07) {
                                            C48009Ms0 c48009Ms0 = ng9.A07.A07;
                                            c48009Ms0.A02 = true;
                                            if (num4 == num10) {
                                                c48009Ms0.A01 = num11;
                                            } else if (num4 == C0RG.A0N) {
                                                num11 = num;
                                                c48009Ms0.A01 = num11;
                                            }
                                            new LWU(1, new C49111Ngh(ng9, 1), EnumC46598MHg.A06, ng9.A0C, contactEntryModel2).A01(new Void[0]);
                                            return;
                                        }
                                        mynA01 = c48389N2cA002.A01();
                                    }
                                    AbstractC48422N4k.A01(ng9, mynA01);
                                    return;
                                }
                                z = true;
                                if (AbstractC48725NNn.A04(contactEntryModel2, ng9)) {
                                }
                                if (z4) {
                                    if (z) {
                                        num2 = C0RG.A0D;
                                    }
                                }
                            }
                        } else if (z3) {
                        }
                    }
                } else {
                    num2 = C0RG.A15;
                }
                btn = new BTN(1, (Object) num2, false);
                if (btn.A01) {
                }
                AbstractC48422N4k.A01(ng9, mynA01);
                return;
            }
        }
        NNj.A04(ng9, btp, num);
    }
}
