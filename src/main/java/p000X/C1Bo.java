package p000X;

import java.util.concurrent.Callable;

/* renamed from: X.1Bo, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C1Bo implements C4B0 {
    @Override // p000X.C4B0
    public Callable AKd(final Integer num, final Runnable runnable, final String str, final String str2, final Callable callable) {
        return new C4JH(runnable, callable) { // from class: X.1E3
            @Override // java.util.concurrent.Callable
            public Object call() {
                return A00(num, str2, str);
            }
        };
    }
}
