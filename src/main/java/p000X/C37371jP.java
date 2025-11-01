package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.1jP */
/* loaded from: classes2.dex */
public final class C37371jP {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final C28061Ce A09;
    public final C273418w A00 = C273518x.A00(131160);
    public final C273418w A01 = C273518x.A00(65663);

    static {
        C28061Ce c28061Ce = C1DM.A6u;
        A08 = c28061Ce.A06("friend_request_inbox_section_num_times_impression");
        A06 = c28061Ce.A06("friend_request_inbox_section_impression_time_ms");
        A03 = c28061Ce.A06("friend_request_inbox_section_num_times_click");
        A05 = c28061Ce.A06("friend_request_inbox_section_click_time_ms");
        A09 = c28061Ce.A06("friend_request_inbox_section_num_times_no_click");
        A07 = c28061Ce.A06("friend_request_inbox_section_no_click_time_ms");
        A04 = c28061Ce.A06("friend_request_inbox_section_num_times_hidden");
        A02 = c28061Ce.A06("friend_request_inbox_section_hidden_time_ms");
    }

    public static final FbSharedPreferences A00(C37371jP c37371jP) {
        return C273418w.A0B(c37371jP.A01);
    }

    public final void A01() {
        C273418w c273418w = this.A01;
        C18P.A13(this.A00.A00, C273418w.A0B(c273418w).edit(), A05);
        C48c c48cEdit = C273418w.A0B(c273418w).edit();
        C28061Ce c28061Ce = A03;
        C18O.A1H(c48cEdit, c28061Ce, C18N.A05(C273418w.A0B(c273418w), c28061Ce));
    }

    public final void A02() {
        C273418w c273418w = this.A01;
        C18P.A13(this.A00.A00, C273418w.A0B(c273418w).edit(), A06);
        C18O.A1H(C273418w.A0B(c273418w).edit(), A08, C18N.A05(C273418w.A0B(c273418w), A03));
    }
}
