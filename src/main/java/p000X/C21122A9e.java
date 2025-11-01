package p000X;

import android.os.Handler;
import java.util.List;

/* renamed from: X.A9e */
/* loaded from: classes5.dex */
public final class C21122A9e implements InterfaceC22086AfT {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ InterfaceC22086AfT A01;
    public final /* synthetic */ C203519kw A02;
    public final /* synthetic */ InterfaceC22013AeB A03;
    public final /* synthetic */ C8E4 A04;
    public final /* synthetic */ List A05;

    public C21122A9e(Handler handler, InterfaceC22086AfT interfaceC22086AfT, C203519kw c203519kw, InterfaceC22013AeB interfaceC22013AeB, C8E4 c8e4, List list) {
        this.A04 = c8e4;
        this.A01 = interfaceC22086AfT;
        this.A00 = handler;
        this.A03 = interfaceC22013AeB;
        this.A05 = list;
        this.A02 = c203519kw;
    }

    @Override // p000X.InterfaceC22086AfT
    public void onError(Throwable th) throws InterruptedException {
        this.A04.A07(new AFW(this));
    }

    @Override // p000X.InterfaceC22086AfT
    public void onSuccess() {
        QSe.A00(this.A00, this.A01);
        InterfaceC22013AeB interfaceC22013AeB = this.A03;
        if (interfaceC22013AeB != null) {
            interfaceC22013AeB.C61();
        }
    }
}
