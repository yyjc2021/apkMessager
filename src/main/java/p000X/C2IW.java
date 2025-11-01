package p000X;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.2IW */
/* loaded from: classes2.dex */
public final class C2IW implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        return c2i1.A02.top;
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        C24750yX.A0G(obj, 0);
        if ((obj instanceof AbstractC65272xU) && (obj instanceof InterfaceC75933eC)) {
            return ((View) obj).getY();
        }
        if (obj instanceof View) {
            return C2IU.A00((View) obj, false);
        }
        if (!(obj instanceof Drawable)) {
            throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Getting Y from unsupported mount content: ", AnonymousClass001.A0k()));
        }
        return r3.getBounds().top + C2IU.A00(C2IU.A01((Drawable) obj), false);
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
        C24750yX.A0G(obj, 0);
        if (obj instanceof View) {
            ((View) obj).setTranslationY(0.0f);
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
                    throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Setting Y on unsupported mount content: ", AnonymousClass001.A0k()));
                }
                Drawable drawable = (Drawable) obj;
                float fA00 = C2IU.A00(C2IU.A01(drawable), false);
                int i = drawable.getBounds().left;
                int i2 = (int) (f - fA00);
                Rect bounds = drawable.getBounds();
                C24750yX.A0C(bounds);
                drawable.setBounds(i, i2, bounds.width() + i, bounds.height() + i2);
                return;
            }
            view = (View) obj;
            Object parent = view.getParent();
            f -= C2IU.A00(parent instanceof View ? (View) parent : null, false);
        }
        view.setY(f);
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return "y";
    }
}
