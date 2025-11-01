package p000X;

import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Nir */
/* loaded from: classes9.dex */
public final class C49185Nir implements OW9 {
    public final /* synthetic */ C48134MuM A00;
    public final /* synthetic */ C48168MvA A01;
    public final /* synthetic */ SettableFuture A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ AtomicInteger A04;

    public C49185Nir(C48134MuM c48134MuM, C48168MvA c48168MvA, SettableFuture settableFuture, String str, AtomicInteger atomicInteger) {
        this.A00 = c48134MuM;
        this.A03 = str;
        this.A01 = c48168MvA;
        this.A04 = atomicInteger;
        this.A02 = settableFuture;
    }

    @Override // p000X.OW9
    public void C4f(Throwable th, boolean z) {
        C48338MzY c48338MzY = new C48338MzY();
        c48338MzY.A00 = EnumC46609MHr.VOLTRON_MODULE_FAILURE;
        c48338MzY.A02 = th;
        MMH mmhA00 = c48338MzY.A00();
        this.A00.A00.A00(this.A01, this.A03, false);
        SettableFuture settableFuture = this.A02;
        settableFuture.setException(mmhA00);
        ECG.A1S(settableFuture, false);
    }

    @Override // p000X.OW9
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        this.A00.A00.A00(this.A01, this.A03, true);
        if (this.A04.decrementAndGet() == 0) {
            ECG.A1S(this.A02, true);
        }
    }
}
