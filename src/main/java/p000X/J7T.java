package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;

/* loaded from: classes8.dex */
public final class J7T {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public AtomicReference A03;
    public Function1 A04;

    public final void A00(BTQ btq) {
        this.A03.set(btq);
        Function1 function1 = this.A04;
        if (function1 != null) {
            function1.invoke(btq);
        }
    }
}
