package p000X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2Fq */
/* loaded from: classes2.dex */
public final class C49402Fq {
    public final long A00;
    public final C4E5 A01;
    public final C49462Fx A02;
    public final Function0 A03;
    public final Function1 A04;

    public C49402Fq(C4E5 c4e5, Function0 function0, Function1 function1, long j) {
        this.A00 = j;
        this.A03 = function0;
        this.A01 = c4e5;
        this.A04 = function1;
        C49412Fr c49412Fr = new C49412Fr();
        function1.invoke(c49412Fr);
        this.A02 = new C49462Fx(this, c4e5.B9e(), c49412Fr.A02, c49412Fr.A01);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C49402Fq(C4E5 c4e5, Function1 function1, long j) {
        this(c4e5, null, function1, j);
        C24750yX.A0G(c4e5, 2);
    }
}
