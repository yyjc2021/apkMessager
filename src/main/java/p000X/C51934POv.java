package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.POv */
/* loaded from: classes10.dex */
public final class C51934POv extends AbstractC52736PsU {
    public C54618REa A00;

    public boolean equals(Object o) {
        if (!(o instanceof C51934POv)) {
            return false;
        }
        C54618REa c54618REa = ((C51934POv) o).A00;
        C51968PQd c51968PQd = this.A00.A00;
        PjK pjKA0H = c51968PQd.A0H();
        C51968PQd c51968PQd2 = c54618REa.A00;
        return pjKA0H.equals(c51968PQd2.A0H()) && c51968PQd.typeUrl_.equals(c51968PQd2.typeUrl_) && c51968PQd.value_.equals(c51968PQd2.value_);
    }

    public int hashCode() {
        C54618REa c54618REa = this.A00;
        return AbstractC93744aC.A03(c54618REa.A00, c54618REa.A01);
    }

    public String toString() {
        C51968PQd c51968PQd = this.A00.A00;
        String str = c51968PQd.typeUrl_;
        int iOrdinal = c51968PQd.A0H().ordinal();
        return String.format("(typeUrl=%s, outputPrefixType=%s)", str, iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "CRUNCHY" : "RAW" : "LEGACY" : "TINK");
    }
}
