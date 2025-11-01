package p000X;

import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0K9, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0K9 extends C0Mp {
    public static final C07990De A0C(final Iterator it) {
        C24750yX.A0G(it, 0);
        return new C07990De(new C0MR() { // from class: X.0of
            @Override // p000X.C0MR
            public Iterator iterator() {
                return it;
            }
        });
    }

    public static final C0MR A0D(final Object obj, Function1 function1) {
        return obj == null ? C21100r6.A00 : new C07980Dd(new Function0() { // from class: X.0pM
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return obj;
            }
        }, function1);
    }
}
