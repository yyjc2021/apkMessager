package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* loaded from: classes8.dex */
public final class JYB {
    public J6Q A00;
    public String A01;
    public final C273418w A03 = AbstractC93734aB.A0X();
    public final Map A05 = AnonymousClass001.A0w();
    public final C0M4 A02 = AbstractC165607oQ.A0P();
    public final C0M4 A04 = AbstractC93754aD.A0Q(114965);

    public final void A00() {
        J6Q j6q = this.A00;
        if (j6q != null) {
            if (j6q.A02 != -1) {
                j6q.A00 += C18P.A0E(this.A02) - j6q.A02;
                j6q.A02 = -1L;
            }
            A01(j6q, true);
            this.A00 = null;
        }
    }

    public final void A01(J6Q j6q, boolean z) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A03), "ls_cowatch_video_list_impression");
        if (c62112rgA0A.isSampled()) {
            C62112rg.A07(c62112rgA0A, C18M.A00(1404), z ? 1 : 0);
            c62112rgA0A.A6X(TraceFieldType.Duration, Long.valueOf(j6q.A00));
            c62112rgA0A.A6X("position", Long.valueOf(j6q.A01));
            boolean z2 = j6q.A09;
            c62112rgA0A.A5N("is_from_search", Boolean.valueOf(z2));
            c62112rgA0A.A7f(TraceFieldType.VideoId, j6q.A08);
            String str = j6q.A06;
            if (str == null) {
                str = null;
            }
            c62112rgA0A.A7f("tab_name", str);
            c62112rgA0A.A7f("cowatch_ranking_session_id", this.A01);
            c62112rgA0A.A7f(TraceFieldType.RequestID, j6q.A04);
            C0M4 c0m4 = this.A04;
            c62112rgA0A.A7f("cowatch_session_id", ((JB7) c0m4.get()).A02());
            c62112rgA0A.A7f("rtc_group_call_id", ((JB7) c0m4.get()).A04());
            c62112rgA0A.A7f("ls_local_call_id", ((JB7) c0m4.get()).A03());
            c62112rgA0A.A7f("call_type", ((JB7) c0m4.get()).A01());
            c62112rgA0A.A7u("cowatch_userids", ((JB7) c0m4.get()).A00());
            c62112rgA0A.A7f("target_id", j6q.A07);
            String str2 = j6q.A05;
            if (str2 != null && z2) {
                str2 = "search_results";
            }
            c62112rgA0A.A7f("section_id", str2);
            c62112rgA0A.A6X("section_index", j6q.A03);
            c62112rgA0A.Beo();
        }
    }
}
