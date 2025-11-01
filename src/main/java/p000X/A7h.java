package p000X;

import android.view.View;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public final class A7h implements View.OnClickListener {
    public final Function0 A00;
    public final /* synthetic */ C196529Nv A01;

    public A7h(C196529Nv c196529Nv, Function0 function0) {
        this.A01 = c196529Nv;
        this.A00 = function0;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iA09 = AbstractC165627oS.A09(view, 134976359);
        this.A00.invoke();
        C0DX.A0B(1817333009, iA09);
    }
}
