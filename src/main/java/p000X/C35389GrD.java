package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import redex.C$StoreFenceHelper;

/* renamed from: X.GrD */
/* loaded from: classes7.dex */
public final class C35389GrD implements InterfaceC36381HQg {
    public C51S A00;
    public C35398GrN A01;
    public C33371FoQ A02;

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DKo(G3Q g3q, Object obj) {
        return new C1FJ(new C35445GsN(g3q.A03, null, EG7.A00((InterfaceC36423HSd) obj).loggingName));
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DKu(C30246EEu c30246EEu, Object obj) {
        C32673FVi c32673FVi = new C32673FVi();
        c32673FVi.A01 = c30246EEu;
        c32673FVi.A00 = (InterfaceC36423HSd) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c30246EEu.A07(this.A01, c32673FVi);
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DL4(Integer num) {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }

    @Override // p000X.InterfaceC36381HQg
    public /* bridge */ /* synthetic */ Object DL8() {
        ListenableFuture listenableFuture = C1FJ.A01;
        C24750yX.A0C(listenableFuture);
        return listenableFuture;
    }
}
