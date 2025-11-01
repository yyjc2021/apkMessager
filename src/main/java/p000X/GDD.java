package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes7.dex */
public final class GDD {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(long j, String str, String str2) {
        C24750yX.A0G(str2, 4);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "in_thread_warning_click");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            c62112rgA0A.A7f("ad_context_in_thread_warning_state", "should_show_warning");
            c62112rgA0A.A7f("click_type", str);
            c62112rgA0A.A0E("was_shown_report");
            AbstractC93734aB.A1L(c62112rgA0A, str2);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(String str, long j, String str2, String str3, String str4, String str5) {
        C18O.A1N(str, 1, str5);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "in_thread_warning_error");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            c62112rgA0A.A7f("ad_context_in_thread_warning_state", str);
            c62112rgA0A.A7f(TraceFieldType.ErrorCode, str2);
            c62112rgA0A.A7f("error_message", str3);
            c62112rgA0A.A7f(AbstractC44809L6o.A00(51), str4);
            AbstractC93734aB.A1L(c62112rgA0A, str5);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(String str, String str2, String str3, String str4, long j) {
        C18O.A1N(str2, 2, str4);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "in_thread_warning_mutation_result");
        if (c62112rgA0A.isSampled()) {
            AbstractC93744aC.A1A(c62112rgA0A, j);
            c62112rgA0A.A7f("mutation_status", str);
            c62112rgA0A.A7f("ad_context_in_thread_warning_state", str2);
            c62112rgA0A.A7f("mutation_type", str3);
            c62112rgA0A.A0E("was_shown_report");
            AbstractC93734aB.A1L(c62112rgA0A, str4);
            c62112rgA0A.Beo();
        }
    }
}
