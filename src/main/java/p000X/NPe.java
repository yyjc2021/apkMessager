package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.fbpay.w3c.Address;
import com.fbpay.w3c.CardDetails;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class NPe {
    public static final EnumC99524kr A00(NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        C48213Mw2 c48213Mw2 = ng9.A07;
        C24750yX.A0G(c48213Mw2, 0);
        if (AbstractC44814L6t.A1V(NQJ.A08(c48213Mw2), NMz.A03) && c48213Mw2.A05.A04 == MHL.A03) {
            C99424kh c99424kh = ng9.A0D;
            if (AbstractC44811L6q.A1V(c99424kh) && AbstractC44810L6p.A1T(c99424kh, AbstractC99644l3.A07)) {
                return EnumC99524kr.A06;
            }
        }
        return EnumC99524kr.A03;
    }

    public static final String A01(NG9 ng9) {
        Integer num;
        ContactValuesModel contactValuesModel;
        ContactValuesModel contactValuesModelA01 = AbstractC48421N4j.A01(ng9);
        if (contactValuesModelA01 == null || !A06(AbstractC44812L6r.A0L(contactValuesModelA01), ng9)) {
            num = C0RG.A01;
            ContactEntryModel contactEntryModelA01 = NHH.A01(ng9, num);
            if (contactEntryModelA01 == null || (contactValuesModel = contactEntryModelA01.A00) == null || !A06(AbstractC44812L6r.A0L(contactValuesModel), ng9)) {
                ContactEntryModel contactEntryModel = (ContactEntryModel) AbstractC12100Xa.A0V((List) ng9.A07.A0K.A01);
                if (contactEntryModel == null || !A06(contactEntryModel, ng9)) {
                    return null;
                }
            } else {
                num = C0RG.A0C;
            }
        } else {
            num = C0RG.A00;
        }
        switch (num.intValue()) {
            case 0:
                return "payment_billing";
            case 1:
                return "contact_supplement";
            default:
                return "shipping_form_supplement";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(CardDetails cardDetails) {
        Integer num;
        Address address;
        if (cardDetails == null || (address = cardDetails.A00) == null) {
            num = C0RG.A0C;
        } else {
            String str = address.A05;
            if (str == null || str.length() == 0) {
                String str2 = address.A07;
                if (str2 != null && str2.length() != 0) {
                    num = C0RG.A01;
                }
            } else {
                num = C0RG.A00;
            }
        }
        switch (num.intValue()) {
            case 0:
                return "full";
            case 1:
                return ServerW3CShippingAddressConstants.POSTAL_CODE;
            default:
                return "none";
        }
    }

    public static final List A03(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        C24750yX.A0I(c99424kh, c48213Mw2);
        List listA05 = NQC.A05(c48213Mw2, c99424kh);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA05);
        Iterator it = listA05.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(AbstractC44812L6r.A0L(AbstractC100254m8.A02(((CardDetails) it.next()).A00)));
        }
        return arrayListA1R;
    }

    public static final Map A04(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        ContactValuesModel contactValuesModel;
        C24750yX.A0I(c99424kh, c48213Mw2);
        List<CardDetails> listA05 = NQC.A05(c48213Mw2, c99424kh);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (CardDetails cardDetails : listA05) {
            String str = cardDetails.A0B;
            if (str != null) {
                AbstractC22356AkH.A1V(str, A02(cardDetails), arrayListA0t);
            }
        }
        C03R c03rA17 = C18N.A17("autofill_billing_info", C24750yX.A03(new JSONObject(C05A.A08(arrayListA0t))));
        ContactEntryModel contactEntryModel = (ContactEntryModel) AbstractC12100Xa.A0V((List) c48213Mw2.A0K.A01);
        List<CardDetails> listA052 = NQC.A05(c48213Mw2, c99424kh);
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (CardDetails cardDetails2 : listA052) {
            String str2 = cardDetails2.A0B;
            if (str2 != null) {
                Address address = cardDetails2.A00;
                String str3 = null;
                String str4 = address != null ? address.A07 : null;
                if (contactEntryModel != null && (contactValuesModel = contactEntryModel.A00) != null) {
                    str3 = contactValuesModel.A0D;
                }
                AbstractC22356AkH.A1V(str2, String.valueOf(!C24750yX.areEqual(str4, str3)), arrayListA0t2);
            }
        }
        return AbstractC93754aD.A0y("billing_different_from_contact", C24750yX.A03(new JSONObject(C05A.A08(arrayListA0t2))), c03rA17);
    }

    public static final Map A05(C48213Mw2 c48213Mw2, C99424kh c99424kh, String str) {
        Object next;
        C24750yX.A0I(c99424kh, c48213Mw2);
        if (str == null) {
            return C05A.A0E();
        }
        Iterator it = NQC.A05(c48213Mw2, c99424kh).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (C24750yX.areEqual(((CardDetails) next).A0B, str)) {
                break;
            }
        }
        return C18O.A0x("credential_id", C24750yX.A03(new JSONObject(C18O.A0x(str, A02((CardDetails) next)))));
    }

    public static final boolean A06(ContactEntryModel contactEntryModel, NG9 ng9) {
        C24750yX.A0G(ng9, 0);
        if (!AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A09)) {
            return C100314mH.A07(contactEntryModel);
        }
        String str = contactEntryModel.A00.A0D;
        return (str == null || str.length() == 0) ? false : true;
    }

    public static final boolean A07(NG9 ng9, CardDetails cardDetails) {
        Address address;
        String str;
        boolean zA0Q = C24750yX.A0Q(0, ng9, cardDetails);
        if (!AbstractC44810L6p.A1T(ng9.A0D, AbstractC99644l3.A09) || (address = cardDetails.A00) == null || (str = address.A07) == null || str.length() == 0) {
            return false;
        }
        return zA0Q;
    }

    public static final boolean A08(Address address, Address address2) {
        if (address2 == null) {
            return false;
        }
        String str = address2.A00;
        if (str != null && !AbstractC18130li.A0Q(str)) {
            if (!C24750yX.areEqual(address != null ? address.A00 : null, address2.A00)) {
                return true;
            }
        }
        String str2 = address2.A05;
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            if (!C24750yX.areEqual(address != null ? address.A05 : null, address2.A05)) {
                return true;
            }
        }
        String str3 = address2.A01;
        if (str3 != null && !AbstractC18130li.A0Q(str3)) {
            if (!C24750yX.areEqual(address != null ? address.A01 : null, address2.A01)) {
                return true;
            }
        }
        String str4 = address2.A04;
        if (str4 != null && !AbstractC18130li.A0Q(str4)) {
            if (!C24750yX.areEqual(address != null ? address.A04 : null, address2.A04)) {
                return true;
            }
        }
        String str5 = address2.A07;
        if (str5 == null || AbstractC18130li.A0Q(str5)) {
            return false;
        }
        return !C24750yX.areEqual(address != null ? address.A07 : null, address2.A07);
    }
}
