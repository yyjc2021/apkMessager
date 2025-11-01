package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.concurrent.Callable;

/* renamed from: X.2uA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class CallableC63512uA implements Callable {

    /* renamed from: $t */
    public final int f231$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public CallableC63512uA(C36491hr c36491hr, ImmutableMap immutableMap, int i, boolean z) {
        this.f231$t = i;
        this.A01 = c36491hr;
        this.A00 = immutableMap;
        this.A02 = z;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        int i = this.f231$t;
        return C36491hr.A00((C36491hr) this.A01, (ImmutableMap) this.A00, i != 0 ? 0 : 1, this.A02);
    }
}
