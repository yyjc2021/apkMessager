package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kls, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43820Kls extends C0RQ implements Function1 {
    public static final C43820Kls A00 = new C43820Kls();

    public C43820Kls() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        View view;
        View viewFindViewWithTag;
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        AbstractC165637oT.A1C(c27632Cyy);
        Object parent = c27632Cyy.A00().getParent();
        if ((parent instanceof View) && (view = (View) parent) != null && (viewFindViewWithTag = view.findViewWithTag("fds_bottom_add_on")) != null) {
            c27632Cyy.A02().A02.setTraversalAfter(viewFindViewWithTag);
        }
        return C0Es.A00;
    }
}
