package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes5.dex */
public final class ACU implements InterfaceC22166Agu {
    public final /* synthetic */ C83323tg A00;
    public final /* synthetic */ SettableFuture A01;
    public final /* synthetic */ boolean A02;

    public ACU(C83323tg c83323tg, SettableFuture settableFuture, boolean z) {
        this.A01 = settableFuture;
        this.A00 = c83323tg;
        this.A02 = z;
    }

    @Override // p000X.InterfaceC22166Agu
    public void CIc() {
        List list = this.A00.A0N;
        boolean z = this.A02;
        SettableFuture settableFuture = this.A01;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C180658ec c180658ec = ((C9HL) it.next()).A00;
            C24750yX.A0F(settableFuture);
            c180658ec.A02(settableFuture, true, z);
        }
    }

    @Override // p000X.InterfaceC22166Agu
    public void CId(String str) {
        this.A01.set(false);
        C83323tg.A05(this.A00, null, str, true, this.A02);
    }

    @Override // p000X.InterfaceC22166Agu
    public void CIe() {
        this.A01.set(AnonymousClass001.A0K());
    }
}
