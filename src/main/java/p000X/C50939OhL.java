package p000X;

import java.util.concurrent.ExecutorService;

/* renamed from: X.OhL, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50939OhL implements InterfaceC56100Rvq {

    /* renamed from: $t */
    public final int f3070$t;

    public C50939OhL(int i) {
        this.f3070$t = i;
    }

    @Override // p000X.InterfaceC56100Rvq
    public final void accept(Object obj) {
        switch (this.f3070$t) {
            case 0:
                ((C6P9) obj).A01.release();
                break;
            case 2:
                ((ExecutorService) obj).shutdown();
                break;
        }
    }
}
