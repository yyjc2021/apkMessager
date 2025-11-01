package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Dd */
/* loaded from: classes.dex */
public final class C07980Dd implements C0MR {
    public final Function0 A00;
    public final Function1 A01;

    @Override // p000X.C0MR
    public Iterator iterator() {
        return new C08000Df(this);
    }

    public C07980Dd(Function0 function0, Function1 function1) {
        this.A00 = function0;
        this.A01 = function1;
    }
}
