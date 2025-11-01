package p000X;

import android.view.View;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KbW */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43245KbW implements InterfaceC09210Jk, InterfaceC44629Kzn {
    public final /* synthetic */ Function2 A00;

    public C43245KbW(Function2 function2) {
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC44629Kzn
    public final /* synthetic */ void CS0(View view, int i) {
        this.A00.invoke(view, Integer.valueOf(i));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44629Kzn) && (obj instanceof InterfaceC09210Jk)) {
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
}
