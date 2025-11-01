package p000X;

import android.os.Handler;

/* renamed from: X.6oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C144206oR implements InterfaceC89224Eb {
    public final InterfaceC90464Kc A00;

    public C144206oR() {
        final Handler handler = (Handler) ((C1OZ) new C271918d(68480).get()).A00.A00.get();
        this.A00 = new InterfaceC90464Kc(handler) { // from class: X.6oS
            public final Handler A00;

            {
                C24750yX.A0G(handler, 1);
                this.A00 = handler;
            }

            @Override // p000X.InterfaceC90464Kc
            public void execute(Runnable runnable) {
                this.A00.post(runnable);
            }
        };
    }

    @Override // p000X.InterfaceC89224Eb
    public InterfaceC90464Kc AnB() {
        return this.A00;
    }
}
