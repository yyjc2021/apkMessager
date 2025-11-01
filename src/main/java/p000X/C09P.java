package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.09P */
/* loaded from: classes.dex */
public final class C09P implements C0MR {
    public final Function1 A00;
    public final C0MR A01;

    @Override // p000X.C0MR
    public Iterator iterator() {
        return new C09S(this);
    }

    public C09P(Function1 function1, C0MR c0mr) {
        this.A01 = c0mr;
        this.A00 = function1;
    }
}
