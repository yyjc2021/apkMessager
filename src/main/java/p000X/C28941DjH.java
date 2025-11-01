package p000X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;

/* renamed from: X.DjH */
/* loaded from: classes6.dex */
public final /* synthetic */ class C28941DjH implements InterfaceC09210Jk {
    public final /* synthetic */ Function1 A00;

    public C28941DjH(Function1 function1) {
        this.A00 = function1;
    }

    public final /* synthetic */ void A00(RecyclerView recyclerView) {
        this.A00.invoke(recyclerView);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof C28941DjH) && (obj instanceof InterfaceC09210Jk)) {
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
