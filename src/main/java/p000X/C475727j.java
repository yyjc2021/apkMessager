package p000X;

import com.google.common.util.concurrent.ListenableFuture;
import dalvik.annotation.optimization.NeverInline;

@Deprecated
/* renamed from: X.27j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C475727j {
    public final C4AW A00;
    public final ListenableFuture A01;

    public C475727j(C4AW c4aw, ListenableFuture listenableFuture) {
        this.A01 = listenableFuture;
        this.A00 = c4aw;
    }

    @NeverInline
    public void A00(boolean z) {
        this.A00.dispose();
        this.A01.cancel(z);
    }
}
