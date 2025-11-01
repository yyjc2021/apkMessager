package p000X;

import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Klu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43822Klu extends C0RQ implements Function1 {
    public static final C43822Klu A00 = new C43822Klu();

    public C43822Klu() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        View viewA0S;
        C27632Cyy c27632Cyy = (C27632Cyy) obj;
        AbstractC165637oT.A1C(c27632Cyy);
        c27632Cyy.A02().A02.setTraversalAfter((c27632Cyy.A00().getParent() == null || !(c27632Cyy.A00().getParent() instanceof View) || (viewA0S = AbstractC36438HSt.A0S(c27632Cyy.A00())) == null) ? null : viewA0S.findViewWithTag("fds_headline_text_component"));
        return null;
    }
}
