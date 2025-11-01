package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Locale;

/* loaded from: classes11.dex */
public final class TS1 {
    public static final ImmutableList A01 = ImmutableList.m422of(A00("AT"), A00("BE"), A00("BG"), A00("HR"), A00("CY"), A00("CZ"), A00("DK"), A00("EE"), A00("FI"), A00("FR"), A00("DE"), A00("GR"), A00("HU"), A00("IS"), A00("IE"), A00("IT"), A00("LV"), A00("LI"), A00("LT"), A00("LU"), A00("MT"), A00("NL"), A00("NO"), A00("PL"), A00("PT"), A00("RO"), A00("SK"), A00("SI"), A00("ES"), A00("SE"), A00("GB"));
    public final NOr A00 = (NOr) AbstractC272018e.A05(132039);

    public static String A00(String str) {
        return Country.A00(null, str).A00.getCountry();
    }

    public ImmutableList A01(FbUserSession fbUserSession, PaymentItemType paymentItemType) {
        HashSet hashSetA0y = AnonymousClass001.A0y(Locale.getISOCountries());
        C4GG it = NOr.A00(C18O.A0k(C1CO.A0A(fbUserSession), 36873462478012480L)).iterator();
        while (it.hasNext()) {
            hashSetA0y.remove(it.next());
        }
        if (PaymentItemType.A0I.equals(paymentItemType)) {
            C4GG it2 = A01.iterator();
            while (it2.hasNext()) {
                hashSetA0y.remove(it2.next());
            }
        }
        return ImmutableList.copyOf((Collection) hashSetA0y);
    }
}
