package p000X;

import com.facebook.proxygen.TraceFieldType;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes7.dex */
public final class GDC {
    public final C273418w A00 = AbstractC93734aB.A0X();

    @NeverInline
    public GDC() {
    }

    public void A00(long j, long j2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(951));
        if (c62112rgA0A.isSampled()) {
            EQ3 eq3 = new EQ3();
            eq3.A05("name", 2);
            eq3.A06("to_duration", Long.valueOf(j2));
            eq3.A06("from_duration", Long.valueOf(j));
            eq3.A05("initiate_actor", 2);
            c62112rgA0A.A7h(eq3, "setting");
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, null);
            c62112rgA0A.A7f("error_message", null);
            c62112rgA0A.Beo();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Boolean bool, Long l, String str, boolean z) {
        int i;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(952));
        if (c62112rgA0A.isSampled()) {
            int i2 = !z ? 1 : 0;
            EQ4 eq4 = new EQ4();
            eq4.A05("name", 2);
            if (i2 != Integer.MIN_VALUE) {
                AbstractC165607oQ.A1I(eq4, "to_value", i2);
            } else {
                eq4.A07("to_value", null);
            }
            if (z != -2147483648) {
                AbstractC165607oQ.A1I(eq4, "from_value", z ? 1 : 0);
            } else {
                eq4.A07("from_value", null);
            }
            eq4.A05("initiate_actor", 2);
            c62112rgA0A.A7h(eq4, "setting");
            if (bool != null) {
                i = bool.booleanValue() ? 4 : 5;
            }
            C62112rg.A07(c62112rgA0A, "signal", i);
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, l);
            c62112rgA0A.A7f("error_message", str);
            c62112rgA0A.Beo();
        }
    }

    public void A02(Long l, String str, long j, long j2, boolean z, boolean z2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(953));
        int iA00 = ECH.A00(z2 ? 1 : 0);
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("unlock_start_timestamp_ms", Long.valueOf(j));
            c62112rgA0A.A6X("unlock_end_timestamp_ms", Long.valueOf(j2));
            c62112rgA0A.A5N("unlock_success_flag", Boolean.valueOf(z));
            c62112rgA0A.A6X(TraceFieldType.ErrorCode, l);
            c62112rgA0A.A7f("error_message", str);
            C62112rg.A07(c62112rgA0A, "entry_point", iA00);
            c62112rgA0A.Beo();
        }
    }
}
