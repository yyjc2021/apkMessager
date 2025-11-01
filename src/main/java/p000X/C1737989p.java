package p000X;

import com.facebook.locationsharing.core.models.LiveLocationSharer;
import java.util.concurrent.Executor;

/* renamed from: X.89p */
/* loaded from: classes5.dex */
public final class C1737989p implements InterfaceC22098Afg {
    public final InterfaceC22098Afg A00;
    public final Executor A01;
    public final Executor A02;

    public C1737989p(InterfaceC22098Afg interfaceC22098Afg, Executor executor, Executor executor2) {
        this.A00 = interfaceC22098Afg;
        this.A02 = executor;
        this.A01 = executor2;
    }

    @Override // p000X.InterfaceC22098Afg
    public void BDZ(final InterfaceC36417HRx interfaceC36417HRx, final String str) {
        this.A02.execute(new Runnable() { // from class: X.89r
            public static final String __redex_internal_original_name = "LiveLocationSharingRepositoryProxy$1";

            @Override // java.lang.Runnable
            public void run() {
                C1737989p c1737989p = this;
                c1737989p.A00.BDZ(new C119545kJ(interfaceC36417HRx, c1737989p.A01), str);
            }
        });
    }

    @Override // p000X.InterfaceC22098Afg
    public void DJp(InterfaceC36416HRw interfaceC36416HRw, LiveLocationSharer liveLocationSharer, String str) {
        this.A02.execute(new RunnableC21631AUd(interfaceC36416HRw, this, liveLocationSharer, str));
    }
}
