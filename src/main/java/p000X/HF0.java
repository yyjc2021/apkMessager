package p000X;

/* loaded from: classes7.dex */
public final class HF0 implements Runnable {
    public static final String __redex_internal_original_name = "AiSummaryListItemViewModel$fetchPromptResponseWithDelay$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C30461EOj A01;
    public final /* synthetic */ C34211GCr A02;
    public final /* synthetic */ EnumC681038m A03;
    public final /* synthetic */ String A04;

    public HF0(C30461EOj c30461EOj, C34211GCr c34211GCr, EnumC681038m enumC681038m, String str, long j) {
        this.A01 = c30461EOj;
        this.A00 = j;
        this.A03 = enumC681038m;
        this.A04 = str;
        this.A02 = c34211GCr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        C30461EOj c30461EOj = this.A01;
        long j = this.A00;
        EnumC681038m enumC681038m = this.A03;
        String str2 = this.A04;
        C34211GCr c34211GCr = this.A02;
        c30461EOj.A00(c34211GCr, enumC681038m, str2, j);
        String str3 = c34211GCr.A04;
        int length = str3 == null ? 0 : str3.length();
        C35347GqU c35347GqU = c34211GCr.A02;
        C5TV c5tv = (C5TV) C1C7.A02(c35347GqU.A02, c35347GqU.A03, 49281);
        long j2 = length;
        int i = c34211GCr.A00;
        EnumC681038m enumC681038m2 = c34211GCr.A03;
        C5UK c5ukA01 = C5TV.A01(c5tv);
        Long lValueOf = Long.valueOf(j2);
        C62112rg c62112rgA0A = C18O.A0A(c5ukA01.A0Q, "universal_search_meta_ai_autogen_triggered");
        if (!c62112rgA0A.isSampled() || (str = c5ukA01.A0K) == null) {
            return;
        }
        AbstractC93734aB.A1L(c62112rgA0A, str);
        c62112rgA0A.A5q(EnumC30390EKy.A0I, "ui_section");
        c62112rgA0A.A5q(EEY.A01(enumC681038m2), AbstractC93724aA.A00(1622));
        c62112rgA0A.A7f("referred_session_id", str2);
        c62112rgA0A.A6X("query_length", lValueOf);
        if (i != -1) {
            c62112rgA0A.A6X(C18M.A00(2185), C18N.A0l(i));
        }
        c62112rgA0A.Beo();
    }
}
