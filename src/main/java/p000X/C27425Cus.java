package p000X;

/* renamed from: X.Cus */
/* loaded from: classes6.dex */
public final class C27425Cus {
    public final /* synthetic */ C22A A00;

    public C27425Cus(C22A c22a) {
        this.A00 = c22a;
    }

    public C22I A00() {
        C22I c22iA00;
        C27992DHo c27992DHo;
        C22A c22a = this.A00;
        C22I c22iA002 = C22I.A00();
        C23225AzJ c23225AzJ = new C23225AzJ(c22a.A02, 1021653501, c22a.A03.getAndIncrement());
        c23225AzJ.A05(null);
        if (c22a.A05) {
            c22iA00 = C22E.A00(EnumC25992CMm.ANDROID, c22a.A01, "fetchTPIDForBlockStore");
            c27992DHo = new C27992DHo(c23225AzJ, c22iA002, 1);
        } else {
            c22iA00 = C22B.A00(c22a.A00, 1);
            c27992DHo = new C27992DHo(c23225AzJ, c22iA002, 2);
        }
        c22iA00.A04(c27992DHo);
        return c22iA002;
    }
}
