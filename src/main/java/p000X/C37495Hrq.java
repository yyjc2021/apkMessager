package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import java.util.List;

/* renamed from: X.Hrq */
/* loaded from: classes8.dex */
public final class C37495Hrq extends C4K7 {
    public Context A00;
    public AbstractC38751IXo A01;

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        ComponentTree componentTree;
        LithoView lithoView = (LithoView) c44c.A0I;
        ViewGroup.LayoutParams layoutParams = lithoView.getLayoutParams();
        AbstractC38751IXo abstractC38751IXo = this.A01;
        int i2 = View.MeasureSpec.getMode(abstractC38751IXo.AeX(i)) == 0 ? -2 : -1;
        int i3 = View.MeasureSpec.getMode(abstractC38751IXo.A04(i)) != 0 ? -1 : -2;
        if (layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i3;
        } else {
            AbstractC36440HSv.A0y(lithoView, i2, i3);
        }
        synchronized (abstractC38751IXo) {
            componentTree = (ComponentTree) AbstractC07690Bw.A00(((KAH) abstractC38751IXo).A03.A00, i);
        }
        lithoView.A12(componentTree);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        List list = C44C.A0J;
        return new C37567Ht0(new LithoView(this.A00));
    }

    @Override // p000X.C4K7
    public int getItemCount() {
        return this.A01.A03();
    }
}
