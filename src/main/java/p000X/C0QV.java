package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0QV, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0QV implements Iterable, C0SI {
    public final Function0 A00;

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C0QW((Iterator) this.A00.invoke());
    }

    public C0QV(Function0 function0) {
        this.A00 = function0;
    }
}
