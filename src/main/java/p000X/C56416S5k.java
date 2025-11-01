package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.S5k, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56416S5k extends AbstractC58722TbZ implements UCX {
    public long A00;
    public Function1 A01;

    @Override // p000X.UCX
    public /* synthetic */ void CKD(InterfaceC60153UAx interfaceC60153UAx) {
    }

    @Override // p000X.UCX
    public void COx(long j) {
        if (this.A00 != j) {
            this.A01.invoke(new TGM(j));
            this.A00 = j;
        }
    }
}
