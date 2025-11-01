package p000X;

import android.view.MotionEvent;
import androidx.core.widget.NestedScrollView;
import kotlin.jvm.functions.Function2;

/* renamed from: X.KbV, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final /* synthetic */ class C43244KbV implements InterfaceC09210Jk, InterfaceC44262Ktj {
    public final /* synthetic */ Function2 A00;

    public C43244KbV(Function2 function2) {
        this.A00 = function2;
    }

    @Override // p000X.InterfaceC44262Ktj
    public final /* synthetic */ boolean C9k(MotionEvent motionEvent, NestedScrollView nestedScrollView) {
        return AnonymousClass001.A1U(this.A00.invoke(nestedScrollView, motionEvent));
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC44262Ktj) && (obj instanceof InterfaceC09210Jk)) {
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
