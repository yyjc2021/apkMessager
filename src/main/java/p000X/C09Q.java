package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* renamed from: X.09Q */
/* loaded from: classes.dex */
public final class C09Q implements C0MR {
    public final Function1 A00;
    public final C0MR A01;
    public final boolean A02;

    @Override // p000X.C0MR
    public Iterator iterator() {
        return new C09R(this);
    }

    public C09Q(Function1 function1, C0MR c0mr, boolean z) {
        this.A01 = c0mr;
        this.A02 = z;
        this.A00 = function1;
    }
}
