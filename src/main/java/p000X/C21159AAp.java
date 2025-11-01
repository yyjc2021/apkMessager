package p000X;

import java.util.concurrent.FutureTask;

/* renamed from: X.AAp, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21159AAp implements InterfaceC22097Aff {
    public final /* synthetic */ InterfaceC22097Aff A00;
    public final /* synthetic */ C175088Ff A01;
    public final /* synthetic */ FutureTask A02;

    public C21159AAp(InterfaceC22097Aff interfaceC22097Aff, C175088Ff c175088Ff, FutureTask futureTask) {
        this.A01 = c175088Ff;
        this.A02 = futureTask;
        this.A00 = interfaceC22097Aff;
    }

    @Override // p000X.InterfaceC22097Aff
    public void ASQ(Exception exc) {
        this.A00.ASQ(exc);
    }

    @Override // p000X.InterfaceC22097Aff
    public /* bridge */ /* synthetic */ void DE3() {
        C8L6.A02(this.A00, this.A02);
    }
}
