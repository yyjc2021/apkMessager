package p000X;

import kotlin.jvm.functions.Function1;

/* renamed from: X.8zA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C191128zA implements C8US, InterfaceC21885Ac4, InterfaceC09210Jk {

    /* renamed from: $t */
    public final int f594$t;
    public final Object A00;

    public C191128zA(Function1 function1, int i) {
        this.f594$t = i;
        C24750yX.A0G(function1, 1);
        this.A00 = function1;
    }

    @Override // p000X.C8US
    public final /* synthetic */ void BUh(C80023nd c80023nd) {
        ((Function1) this.A00).invoke(c80023nd);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C8US) && (obj instanceof InterfaceC09210Jk)) {
            return C24750yX.areEqual(this.A00, ((InterfaceC09210Jk) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // p000X.InterfaceC09210Jk
    public final C0RO getFunctionDelegate() {
        return (C0RO) this.A00;
    }

    public final int hashCode() {
        return this.A00.hashCode();
    }
}
