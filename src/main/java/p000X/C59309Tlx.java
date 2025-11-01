package p000X;

/* renamed from: X.Tlx, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59309Tlx implements U8X {
    public C1O2 A00;

    public static C59345Tmh A00(C1O2 c1o2, C1O0 c1o0) {
        if (c1o2 == null) {
            c1o2 = c1o0.A01;
        }
        C59345Tmh c59345Tmh = (C59345Tmh) c1o0.A04.A00.get(c1o0.A00(c1o2));
        return c59345Tmh == null ? C59345Tmh.A04 : c59345Tmh;
    }

    @Override // p000X.U8X
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        return A00(this.A00, ((C58412TDu) obj).A04);
    }
}
