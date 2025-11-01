package p000X;

import android.content.Context;
import android.view.View;

/* loaded from: classes8.dex */
public final class I0F extends AbstractC42391K5t {

    /* renamed from: $t */
    public final int f2238$t;
    public final Object A00;

    public I0F(Object obj, int i) {
        this.f2238$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44231KtD
    public int B6c(View view, int i) {
        if (this.f2238$t != 0) {
            return ((C42553KBz) this.A00).A00;
        }
        C24750yX.A0G(view, 0);
        Context context = ((J4D) this.A00).A00;
        C24750yX.A0G(context, 0);
        int iA00 = i - C0CS.A00(context, 44.0f);
        return view.getMeasuredHeight() < iA00 ? view.getMeasuredHeight() : iA00;
    }
}
