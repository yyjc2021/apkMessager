package p000X;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes5.dex */
public final class AOD implements InterfaceC878647k {
    public final /* synthetic */ int A00;
    public final /* synthetic */ String A01;

    public AOD(int i, String str) {
        this.A00 = i;
        this.A01 = str;
    }

    @Override // p000X.InterfaceC878647k
    public /* bridge */ /* synthetic */ ListenableFuture A8o(Object obj) {
        return ((C8RR) obj).A0B(this.A01, this.A00);
    }
}
