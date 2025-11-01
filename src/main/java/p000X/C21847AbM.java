package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import kotlin.jvm.functions.Function3;

/* renamed from: X.AbM, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21847AbM extends C0RQ implements Function3 {
    public static final C21847AbM A00 = new C21847AbM();

    public C21847AbM() {
        super(3);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        C27429Cuw c27429Cuw = (C27429Cuw) obj;
        View view = (View) obj2;
        float fA00 = C18N.A00(obj3);
        C24750yX.A0I(c27429Cuw, view);
        Drawable background = view.getBackground();
        C24750yX.A0K(background, "null cannot be cast to non-null type com.facebook.xapp.messaging.media.progress.MediaProgressIndicatorDrawable");
        C188068td c188068td = (C188068td) background;
        if (c188068td.A00() != fA00) {
            if (c188068td instanceof C1729685v) {
                C1729685v c1729685v = (C1729685v) c188068td;
                c1729685v.setLevel((int) (10000.0f * fA00));
                C113475Ty c113475Ty = c1729685v.A00;
                c113475Ty.A06(fA00);
                c113475Ty.A02();
                c1729685v.invalidateSelf();
            } else {
                c188068td.A00 = fA00;
            }
            c188068td.invalidateSelf();
        }
        return c27429Cuw.A00(AZ4.A00);
    }
}
