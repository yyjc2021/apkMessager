package p000X;

import com.google.common.base.Optional;
import java.io.Closeable;

/* loaded from: classes9.dex */
public final class O62 implements Closeable {
    public final Optional A00;
    public final /* synthetic */ NLL A01;

    public O62(NLL nll, Optional optional) {
        C24750yX.A0G(optional, 2);
        this.A01 = nll;
        this.A00 = optional;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A01.A00.set(this.A00);
    }
}
