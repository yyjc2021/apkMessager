package p000X;

import java.util.List;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class RCJ implements InterfaceC55828RqO {
    public InterfaceC55828RqO A00;
    public ExecutorService A01;

    @Override // p000X.InterfaceC55828RqO
    public void BwS(List list) {
        this.A01.execute(new RSC(this, AnonymousClass001.A0v(list)));
    }

    @Override // p000X.InterfaceC55828RqO
    public void onFailure(Exception exc) {
        this.A01.execute(new RSD(this, exc));
    }
}
