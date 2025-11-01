package p000X;

import android.content.Context;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N3T {
    public static final N3T A01;
    public AtomicReference A00;

    static {
        N3T n3t = new N3T();
        n3t.A00 = new AtomicReference();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = n3t;
    }

    public final String A00() {
        return true != A01() ? "play-services-mlkit-text-recognition" : "text-recognition";
    }

    public final boolean A01() {
        AtomicReference atomicReference = this.A00;
        if (atomicReference.get() != null) {
            return AnonymousClass001.A1U(atomicReference.get());
        }
        boolean zA1T = C18O.A1T(C48737NPs.A00((Context) TS2.A00().A01(Context.class), "com.google.mlkit.dynamite.text.latin"));
        atomicReference.set(Boolean.valueOf(zA1T));
        return zA1T;
    }

    public boolean equals(Object obj) {
        return obj == this || (obj instanceof N3T);
    }

    public int hashCode() {
        return AbstractC44811L6q.A01(null);
    }
}
