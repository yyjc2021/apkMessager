package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.3Jf */
/* loaded from: classes2.dex */
public abstract class C3Jf {
    public ListenableFuture A00(Object key, Object oldValue) {
        Preconditions.checkNotNull(key);
        Preconditions.checkNotNull(oldValue);
        return C1E6.A09(A01(key));
    }

    public abstract Object A01(Object key);
}
