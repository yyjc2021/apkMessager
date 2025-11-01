package p000X;

import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class E4P extends C0RQ implements Function2 {
    public static final E4P A00 = new E4P();

    public E4P() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C46118Lqn c46118Lqn = (C46118Lqn) obj2;
        AbstractC22357AkI.A1P(c46118Lqn);
        C24075BZw c24075BZw = new C24075BZw();
        c24075BZw.A00 = c46118Lqn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24075BZw;
    }
}
