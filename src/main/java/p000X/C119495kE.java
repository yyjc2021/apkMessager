package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSession;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.5kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C119495kE implements InterfaceC44552KyY {
    public final InterfaceC44552KyY A00;
    public final Executor A01;
    public final Executor A02;

    public C119495kE(InterfaceC44552KyY interfaceC44552KyY, Executor executor, Executor executor2) {
        this.A00 = interfaceC44552KyY;
        this.A02 = executor;
        this.A01 = executor2;
    }

    @Override // p000X.InterfaceC44552KyY
    public void ANf(InterfaceC36416HRw interfaceC36416HRw, String str) {
        this.A02.execute(new RunnableC59688Tva(interfaceC36416HRw, this, str));
    }

    @Override // p000X.InterfaceC44552KyY
    public void AXS(final AbstractC21115A8x abstractC21115A8x, final String str) {
        this.A02.execute(new Runnable() { // from class: X.89m
            public static final String __redex_internal_original_name = "LiveLocationSessionRepositoryProxy$2";

            @Override // java.lang.Runnable
            public void run() {
                C119495kE c119495kE = this;
                InterfaceC44552KyY interfaceC44552KyY = c119495kE.A00;
                String str2 = str;
                Executor executor = c119495kE.A01;
                AbstractC21115A8x abstractC21115A8x2 = abstractC21115A8x;
                C8A0 c8a0 = new C8A0();
                c8a0.A01 = executor;
                c8a0.A00 = abstractC21115A8x2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC44552KyY.AXS(c8a0, str2);
            }
        });
    }

    @Override // p000X.InterfaceC44552KyY
    public void AXT(final InterfaceC36417HRx interfaceC36417HRx) {
        this.A02.execute(new Runnable() { // from class: X.5kI
            public static final String __redex_internal_original_name = "LiveLocationSessionRepositoryProxy$1";

            @Override // java.lang.Runnable
            public void run() {
                C119495kE c119495kE = this;
                c119495kE.A00.AXT(new C119545kJ(interfaceC36417HRx, c119495kE.A01));
            }
        });
    }

    @Override // p000X.InterfaceC44552KyY
    public void DJo(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSession liveLocationSession) {
        this.A02.execute(new TvZ(interfaceC36416HRw, this, liveLocationSession));
    }
}
