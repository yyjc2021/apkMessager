package p000X;

import androidx.lifecycle.Observer;
import kotlin.jvm.functions.Function1;

/* renamed from: X.6Wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C135526Wy implements InterfaceC09210Jk, Observer {
    public final /* synthetic */ Function1 A00;

    public C135526Wy(Function1 function1) {
        this.A00 = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof Observer) && (obj instanceof InterfaceC09210Jk)) {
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

    @Override // androidx.lifecycle.Observer
    public final /* synthetic */ void onChanged(Object obj) {
        this.A00.invoke(obj);
    }
}
