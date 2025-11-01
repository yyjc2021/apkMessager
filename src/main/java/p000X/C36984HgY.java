package p000X;

import android.view.View;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.HgY */
/* loaded from: classes8.dex */
public final class C36984HgY extends AbstractC36634Haj {
    public final boolean A00;

    @NeverInline
    public C36984HgY(C118825ig c118825ig) {
        super(c118825ig);
        this.A00 = !HYL.A0A(c118825ig);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        View view = (View) obj;
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
        view.setRotation(0.0f);
        view.setAlpha(1.0f);
    }
}
