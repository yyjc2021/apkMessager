package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* renamed from: X.5l5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C119925l5 implements InterfaceC09210Jk, InterfaceC17470kT {
    public final /* synthetic */ Function2 A00;

    @NeverInline
    public C119925l5(Function2 function2) {
        C24750yX.A0G(function2, 1);
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC17470kT
    public final /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        return this.A00.invoke(obj, interfaceC09350Kg);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC17470kT) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(this.A00, ((InterfaceC09210Jk) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
