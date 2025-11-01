package p000X;

import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class NCE {
    public final C9sI A00 = (C9sI) C272118f.A01(69223);

    /* JADX WARN: Removed duplicated region for block: B:95:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A00(NCE nce, List list) {
        boolean z;
        Phonenumber$PhoneNumber phonenumber$PhoneNumber;
        String str;
        if (list == null) {
            return null;
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C48190Mvc c48190Mvc = (C48190Mvc) it.next();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            List<C47683MmT> list2 = c48190Mvc.A08;
            if (list2 != null) {
                for (C47683MmT c47683MmT : list2) {
                    String str2 = c47683MmT.A00;
                    if (!AbstractC29281Ij.A0A(str2)) {
                        C02M.A05("parseSmsAddress", -1614712007);
                        try {
                            C9sI c9sI = nce.A00;
                            C24750yX.A0G(str2, 0);
                            InterfaceC12750aj interfaceC12750aj = c9sI.A01;
                            try {
                                c9sI.A00.parse(str2, (String) interfaceC12750aj.get());
                                z = true;
                            } catch (NumberParseException unused) {
                                z = false;
                            }
                            if (z) {
                                try {
                                    phonenumber$PhoneNumber = c9sI.A00.parse(str2, (String) interfaceC12750aj.get());
                                } catch (NumberParseException unused2) {
                                    phonenumber$PhoneNumber = null;
                                }
                                if (phonenumber$PhoneNumber != null) {
                                    PhoneNumberUtil phoneNumberUtil = c9sI.A00;
                                    if (phoneNumberUtil.isValidNumberForRegion(phonenumber$PhoneNumber, phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber))) {
                                        str = phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
                                        C24750yX.A0C(str);
                                    } else {
                                        str = str2;
                                    }
                                    if (!str.equals(str2)) {
                                        c47683MmT.A00 = str;
                                    }
                                }
                            }
                            C02M.A00(1252716036);
                            C58472je c58472jeA0H = AbstractC22352AkD.A0H(17);
                            c58472jeA0H.A0A("value", c47683MmT.A00);
                            arrayListA0t2.add(c58472jeA0H);
                        } catch (Throwable th) {
                            C02M.A00(288598919);
                            throw th;
                        }
                    }
                }
            }
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            List<C47682MmS> list3 = c48190Mvc.A07;
            if (list3 != null) {
                for (C47682MmS c47682MmS : list3) {
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(16);
                    c58472jeA0H2.A0A("value", c47682MmS.A00.toLowerCase());
                    arrayListA0t3.add(c58472jeA0H2);
                }
            }
            if (arrayListA0t2.isEmpty() && arrayListA0t3.isEmpty()) {
                String str3 = c48190Mvc.A04;
                Preconditions.checkNotNull(str3);
                if (!str3.equals("REMOVE")) {
                }
            }
            C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(15);
            c58472jeA0H3.A0A("record_id", c48190Mvc.A06);
            c58472jeA0H3.A0A("modifier", c48190Mvc.A04);
            c58472jeA0H3.A0A("minimal_hash", c48190Mvc.A03);
            c58472jeA0H3.A0A("extended_hash", c48190Mvc.A00);
            c58472jeA0H3.A0A("name", c48190Mvc.A05);
            c58472jeA0H3.A0A("first_name", c48190Mvc.A01);
            c58472jeA0H3.A0A("last_name", c48190Mvc.A02);
            c58472jeA0H3.A0B("phones", arrayListA0t2);
            c58472jeA0H3.A0B("emails", arrayListA0t3);
            arrayListA0t.add(c58472jeA0H3);
        }
        return arrayListA0t;
    }
}
