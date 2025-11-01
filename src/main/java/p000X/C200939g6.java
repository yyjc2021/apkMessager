package p000X;

import java.util.List;

/* renamed from: X.9g6 */
/* loaded from: classes5.dex */
public final class C200939g6 {
    public InterfaceC12540aG A00;

    public final void A00(String str, String str2, String str3, String str4, List list, long j) {
        C24750yX.A0G(list, 0);
        C62112rg c62112rgA0A = C18O.A0A(this.A00, C18M.A00(1511));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7u("rtc_end_call_survey_selected_options", AnonymousClass001.A0v(list));
            c62112rgA0A.A7f("rtc_end_call_survey_issue", str);
            c62112rgA0A.A7f("local_call_id", str3);
            c62112rgA0A.A7f("shared_call_id", str4);
            c62112rgA0A.A6X("peer_id", Long.valueOf(j));
            if (str2 != null) {
                c62112rgA0A.A7f("rtc_end_call_survey_freeform", str2);
            }
            c62112rgA0A.Beo();
        }
    }
}
