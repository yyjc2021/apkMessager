package p000X;

/* renamed from: X.Tlw */
/* loaded from: classes11.dex */
public final class C59308Tlw implements U8X {
    public C1O2 A00;

    @Override // p000X.U8X
    /* renamed from: A00 */
    public C72403Ug get(C58412TDu c58412TDu) {
        C1O0 c1o0 = c58412TDu.A04;
        C1O2 c1o2 = this.A00;
        if (c1o2 == null) {
            c1o2 = c1o0.A01;
        }
        C72403Ug c72403Ug = (C72403Ug) c1o0.A03.A00.get(c1o0.A00(c1o2));
        if (c72403Ug != null) {
            return c72403Ug;
        }
        C72403Ug c72403Ug2 = c1o0.A02.A00;
        return c72403Ug2 == null ? C72403Ug.A0K : c72403Ug2;
    }
}
