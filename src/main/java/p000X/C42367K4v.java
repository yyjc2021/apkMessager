package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.K4v, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42367K4v implements InterfaceC36332HOh {
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;
    public final /* synthetic */ InterfaceC44543KyP A03;

    @NeverInline
    public C42367K4v(Handler handler, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, InterfaceC44543KyP interfaceC44543KyP2) {
        this.A00 = handler;
        this.A03 = interfaceC44543KyP;
        this.A01 = c36624HaZ;
        this.A02 = interfaceC44543KyP2;
    }

    @Override // p000X.InterfaceC36332HOh
    public void C4i(Throwable th) {
        this.A00.post(new KU3(this.A01, this.A02));
    }

    @Override // p000X.InterfaceC36332HOh
    public void CYK(String str) {
        C24750yX.A0G(str, 0);
        this.A00.post(new RunnableC43043KVr(this.A01, this.A03, str));
    }
}
