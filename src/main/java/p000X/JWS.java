package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JWS {
    public C26736Cij A00;
    public String A01;
    public Function1 A02;

    public JWS(String str, Function1 function1) {
        C24750yX.A0G(function1, 2);
        this.A01 = str;
        this.A02 = function1;
        this.A00 = new C26736Cij();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public final C49332Fj A00() {
        C26736Cij c26736Cij = this.A00;
        return AbstractC165607oQ.A0b(new C29972E3n(24, AbstractC165607oQ.A0P(), this.A02, c26736Cij));
    }
}
