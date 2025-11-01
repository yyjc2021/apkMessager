package p000X;

import android.graphics.Rect;
import android.view.View;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kns, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43944Kns extends C0RQ implements Function1 {
    public static final C43944Kns A00 = new C43944Kns();

    public C43944Kns() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        View view;
        C2KF c2kf = (C2KF) obj;
        C24750yX.A0G(c2kf, 0);
        Object obj2 = c2kf.A00;
        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
            C0AH.A0H(view, C24750yX.A07(new Rect(0, 0, view.getWidth(), view.getHeight())));
        }
        return C0Es.A00;
    }
}
