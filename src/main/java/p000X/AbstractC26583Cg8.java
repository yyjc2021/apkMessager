package p000X;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Cg8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26583Cg8 {
    public static final void A00(AtomicBoolean atomicBoolean, Function0 function0) {
        boolean z = atomicBoolean.get();
        try {
            atomicBoolean.set(true);
            function0.invoke();
        } finally {
            atomicBoolean.set(z);
        }
    }
}
