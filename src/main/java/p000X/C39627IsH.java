package p000X;

/* renamed from: X.IsH, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39627IsH extends AbstractC37436Hqc {
    public static final String __redex_internal_original_name = "AiStudioHomeFragment";
    public final C0K4 A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public C39627IsH() {
        C43759Kkh c43759KkhA01 = C43759Kkh.A01(this, 16);
        Integer num = C0RG.A0C;
        this.A01 = C43759Kkh.A00(num, c43759KkhA01, 19);
        this.A00 = C43759Kkh.A00(num, C43759Kkh.A01(this, 15), 20);
        C43759Kkh c43759KkhA012 = C43759Kkh.A01(this, 17);
        C0K4 c0k4A00 = C43759Kkh.A00(num, C43759Kkh.A01(this, 21), 22);
        this.A02 = AbstractC22352AkD.A0C(C43759Kkh.A01(c0k4A00, 23), c43759KkhA012, C43751KkZ.A00(null, c0k4A00, 0), AbstractC93734aB.A1G(C37448Hqp.class));
        C43759Kkh c43759KkhA013 = C43759Kkh.A01(this, 18);
        C0K4 c0k4A002 = C43759Kkh.A00(num, C43759Kkh.A01(this, 24), 25);
        this.A03 = AbstractC22352AkD.A0C(C43759Kkh.A01(c0k4A002, 26), c43759KkhA013, C43751KkZ.A00(null, c0k4A002, 1), AbstractC93734aB.A1G(C37461Hr6.class));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(450819207);
        super.onResume();
        C37448Hqp.A00((C37448Hqp) this.A02.getValue(), "RECENTS_SECTION_ID", null, true);
        C0DX.A08(-888804995, iA02);
    }
}
