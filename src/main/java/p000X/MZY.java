package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes9.dex */
public final class MZY {
    public View A00;
    public NG9 A01;
    public C45519LfH A02;
    public LithoView A03;
    public boolean A04;

    public void A00() {
        LithoView lithoView;
        LithoView lithoView2 = this.A03;
        if (lithoView2 == null || lithoView2.getVisibility() == 8 || (lithoView = this.A03) == null) {
            return;
        }
        lithoView.setVisibility(8);
    }

    public void A01() {
        NG9 ng9;
        Integer num;
        C48213Mw2 c48213Mw2;
        C46102LqD c46102LqD;
        Map mapA0E;
        if (this.A02 == null) {
            ng9 = this.A01;
            num = C0RG.A05;
        } else {
            LithoView lithoViewA0R = this.A03;
            if (lithoViewA0R == null) {
                lithoViewA0R = AbstractC22352AkD.A0R(this.A00, R.id._name_removed__res_0x7f0b09fe);
                this.A03 = lithoViewA0R;
            }
            if (this.A04) {
                if (lithoViewA0R != null && lithoViewA0R.getVisibility() == 0) {
                    NG9 ng92 = this.A01;
                    C46102LqD c46102LqD2 = ng92.A07.A0A;
                    if (c46102LqD2.A05 == C0RG.A01) {
                        AbstractC48723NNk.A03(ng92, c46102LqD2.A01, C0RG.A02, null);
                    }
                }
                if (this.A03 == null || this.A02 == null) {
                    ng9 = this.A01;
                    num = C0RG.A05;
                    c48213Mw2 = ng9.A07;
                } else {
                    A02();
                    ng9 = this.A01;
                    c48213Mw2 = ng9.A07;
                    C24750yX.A0G(c48213Mw2, 0);
                    if (!NQJ.A0J(c48213Mw2.A04.A04)) {
                        num = C0RG.A0I;
                    } else {
                        if (this.A04) {
                            LithoView lithoView = this.A03;
                            if (lithoView == null || lithoView.getVisibility() != 0) {
                                Integer num2 = c48213Mw2.A0A.A05;
                                Integer num3 = C0RG.A01;
                                if (num2 == num3) {
                                    LithoView lithoView2 = this.A03;
                                    if (lithoView2 != null) {
                                        lithoView2.setVisibility(0);
                                    }
                                    NG9 ng93 = this.A01;
                                    C48213Mw2 c48213Mw22 = ng93.A07;
                                    Integer num4 = C0RG.A00;
                                    EnumC99524kr enumC99524kr = EnumC99524kr.A06;
                                    N4d.A01(c48213Mw22, new BTK(enumC99524kr, num4, num3), num3);
                                    C0NX c0nx = ng93.A0N;
                                    C99424kh c99424kh = ng93.A0D;
                                    BTK btk = new BTK(enumC99524kr, num4, num3);
                                    C46102LqD c46102LqD3 = c48213Mw22.A0A;
                                    NHD.A00(c48213Mw22, c99424kh, btk, c46102LqD3.A01, c0nx, "onPromptAutofillPaymentSoftKeyboard");
                                    AbstractC48723NNk.A00(ng93, new BTK(enumC99524kr, num4, num3), c46102LqD3.A01, null, true);
                                    if (AbstractC44811L6q.A1W(ng93.A0D, AbstractC99644l3.A0G)) {
                                        C194979Hm c194979Hm = ng93.A07.A05.A05;
                                        mapA0E = AbstractC93754aD.A0y("payment_autofill_pux_personalization_flag", String.valueOf(c194979Hm.A01), C18N.A17("is_payment_autofill_pux_personalization_flag_available", String.valueOf(c194979Hm.A00)));
                                    } else {
                                        mapA0E = C05A.A0E();
                                    }
                                    NMR.A00(new C46101LqC(null, null, null, null, null, null, null, null, null, enumC99524kr.value, C05A.A05(NEQ.A00.A00(ng93, null), mapA0E), !ng93.A07.A05.A06), ng93, "PROMPTED_AUTOFILL");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        num = C0RG.A07;
                    }
                }
                c46102LqD = c48213Mw2.A0A;
                AbstractC48723NNk.A03(ng9, c46102LqD.A01, num, null);
            }
            ng9 = this.A01;
            num = C0RG.A07;
        }
        c46102LqD = ng9.A07.A0A;
        AbstractC48723NNk.A03(ng9, c46102LqD.A01, num, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A02() {
        Object objA0D;
        String string;
        boolean z;
        if (this.A03 != null) {
            NG9 ng9 = this.A01;
            C24750yX.A0G(ng9, 0);
            List listA06 = NQC.A06(ng9.A07, ng9.A0D);
            ArrayList<CardDetails> arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA06) {
                CardDetails cardDetails = (CardDetails) obj;
                C46102LqD c46102LqD = ng9.A07.A0A;
                if (c46102LqD.A0B) {
                    z = AbstractC44813L6s.A1D(ng9.A0D);
                }
                boolean zAreEqual = C24750yX.areEqual(cardDetails.A0B, c46102LqD.A06);
                if (!z || !zAreEqual) {
                    arrayListA0t.add(obj);
                }
            }
            Context context = ng9.A00;
            C24750yX.A0G(context, 0);
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            for (CardDetails cardDetails2 : arrayListA0t) {
                Address address = cardDetails2.A00;
                if (address == null) {
                    objA0D = C05A.A0E();
                } else {
                    String str = address.A00;
                    if (str == null) {
                        str = "";
                    }
                    C03R c03rA17 = C18N.A17("care_of", str);
                    String str2 = address.A01;
                    if (str2 == null) {
                        str2 = "";
                    }
                    C03R c03rA172 = C18N.A17(ServerW3CShippingAddressConstants.CITY, str2);
                    String str3 = address.A04;
                    if (str3 == null) {
                        str3 = "";
                    }
                    C03R c03rA173 = C18N.A17("state", str3);
                    String str4 = address.A02;
                    if (str4 == null) {
                        str4 = "";
                    }
                    C03R c03rA174 = C18N.A17("country", str4);
                    String str5 = address.A05;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C03R c03rA175 = C18N.A17("street1", str5);
                    String str6 = address.A06;
                    if (str6 == null) {
                        str6 = "";
                    }
                    C03R c03rA176 = C18N.A17("street2", str6);
                    String str7 = address.A07;
                    if (str7 == null) {
                        str7 = "";
                    }
                    C03R c03rA177 = C18N.A17(ServerW3CShippingAddressConstants.POSTAL_CODE, str7);
                    String str8 = address.A03;
                    objA0D = C05A.A0D(c03rA17, c03rA172, c03rA173, c03rA174, c03rA175, c03rA176, c03rA177, C18N.A17("id", str8 != null ? str8 : ""));
                }
                boolean zA1a = AbstractC22358AkJ.A1a(cardDetails2.A03);
                Boolean bool = cardDetails2.A02;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
                C03R c03rA178 = C18N.A17("billing_address", objA0D);
                String str9 = cardDetails2.A0B;
                String str10 = "";
                if (str9 == null) {
                    str9 = "";
                }
                C03R c03rA179 = C18N.A17("credential_id", str9);
                C03R c03rA1710 = C18N.A17("card_association_name", NEL.A00(cardDetails2.A07).humanReadableName);
                Integer num = cardDetails2.A04;
                C03R c03rA1711 = C18N.A17("expiry_month", num == null ? "" : C18N.A0x(AbstractC47065Mbj.A00(), "%02d", AbstractC44811L6q.A1a(num, 1)));
                Integer num2 = cardDetails2.A05;
                if (num2 == null || (string = num2.toString()) == null) {
                    string = "";
                }
                C03R c03rA1712 = C18N.A17("expiry_year", string);
                String str11 = cardDetails2.A0D;
                if (str11 == null) {
                    str11 = "";
                }
                C03R c03rA1713 = C18N.A17("last_four_digits", str11);
                String str12 = cardDetails2.A09;
                if (str12 == null) {
                    str12 = "";
                }
                C03R c03rA1714 = C18N.A17("card_image_url", str12);
                String str13 = cardDetails2.A0C;
                if (str13 == null) {
                    str13 = "";
                }
                C03R c03rA1715 = C18N.A17("csc", str13);
                String str14 = cardDetails2.A0A;
                if (str14 != null) {
                    str10 = str14;
                }
                Map mapA0D = C05A.A0D(c03rA178, c03rA179, c03rA1710, c03rA1711, c03rA1712, c03rA1713, c03rA1714, c03rA1715, C18N.A17("card_number", str10), AbstractC22357AkI.A13("is_default", zA1a), C18N.A17("is_expired", AbstractC22353AkE.A0q(NQ7.A09(cardDetails2))), AbstractC22357AkI.A13("is_device_bound", zBooleanValue));
                C24750yX.A0K(mapA0D, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, java.lang.Object>");
                arrayListA1R.add(mapA0D);
            }
            Map mapA0z = AbstractC165637oT.A0z("on_accept_payment_autofill", new C36871Heg(new L9C(this, 39)), C18N.A17("cards", arrayListA1R), C18N.A17("iab_session_id", ng9.A07.A03.A03));
            LithoView lithoView = this.A03;
            if (lithoView == null) {
                throw AnonymousClass001.A0O();
            }
            C41681s6 c41681s6 = lithoView.A0A;
            C24750yX.A0C(c41681s6);
            C38381IJe c38381IJeA05 = C38654ITv.A05(new C44101wk(c41681s6));
            C45519LfH c45519LfH = this.A02;
            c38381IJeA05.A2P(c45519LfH != null ? (C36798HdS) AbstractC165607oQ.A0H(c45519LfH, C36798HdS.class, -2001937414, 1015453512) : null);
            c38381IJeA05.A00.A03 = mapA0z;
            c38381IJeA05.A2Q("AutofillSoftKeyboardController");
            c38381IJeA05.A29("AutofillSoftKeyboardController");
            C0A1 c0a1A00 = AbstractC09630Lu.A00(this.A00);
            if (c0a1A00 != null && AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A0K)) {
                c38381IJeA05.A20(AnonymousClass277.BOTTOM, AbstractC47064Mbi.A00(context, c0a1A00));
            }
            C38654ITv c38654ITvA2N = c38381IJeA05.A2N();
            C24750yX.A0C(c38654ITvA2N);
            LithoView lithoView2 = this.A03;
            if (lithoView2 != null) {
                lithoView2.A11(c38654ITvA2N);
            }
        }
    }
}
