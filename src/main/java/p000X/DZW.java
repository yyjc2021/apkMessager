package p000X;

import android.os.Bundle;
import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes6.dex */
public final class DZW implements EC8 {
    public final J3A A00;
    public final C4D0 A01;

    public DZW(J3A j3a) {
        C24750yX.A0G(j3a, 1);
        this.A00 = j3a;
        this.A01 = AbstractC93754aD.A10();
    }

    @Override // p000X.InterfaceC146526si
    public ListenableFuture AWD(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C4D0 c4d0 = this.A01;
        C22416AlG c22416AlG = new C22416AlG(bundle, this, null, 47);
        return C5L7.A01(C0RG.A00, C0AR.A00, c22416AlG, c4d0);
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void Co0(Object obj) {
    }

    @Override // p000X.EC8
    public /* bridge */ /* synthetic */ void add(Object obj) {
        C24750yX.A0G(obj, 0);
        C22416AlG.A0D(obj, this, this.A01, 46);
    }
}
