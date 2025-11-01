package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.fbpay.w3c.CardDetails;
import com.fbpay.w3c.W3CCardDetail;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NQC {
    public static final Set A01 = AbstractC23750vr.A07("IAB_AUTOFILL", "IAB_AUTOFILL_MIGRATION", "IAB_AUTOFILL_CROSS_APP", "IAB_AUTOFILL_CROSS_APP_MIGRATION", "IAB_AUTOFILL_SILENT_BINDING", "IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN", "IAB_AUTOFILL_BINDING_UPDATER", OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID);
    public static final Set A00 = AbstractC23750vr.A07("IAB_AUTOFILL_MIGRATION", "IAB_AUTOFILL_CROSS_APP", "IAB_AUTOFILL_CROSS_APP_MIGRATION");

    public static final String A00(C48213Mw2 c48213Mw2, CardDetails cardDetails) {
        Object next;
        C24750yX.A0G(c48213Mw2, 0);
        Iterator itA10 = AbstractC22353AkE.A10(c48213Mw2.A0F.A00);
        while (true) {
            if (!itA10.hasNext()) {
                next = null;
                break;
            }
            next = itA10.next();
            String str = ((W3CCardDetail) next).A00.A0B;
            if (str != null && str.length() != 0 && str.equals(cardDetails.A0B)) {
                break;
            }
        }
        W3CCardDetail w3CCardDetail = (W3CCardDetail) next;
        if (w3CCardDetail != null) {
            return w3CCardDetail.A05;
        }
        return null;
    }

    public static final String A01(W3CCardDetail w3CCardDetail) {
        C24750yX.A0G(w3CCardDetail, 0);
        if (w3CCardDetail.A06 || AbstractC44810L6p.A01(w3CCardDetail.A02) != 0) {
            return (C18N.A1V(C1DO.A0A, NOo.A00(), 36311727997521599L) || !A0C(w3CCardDetail)) ? MessageAvailabilityResponseId$Companion.AVAILABLE : "FILTERED_BY_TRUSTED_DEVICE_EXPERIMENT";
        }
        return "UNBOUND_CARD";
    }

    public static final ArrayList A02(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            W3CCardDetail w3CCardDetail = (W3CCardDetail) it.next();
            if (!w3CCardDetail.A06 && AbstractC44810L6p.A01(w3CCardDetail.A02) == 0) {
                CardDetails cardDetails = w3CCardDetail.A00;
                C24750yX.A0C(cardDetails);
                arrayListA19.add(cardDetails);
            }
        }
        return arrayListA19;
    }

    public static final LinkedHashSet A03(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CardDetails cardDetails = ((W3CCardDetail) it.next()).A00;
            C24750yX.A0C(cardDetails);
            arrayListA19.add(cardDetails);
        }
        LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
        Iterator it2 = arrayListA19.iterator();
        while (it2.hasNext()) {
            String str = ((CardDetails) it2.next()).A0B;
            if (str != null) {
                linkedHashSetA1B.add(str);
            }
        }
        return linkedHashSetA1B;
    }

    public static final List A04(C48213Mw2 c48213Mw2) {
        List listA00 = C48213Mw2.A00(c48213Mw2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA00) {
            AbstractC44814L6t.A1Q(A01((W3CCardDetail) obj), MessageAvailabilityResponseId$Companion.AVAILABLE, obj, arrayListA0t);
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            A09(arrayListA1R, it);
        }
        return arrayListA1R;
    }

    public static final List A05(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        Set setSingleton;
        C24750yX.A0I(c99424kh, c48213Mw2);
        List listA00 = C48213Mw2.A00(c48213Mw2);
        String strA0h = AbstractC44815L6u.A0h(c99424kh);
        if (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A01))) {
            setSingleton = AbstractC23750vr.A07(MessageAvailabilityResponseId$Companion.AVAILABLE, "UNBOUND_CARD");
        } else {
            setSingleton = (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A00)) && A0B(c48213Mw2, c99424kh)) ? Collections.singleton("UNBOUND_CARD") : Collections.singleton(MessageAvailabilityResponseId$Companion.AVAILABLE);
            C24750yX.A0C(setSingleton);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA00) {
            if (setSingleton.contains(A01((W3CCardDetail) obj))) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            A09(arrayListA1R, it);
        }
        return arrayListA1R;
    }

    public static final List A06(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        Set setSingleton;
        C24750yX.A0I(c99424kh, c48213Mw2);
        List listA00 = C48213Mw2.A00(c48213Mw2);
        String strA0h = AbstractC44815L6u.A0h(c99424kh);
        if (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A01))) {
            setSingleton = AbstractC23750vr.A07(MessageAvailabilityResponseId$Companion.AVAILABLE, "UNBOUND_CARD");
        } else {
            setSingleton = (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A00)) && A0B(c48213Mw2, c99424kh)) ? Collections.singleton("UNBOUND_CARD") : Collections.singleton(MessageAvailabilityResponseId$Companion.AVAILABLE);
            C24750yX.A0C(setSingleton);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj : listA00) {
            W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
            if (setSingleton.contains(A01(w3CCardDetail)) && w3CCardDetail.A05 == null) {
                arrayListA0t.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            A09(arrayListA1R, it);
        }
        return arrayListA1R;
    }

    public static final List A07(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        for (Object obj : list) {
            W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
            if (C24750yX.areEqual(A01(w3CCardDetail), MessageAvailabilityResponseId$Companion.AVAILABLE) && w3CCardDetail.A05 == null) {
                arrayListA19.add(obj);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA19);
        Iterator it = arrayListA19.iterator();
        while (it.hasNext()) {
            A09(arrayListA1R, it);
        }
        return arrayListA1R;
    }

    public static final Map A08(List list) {
        ArrayList arrayListA19 = AbstractC44812L6r.A19(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            W3CCardDetail w3CCardDetail = (W3CCardDetail) it.next();
            CardDetails cardDetails = w3CCardDetail.A00;
            String str = cardDetails.A0B;
            if (str != null) {
                String str2 = (C24750yX.areEqual(A01(w3CCardDetail), MessageAvailabilityResponseId$Companion.AVAILABLE) ? C0RG.A00 : C0RG.A01).intValue() != 0 ? "not_bound" : "bound";
                boolean zA1S = AnonymousClass001.A1S(cardDetails.A0C);
                boolean z = !NQ7.A09(cardDetails);
                C46096Lq5 c46096Lq5 = new C46096Lq5();
                c46096Lq5.A01 = str2;
                c46096Lq5.A00 = "";
                c46096Lq5.A02 = "";
                c46096Lq5.A03 = zA1S;
                c46096Lq5.A04 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22356AkH.A1V(str, c46096Lq5, arrayListA19);
            }
        }
        return C05A.A08(arrayListA19);
    }

    public static void A09(AbstractCollection abstractCollection, Iterator it) {
        abstractCollection.add(((W3CCardDetail) it.next()).A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    public static final boolean A0A(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        ?? A05;
        Set setSingleton;
        C24750yX.A0G(c99424kh, 0);
        if (c99424kh.A01(false)) {
            List listA00 = C48213Mw2.A00(c48213Mw2);
            String strA0h = AbstractC44815L6u.A0h(c99424kh);
            if (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A01))) {
                setSingleton = AbstractC23750vr.A07(MessageAvailabilityResponseId$Companion.AVAILABLE, "UNBOUND_CARD");
            } else {
                setSingleton = (C24750yX.areEqual(strA0h, AbstractC47050MbU.A00(C0RG.A00)) && A0B(c48213Mw2, c99424kh)) ? Collections.singleton("UNBOUND_CARD") : Collections.singleton(MessageAvailabilityResponseId$Companion.AVAILABLE);
                C24750yX.A0C(setSingleton);
            }
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA00) {
                W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
                if (setSingleton.contains(A01(w3CCardDetail)) || C18O.A1Y(w3CCardDetail.A01, true)) {
                    arrayListA0t.add(obj);
                }
            }
            A05 = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                A09(A05, it);
            }
        } else {
            A05 = A05(c48213Mw2, c99424kh);
        }
        return !A05.isEmpty();
    }

    public static final boolean A0B(C48213Mw2 c48213Mw2, C99424kh c99424kh) {
        boolean zIsEmpty;
        if (!(!A02(C48213Mw2.A00(c48213Mw2)).isEmpty())) {
            return false;
        }
        if (c99424kh.A01(false)) {
            List listA00 = C48213Mw2.A00(c48213Mw2);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            for (Object obj : listA00) {
                W3CCardDetail w3CCardDetail = (W3CCardDetail) obj;
                if (C24750yX.areEqual(A01(w3CCardDetail), MessageAvailabilityResponseId$Companion.AVAILABLE) || AbstractC22359AkK.A1Y(w3CCardDetail.A01)) {
                    arrayListA0t.add(obj);
                }
            }
            ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                A09(arrayListA1R, it);
            }
            zIsEmpty = arrayListA1R.isEmpty();
        } else {
            zIsEmpty = A04(c48213Mw2).isEmpty();
        }
        return !(zIsEmpty ^ true);
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0C(W3CCardDetail w3CCardDetail) {
        boolean z;
        boolean z2;
        boolean z3;
        C24750yX.A0G(w3CCardDetail, 0);
        String str = w3CCardDetail.A04;
        String str2 = w3CCardDetail.A03;
        if (str != null) {
            z = str.length() == 0;
        }
        if (str2 != null) {
            z2 = str2.length() == 0;
        }
        if (z) {
            z3 = z2 ? false : true;
        }
        return z3 && ((str != null && str.equals("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN")) || (str2 != null && str2.equals("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN"))) && (z || (str != null && (str.equals("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN") || A00.contains(str)))) && (z2 || (str2 != null && (str2.equals("IAB_AUTOFILL_UNBOUND_CARD_TRUSTED_DEVICE_CHAIN") || A00.contains(str2))));
    }
}
