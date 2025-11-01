package p000X;

/* renamed from: X.9vQ */
/* loaded from: classes5.dex */
public final class C208489vQ {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(String str, Integer num, String str2) {
        C24750yX.A0G(num, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "rtc_call_surface_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("call_surface", str);
            c62112rgA0A.A7f("call_trigger", AbstractC201819hw.A00(num));
            c62112rgA0A.A7f("entry_to_call_surface", str2);
            AbstractC165617oR.A14(c62112rgA0A, null);
        }
    }
}
