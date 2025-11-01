package p000X;

import com.google.common.base.Function;
import java.util.Iterator;

/* renamed from: X.3sX */
/* loaded from: classes3.dex */
public final class C82693sX extends AbstractC88604Ay {
    public final /* synthetic */ Function A00;
    public final /* synthetic */ Iterable A01;

    public C82693sX(final Function val$fromIterable, final Iterable val$function) {
        this.A01 = val$function;
        this.A00 = val$fromIterable;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new C62842ss(this.A00, this.A01.iterator(), 0);
    }
}
