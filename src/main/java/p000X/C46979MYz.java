package p000X;

import android.view.View;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.MYz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46979MYz {
    public View A00;
    public NG9 A01;
    public NG9 A02;
    public C45521LfJ A03;
    public LithoView A04;
    public boolean A05;

    public void A00() {
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            lithoView.setVisibility(8);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [X.0kr] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(List list) {
        String str;
        Integer num;
        String str2;
        NG9 ng9;
        Integer num2;
        Object objA1R;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        ContactValuesModel contactValuesModel;
        ContactValuesModel contactValuesModel2;
        ContactValuesModel contactValuesModel3;
        ContactValuesModel contactValuesModel4;
        ContactValuesModel contactValuesModel5;
        ContactValuesModel contactValuesModel6;
        ContactValuesModel contactValuesModel7;
        ContactValuesModel contactValuesModel8;
        ContactValuesModel contactValuesModel9;
        ContactValuesModel contactValuesModel10;
        ContactValuesModel contactValuesModel11;
        ContactValuesModel contactValuesModel12;
        ContactValuesModel contactValuesModel13;
        ContactValuesModel contactValuesModel14;
        ContactValuesModel contactValuesModel15;
        ContactValuesModel contactValuesModel16;
        ContactValuesModel contactValuesModel17;
        ContactValuesModel contactValuesModel18;
        ContactValuesModel contactValuesModel19;
        ContactValuesModel contactValuesModel20;
        ContactValuesModel contactValuesModel21;
        String str24;
        String str25;
        Integer num3;
        LVK lvk;
        NG9 ng92 = this.A02;
        C48213Mw2 c48213Mw2 = ng92.A07;
        BTP btp = c48213Mw2.A08.A00;
        if (!this.A05) {
            if (!AbstractC44810L6p.A1T(ng92.A0D, AbstractC99644l3.A0O) && (lvk = ng92.A0M) != null) {
                M1G m1gA05 = lvk.A05();
                m1gA05.postDelayed(new OEY(m1gA05, ng92, 0, 200L), 200L);
            }
            AbstractC48723NNk.A03(ng92, btp, C0RG.A07, null);
            return;
        }
        if (list.isEmpty()) {
            AbstractC48723NNk.A03(ng92, btp, C0RG.A15, null);
        } else {
            C99424kh c99424kh = ng92.A0D;
            String strA02 = NQJ.A02(c48213Mw2, (Integer) btp.A00);
            if (strA02 == null) {
                strA02 = "";
            }
            C28471Ev c28471Ev = AbstractC99644l3.A06;
            InterfaceC90164Io interfaceC90164Io = c99424kh.A00;
            if (interfaceC90164Io.Ac6(c28471Ev)) {
                strA02 = NQJ.A04(strA02);
            }
            switch (strA02.hashCode()) {
                case -2099439185:
                    str = "postal-code";
                    if (strA02.equals(str)) {
                        num = C0RG.A0Y;
                        break;
                    } else {
                        num = C0RG.A01;
                        break;
                    }
                case -1835714652:
                    str = "address-line1";
                    if (strA02.equals(str)) {
                    }
                    break;
                case -1835714651:
                    str = "address-line2";
                    if (strA02.equals(str)) {
                    }
                    break;
                case -1835714650:
                    str = "address-line3";
                    if (strA02.equals(str)) {
                    }
                    break;
                case -1734292773:
                    str2 = "given-name";
                    if (strA02.equals(str2)) {
                        num = C0RG.A0N;
                        break;
                    }
                    break;
                case -1076033242:
                    str = "address-level1";
                    if (strA02.equals(str)) {
                    }
                    break;
                case -1076033241:
                    str = "address-level2";
                    if (strA02.equals(str)) {
                    }
                    break;
                case -1044725932:
                    str2 = "family-name";
                    if (strA02.equals(str2)) {
                    }
                    break;
                case 114715:
                    if (strA02.equals("tel")) {
                        num = C0RG.A0C;
                        break;
                    }
                    break;
                case 3373707:
                    str2 = "name";
                    if (strA02.equals(str2)) {
                    }
                    break;
                case 96619420:
                    if (strA02.equals("email")) {
                        num = C0RG.A00;
                        break;
                    }
                    break;
                case 957831062:
                    str = "country";
                    if (strA02.equals(str)) {
                    }
                    break;
                case 1132403754:
                    str = "street-address";
                    if (strA02.equals(str)) {
                    }
                    break;
            }
            List<ContactEntryModel> listA0p = AbstractC12100Xa.A0p(list, C18N.A08(interfaceC90164Io, 36593202986616096L));
            boolean zA1X = AbstractC165627oS.A1X(1, listA0p, num);
            if (this.A03 == null) {
                ng9 = this.A01;
                num2 = C0RG.A05;
                AbstractC48723NNk.A03(ng9, ng9.A07.A08.A00, num2, null);
            } else {
                LithoView lithoViewA0R = this.A04;
                if (lithoViewA0R == null) {
                    lithoViewA0R = AbstractC22352AkD.A0R(this.A00, R.id._name_removed__res_0x7f0b09fc);
                    this.A04 = lithoViewA0R;
                }
                if (lithoViewA0R == null) {
                    ng9 = this.A01;
                    num2 = C0RG.A06;
                } else if (this.A03 != null) {
                    if (!listA0p.isEmpty()) {
                        C03R c03rA17 = C18N.A17("on_accept_contact_autofill", new C36871Heg(new C43772Kku(24, this, listA0p)));
                        if (listA0p.isEmpty()) {
                            objA1R = C17700kr.A00;
                        } else {
                            objA1R = AnonymousClass177.A1R(listA0p);
                            for (ContactEntryModel contactEntryModel : listA0p) {
                                String str26 = null;
                                if (contactEntryModel != null && (contactValuesModel21 = contactEntryModel.A00) != null) {
                                    str26 = contactValuesModel21.A02;
                                }
                                String str27 = "";
                                if (str26 == null) {
                                    str26 = "";
                                }
                                C03R c03rA172 = C18N.A17("name", str26);
                                if (contactEntryModel == null || (contactValuesModel20 = contactEntryModel.A00) == null || (str3 = contactValuesModel20.A00) == null) {
                                    str3 = "";
                                }
                                C03R c03rA173 = C18N.A17("family_name", str3);
                                if (contactEntryModel == null || (contactValuesModel19 = contactEntryModel.A00) == null || (str4 = contactValuesModel19.A01) == null) {
                                    str4 = "";
                                }
                                C03R c03rA174 = C18N.A17("given_name", str4);
                                if (contactEntryModel == null || (contactValuesModel18 = contactEntryModel.A00) == null || (str5 = contactValuesModel18.A0F) == null) {
                                    str5 = "";
                                }
                                C03R c03rA175 = C18N.A17("tel", str5);
                                if (contactEntryModel == null || (contactValuesModel17 = contactEntryModel.A00) == null || (str6 = contactValuesModel17.A0H) == null) {
                                    str6 = "";
                                }
                                C03R c03rA176 = C18N.A17("tel_country_code", str6);
                                if (contactEntryModel == null || (contactValuesModel16 = contactEntryModel.A00) == null || (str7 = contactValuesModel16.A0L) == null) {
                                    str7 = "";
                                }
                                C03R c03rA177 = C18N.A17("tel_national", str7);
                                if (contactEntryModel == null || (contactValuesModel15 = contactEntryModel.A00) == null || (str8 = contactValuesModel15.A0G) == null) {
                                    str8 = "";
                                }
                                C03R c03rA178 = C18N.A17("tel_area_code", str8);
                                if (contactEntryModel == null || (contactValuesModel14 = contactEntryModel.A00) == null || (str9 = contactValuesModel14.A0I) == null) {
                                    str9 = "";
                                }
                                C03R c03rA179 = C18N.A17("tel_local", str9);
                                if (contactEntryModel == null || (contactValuesModel13 = contactEntryModel.A00) == null || (str10 = contactValuesModel13.A0J) == null) {
                                    str10 = "";
                                }
                                C03R c03rA1710 = C18N.A17("tel_local_prefix", str10);
                                if (contactEntryModel == null || (contactValuesModel12 = contactEntryModel.A00) == null || (str11 = contactValuesModel12.A0K) == null) {
                                    str11 = "";
                                }
                                C03R c03rA1711 = C18N.A17("tel_local_suffix", str11);
                                if (contactEntryModel == null || (contactValuesModel11 = contactEntryModel.A00) == null || (str12 = contactValuesModel11.A0D) == null) {
                                    str12 = "";
                                }
                                C03R c03rA1712 = C18N.A17("postal_code", str12);
                                if (contactEntryModel == null || (contactValuesModel10 = contactEntryModel.A00) == null || (str13 = contactValuesModel10.A0A) == null) {
                                    str13 = "";
                                }
                                C03R c03rA1713 = C18N.A17("country", str13);
                                if (contactEntryModel == null || (contactValuesModel9 = contactEntryModel.A00) == null || (str14 = contactValuesModel9.A0E) == null) {
                                    str14 = "";
                                }
                                C03R c03rA1714 = C18N.A17("street_address", str14);
                                if (contactEntryModel == null || (contactValuesModel8 = contactEntryModel.A00) == null || (str15 = contactValuesModel8.A07) == null) {
                                    str15 = "";
                                }
                                C03R c03rA1715 = C18N.A17("address_line1", str15);
                                if (contactEntryModel == null || (contactValuesModel7 = contactEntryModel.A00) == null || (str16 = contactValuesModel7.A08) == null) {
                                    str16 = "";
                                }
                                C03R c03rA1716 = C18N.A17("address_line2", str16);
                                if (contactEntryModel == null || (contactValuesModel6 = contactEntryModel.A00) == null || (str17 = contactValuesModel6.A09) == null) {
                                    str17 = "";
                                }
                                C03R c03rA1717 = C18N.A17("address_line3", str17);
                                if (contactEntryModel == null || (contactValuesModel5 = contactEntryModel.A00) == null || (str18 = contactValuesModel5.A03) == null) {
                                    str18 = "";
                                }
                                C03R c03rA1718 = C18N.A17("address_level1", str18);
                                if (contactEntryModel == null || (contactValuesModel4 = contactEntryModel.A00) == null || (str19 = contactValuesModel4.A04) == null) {
                                    str19 = "";
                                }
                                C03R c03rA1719 = C18N.A17("address_level2", str19);
                                if (contactEntryModel == null || (contactValuesModel3 = contactEntryModel.A00) == null || (str20 = contactValuesModel3.A05) == null) {
                                    str20 = "";
                                }
                                C03R c03rA1720 = C18N.A17("address_level3", str20);
                                if (contactEntryModel == null || (contactValuesModel2 = contactEntryModel.A00) == null || (str21 = contactValuesModel2.A06) == null) {
                                    str21 = "";
                                }
                                C03R c03rA1721 = C18N.A17("address_level4", str21);
                                if (contactEntryModel == null || (contactValuesModel = contactEntryModel.A00) == null || (str22 = contactValuesModel.A0C) == null) {
                                    str22 = "";
                                }
                                C03R c03rA1722 = C18N.A17("email", str22);
                                if (contactEntryModel != null && (str23 = contactEntryModel.A04) != null) {
                                    str27 = str23;
                                }
                                objA1R.add(C05A.A0D(c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, c03rA178, c03rA179, c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, c03rA1715, c03rA1716, c03rA1717, c03rA1718, c03rA1719, c03rA1720, c03rA1721, c03rA1722, C18N.A17("ent_id", str27)));
                            }
                        }
                        C03R c03rA1723 = C18N.A17("contact_data", objA1R);
                        NG9 ng93 = this.A01;
                        C48213Mw2 c48213Mw22 = ng93.A07;
                        C03R c03rA1724 = C18N.A17("iab_session_id", c48213Mw22.A03.A03);
                        int iIntValue = num.intValue();
                        switch (iIntValue) {
                            case 0:
                                str24 = "email";
                                break;
                            case 1:
                                str24 = "address";
                                break;
                            case 2:
                                str24 = "tel";
                                break;
                            case 3:
                                str24 = "name";
                                break;
                            default:
                                str24 = "";
                                break;
                        }
                        Map mapA10 = AbstractC165637oT.A10("form_field_requested", str24, c03rA17, c03rA1723, c03rA1724);
                        LithoView lithoView = this.A04;
                        if (lithoView == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C41681s6 c41681s6 = lithoView.A0A;
                        C24750yX.A0C(c41681s6);
                        C38381IJe c38381IJeA05 = C38654ITv.A05(new C44101wk(c41681s6));
                        C45521LfJ c45521LfJ = this.A03;
                        c38381IJeA05.A2P(c45521LfJ != null ? (C36798HdS) AbstractC165607oQ.A0H(c45521LfJ, C36798HdS.class, -2001937414, 1015453512) : null);
                        c38381IJeA05.A00.A03 = mapA10;
                        switch (iIntValue) {
                            case 0:
                                str25 = "EMAIL_FORM_FIELD_REQUEST";
                                break;
                            case 1:
                                str25 = "ADDRESS_FORM_FIELD_REQUEST";
                                break;
                            case 2:
                                str25 = "TEL_FORM_FIELD_REQUEST";
                                break;
                            case 3:
                                str25 = "NAME_FORM_FIELD_REQUEST";
                                break;
                            default:
                                str25 = "EMPTY";
                                break;
                        }
                        c38381IJeA05.A29(AbstractC10760Rg.A0Z("AutofillContactSoftKeyboardController", str25));
                        c38381IJeA05.A2Q("AutofillContactSoftKeyboardController");
                        C0A1 c0a1A00 = AbstractC09630Lu.A00(this.A00);
                        if (c0a1A00 != null && AbstractC44810L6p.A1T(ng93.A0D, AbstractC99644l3.A0J)) {
                            c38381IJeA05.A20(AnonymousClass277.BOTTOM, AbstractC47064Mbi.A00(ng93.A00, c0a1A00));
                        }
                        C38654ITv c38654ITvA2N = c38381IJeA05.A2N();
                        C24750yX.A0C(c38654ITvA2N);
                        C99424kh c99424kh2 = ng93.A0D;
                        C46097Lq7 c46097Lq7 = c48213Mw22.A08;
                        boolean zA0E = NQJ.A0E(c48213Mw22, c99424kh2, (Integer) c46097Lq7.A00.A00);
                        LithoView lithoView2 = this.A04;
                        if (lithoView2 != null) {
                            lithoView2.A11(c38654ITvA2N);
                        }
                        LithoView lithoView3 = this.A04;
                        if (lithoView3 != null && lithoView3.getVisibility() == 0) {
                            num3 = C0RG.A02;
                        } else {
                            if (zA0E) {
                                LithoView lithoView4 = this.A04;
                                if (lithoView4 == null || lithoView4.getVisibility() != 0) {
                                    LithoView lithoView5 = this.A04;
                                    if (lithoView5 != null) {
                                        lithoView5.setVisibility(zA1X ? 1 : 0);
                                    }
                                    NG9 ng94 = this.A02;
                                    C24750yX.A0G(ng94, zA1X ? 1 : 0);
                                    C03R c03rA1725 = C18N.A17("num_contact_entries", String.valueOf(listA0p.size()));
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator it = listA0p.iterator();
                                    while (it.hasNext()) {
                                        String str28 = ((ContactEntryModel) it.next()).A04;
                                        if (str28 != null) {
                                            arrayListA0t.add(str28);
                                        }
                                    }
                                    Map mapA0y = AbstractC93754aD.A0y("available_entry", C18O.A0j(", ", arrayListA0t, null), c03rA1725);
                                    MHW mhw = MHW.A03;
                                    C48213Mw2 c48213Mw23 = ng94.A07;
                                    LinkedHashMap linkedHashMapA05 = C05A.A05(N4V.A01(c48213Mw23), mapA0y);
                                    String strA00 = AbstractC48725NNn.A00(c48213Mw23);
                                    EnumC99524kr enumC99524kr = EnumC99524kr.A03;
                                    C46101LqC c46101LqC = new C46101LqC(null, null, null, null, null, null, null, null, strA00, enumC99524kr.value, linkedHashMapA05, zA1X);
                                    Integer num4 = C0RG.A00;
                                    Integer num5 = C0RG.A01;
                                    NHE.A00(c46101LqC, mhw, ng94, new BTK(enumC99524kr, num4, num5), "PROMPTED_AUTOFILL");
                                    C48213Mw2 c48213Mw24 = ng94.A07;
                                    C46097Lq7 c46097Lq72 = c48213Mw24.A08;
                                    BTP btp2 = c46097Lq72.A00;
                                    C24750yX.A0G(btp2, 1);
                                    if ((!C24750yX.areEqual(NQJ.A0A(c48213Mw24, btp2), C18N.A13("email")) || !AbstractC48415N4c.A01(ng94.A0D)) && (!NQJ.A0G(c48213Mw24, (Integer) c46097Lq72.A00.A00) || !AbstractC44810L6p.A1T(ng94.A0D, AbstractC99644l3.A0O))) {
                                        N4d.A01(c48213Mw24, new BTK(enumC99524kr, num4, num5), num5);
                                    }
                                    NG9 ng95 = this.A02;
                                    NMP.A03(ng95, new BTK(NPe.A00(ng95), num4, num5), ng95.A07.A08.A00, null, true);
                                    return;
                                }
                                return;
                            }
                            num3 = C0RG.A0O;
                        }
                        AbstractC48723NNk.A03(ng93, c46097Lq7.A00, num3, null);
                        return;
                    }
                    ng9 = this.A01;
                    num2 = C0RG.A15;
                }
                AbstractC48723NNk.A03(ng9, ng9.A07.A08.A00, num2, null);
            }
        }
        A00();
    }
}
