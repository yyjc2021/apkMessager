package p000X;

import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

/* renamed from: X.OiE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50994OiE {
    public static final C53976QkD A01 = new C53976QkD();
    public final BlockingDeque A00 = new LinkedBlockingDeque();

    public final void A00(C53492QJz c53492QJz) {
        BlockingDeque blockingDeque = this.A00;
        C53492QJz c53492QJz2 = (C53492QJz) blockingDeque.peekLast();
        if (c53492QJz2 != null && c53492QJz2.A03 == c53492QJz.A03 && c53492QJz2.A01 == c53492QJz.A01) {
            return;
        }
        blockingDeque.add(c53492QJz);
    }
}
