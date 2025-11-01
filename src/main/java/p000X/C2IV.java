package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.2IV */
/* loaded from: classes2.dex */
public final class C2IV implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        return c2i1.A02.left;
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        C24750yX.A0G(obj, 0);
        if ((obj instanceof AbstractC65272xU) && (obj instanceof InterfaceC75933eC)) {
            return ((View) obj).getX();
        }
        if (obj instanceof View) {
            return C2IU.A00((View) obj, true);
        }
        if (!(obj instanceof Drawable)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Getting X from unsupported mount content: ", AnonymousClass001.A0k()));
        }
        return r3.getBounds().left + C2IU.A00(C2IU.A01((Drawable) obj), true);
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
        C24750yX.A0G(obj, 0);
        if (obj instanceof View) {
            ((View) obj).setTranslationX(0.0f);
        }
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        View view;
        C24750yX.A0G(obj, 0);
        if ((obj instanceof AbstractC65272xU) && (obj instanceof InterfaceC75933eC)) {
            view = (View) obj;
        } else {
            if (!(obj instanceof View)) {
                if (!(obj instanceof Drawable)) {
                    throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Setting X on unsupported mount content: ", AnonymousClass001.A0k()));
                }
                Drawable drawable = (Drawable) obj;
                int iA00 = (int) (f - C2IU.A00(C2IU.A01(drawable), true));
                int i = drawable.getBounds().top;
                Rect bounds = drawable.getBounds();
                C24750yX.A0C(bounds);
                drawable.setBounds(iA00, i, bounds.width() + iA00, bounds.height() + i);
                return;
            }
            view = (View) obj;
            Object parent = view.getParent();
            f -= C2IU.A00(parent instanceof View ? (View) parent : null, true);
        }
        view.setX(f);
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return "x";
    }
}
