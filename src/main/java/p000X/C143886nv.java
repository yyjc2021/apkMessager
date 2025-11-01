package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.6nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C143886nv {
    public final Function0 A00;
    public final Function0 A01;

    public C143886nv(Function0 function0, Function0 function02) {
        C24750yX.A0G(function0, 2);
        this.A00 = function0;
        this.A01 = function02;
    }

    @NeverInline
    public C199689cE A00() {
        Function0 function0 = this.A01;
        C24750yX.A0G(function0, 1);
        C199689cE c199689cE = new C199689cE();
        c199689cE.A00 = AnonymousClass016.A00(C0RG.A01, new C22462Am2(function0, 43));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c199689cE;
    }
}
