package p000X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Tbt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58742Tbt implements UC2 {
    public final /* synthetic */ Function1 A00;
    public final /* synthetic */ Function2 A01;

    public C58742Tbt(Function1 function1, Function2 function2) {
        this.A01 = function2;
        this.A00 = function1;
    }

    @Override // p000X.U9A
    public Object CsR(Object obj) {
        return this.A00.invoke(obj);
    }

    @Override // p000X.U9A
    public Object CtY(U62 u62, Object obj) {
        return this.A01.invoke(u62, obj);
    }
}
