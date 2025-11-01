package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.litho.BaseMountingView;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;

/* renamed from: X.2IX */
/* loaded from: classes2.dex */
public final class C2IX implements AnonymousClass488 {
    @Override // p000X.AnonymousClass488
    public float AVu(C2I1 c2i1) {
        C24750yX.A0G(c2i1, 0);
        return c2i1.A02.width();
    }

    @Override // p000X.AnonymousClass488
    public float AVv(Object obj) {
        int iWidth;
        C24750yX.A0G(obj, 0);
        if (obj instanceof View) {
            iWidth = ((View) obj).getWidth();
        } else {
            if (!(obj instanceof Drawable)) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Getting width from unsupported mount content: ", AnonymousClass001.A0k()));
            }
            iWidth = ((Drawable) obj).getBounds().width();
        }
        return iWidth;
    }

    @Override // p000X.AnonymousClass488
    public void Crq(Object obj) {
    }

    @Override // p000X.AnonymousClass488
    public void Cvl(Object obj, float f) {
        C24750yX.A0G(obj, 0);
        if (!(obj instanceof AbstractC65272xU)) {
            if (obj instanceof View) {
                View view = (View) obj;
                int left = view.getLeft();
                AbstractC50412Jx.A00(null, null, obj, left, view.getTop(), (int) (left + f), view.getBottom(), false);
                return;
            }
            if (!(obj instanceof Drawable)) {
                throw AnonymousClass001.A0q(AnonymousClass001.A0Z(obj, "Setting width on unsupported mount content: ", AnonymousClass001.A0k()));
            }
            Drawable drawable = (Drawable) obj;
            C2S2.A00(drawable, (int) f, drawable.getBounds().height());
            return;
        }
        if (obj instanceof InterfaceC75933eC) {
            BaseMountingView baseMountingView = (BaseMountingView) ((InterfaceC75933eC) obj);
            baseMountingView.A01 = (int) f;
            baseMountingView.requestLayout();
        } else {
            View view2 = (View) obj;
            int left2 = view2.getLeft();
            AbstractC50412Jx.A00(null, null, obj, left2, view2.getTop(), (int) (left2 + f), view2.getBottom(), false);
        }
        AbstractC65272xU abstractC65272xU = (AbstractC65272xU) obj;
        ArrayList arrayListA03 = C2IU.A03(abstractC65272xU);
        if (arrayListA03 != null) {
            int i = (int) f;
            int height = abstractC65272xU.getHeight();
            int size = arrayListA03.size();
            for (int i2 = 0; i2 < size; i2++) {
                C2S2.A00((Drawable) arrayListA03.get(i2), i, height);
            }
        }
    }

    @Override // p000X.AnonymousClass488
    public String getName() {
        return Property.ICON_TEXT_FIT_WIDTH;
    }
}
