package p000X;

import com.facebook.proxygen.TraceFieldType;

/* loaded from: classes9.dex */
public final class NLV {
    public int A00;
    public int A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public final C273418w A07 = AbstractC93734aB.A0X();

    public static NLV A00(C0M4 c0m4, Object obj) {
        ((NLV) c0m4.get()).A04 = obj.toString();
        return (NLV) c0m4.get();
    }

    public static void A01(C0M4 c0m4, Object obj) {
        ((NLV) c0m4.get()).A02("pii_business_response_handle_failure", obj.toString());
    }

    public final void A02(String str, String str2) {
        int length;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A07), "pii_action_flow");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f(TraceFieldType.AdhocEventName, str);
            c62112rgA0A.A7f("page_id", this.A03);
            c62112rgA0A.A7f("user_id", this.A06);
            c62112rgA0A.A7f("form_id", this.A02);
            C2L6 c2l6A0v = AbstractC93734aB.A0v();
            if (str2 != null && str2.length() != 0) {
                c2l6A0v.A0r("exception_string", str2);
            }
            String str3 = this.A04;
            if (str3 != null && (length = str3.length()) != 0) {
                c2l6A0v.A0n(C18M.A00(109), length);
            }
            c2l6A0v.A0n("question_list_size", this.A00);
            c2l6A0v.A0n(C18M.A00(563), this.A01);
            String str4 = this.A05;
            if (str4 != null && str4.length() != 0) {
                c2l6A0v.A0r("response_status_key", str4);
            }
            String string = c2l6A0v.toString();
            if (string != null) {
                c62112rgA0A.A7f("extra_data", string);
            }
            c62112rgA0A.Beo();
        }
    }
}
