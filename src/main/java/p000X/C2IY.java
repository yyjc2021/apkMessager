package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.BaseMountingView;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;

/* renamed from: X.2IY */
/* loaded from: classes2.dex */
public final class C2IY implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        return c2i1.A02.height();
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        int iHeight;
        C24750yX.A0G(obj, 0);
        if (obj instanceof View) {
            iHeight = ((View) obj).getHeight();
        } else {
            if (!(obj instanceof Drawable)) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Getting height from unsupported mount content: ", AnonymousClass001.A0k()));
            }
            iHeight = ((Drawable) obj).getBounds().height();
        }
        return iHeight;
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof AbstractC65272xU)) {
            if (!(obj instanceof View)) {
                if (!(obj instanceof Drawable)) {
                    throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Setting height on unsupported mount content: ", AnonymousClass001.A0k()));
                }
                Drawable drawable = (Drawable) obj;
                C2S2.A00(drawable, drawable.getBounds().width(), (int) f);
                return;
            }
            View view = (View) obj;
            int top = view.getTop();
            AbstractC50412Jx.A00(null, null, obj, view.getLeft(), top, view.getRight(), (int) (top + f), false);
            return;
        }
        if (obj instanceof InterfaceC75933eC) {
            BaseMountingView baseMountingView = (BaseMountingView) ((InterfaceC75933eC) obj);
            baseMountingView.A00 = (int) f;
            baseMountingView.requestLayout();
        } else {
            View view2 = (View) obj;
            int top2 = view2.getTop();
            AbstractC50412Jx.A00(null, null, obj, view2.getLeft(), top2, view2.getRight(), (int) (top2 + f), false);
        }
        AbstractC65272xU abstractC65272xU = (AbstractC65272xU) obj;
        ArrayList arrayListA03 = C2IU.A03(abstractC65272xU);
        if (arrayListA03 != null) {
            int width = abstractC65272xU.getWidth();
            int i = (int) f;
            int size = arrayListA03.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2S2.A00((Drawable) arrayListA03.get(i2), width, i);
            }
        }
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return Property.ICON_TEXT_FIT_HEIGHT;
    }
}
