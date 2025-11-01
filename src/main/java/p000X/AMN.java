package p000X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import java.util.List;

/* loaded from: classes5.dex */
public final class AMN implements InterfaceC22278Aiy {
    public final GradientDrawable.Orientation A00;

    public AMN(GradientDrawable.Orientation orientation) {
        this.A00 = orientation;
    }

    @Override // p000X.InterfaceC22278Aiy
    public Drawable Aas(String str, List list, int i) {
        C24750yX.A0G(list, 2);
        if (list.isEmpty() || list.size() < 2) {
            return null;
        }
        return new GradientDrawable(this.A00, AbstractC12100Xa.A18(list));
    }

    public AMN() {
        this.A00 = GradientDrawable.Orientation.TOP_BOTTOM;
    }
}
