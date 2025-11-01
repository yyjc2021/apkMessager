package p000X;

import android.content.Context;
import android.view.View;

/* loaded from: classes5.dex */
public final class AFr implements InterfaceC90334Jk {
    public final /* synthetic */ C49352Fl A00;

    public AFr(C49352Fl c49352Fl) {
        this.A00 = c49352Fl;
    }

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C188068td c188068td = new C188068td(AbstractC480329m.A01(this.A00));
        View view = new View(context);
        view.setBackground(c188068td);
        return view;
    }
}
