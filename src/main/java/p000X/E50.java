package p000X;

import android.view.View;
import kotlin.jvm.functions.Function3;

/* loaded from: classes6.dex */
public final class E50 extends C0RQ implements Function3 {
    public static final E50 A00 = new E50();

    public E50() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C27429Cuw c27429Cuw = (C27429Cuw) obj;
        View view = (View) obj2;
        float fA00 = C18N.A00(obj3);
        C24750yX.A0I(c27429Cuw, view);
        view.setAlpha(fA00);
        return c27429Cuw.A00(new C22462Am2(view, 40));
    }
}
