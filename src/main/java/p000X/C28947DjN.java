package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DjN, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28947DjN implements InterfaceC09210Jk, UBW {
    public final /* synthetic */ Function1 A00;

    public C28947DjN(Function1 function1) {
        C24750yX.A0G(function1, 1);
        this.A00 = function1;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof UBW) && (obj instanceof InterfaceC09210Jk)) {
            return AbstractC22358AkJ.A1b(obj, this.A00);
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

    @Override // p000X.UBW
    public final /* synthetic */ void onClick(View view) {
        this.A00.invoke(view);
    }
}
