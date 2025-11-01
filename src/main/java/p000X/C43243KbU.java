package p000X;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KbU, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43243KbU implements InterfaceC09210Jk, InterfaceC118555i8 {
    public final /* synthetic */ Function2 A00;

    public C43243KbU(Function2 function2) {
        C24750yX.A0G(function2, 1);
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC118555i8
    public final /* synthetic */ EnumC140496hk C9o(MotionEvent motionEvent, RecyclerView recyclerView) {
        return (EnumC140496hk) this.A00.invoke(recyclerView, motionEvent);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC118555i8) && (obj instanceof InterfaceC09210Jk)) {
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
