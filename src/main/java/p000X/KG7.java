package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class KG7 implements InterfaceC90334Jk {
    public static final KG7 A00 = new KG7();

    @Override // p000X.InterfaceC90334Jk
    public /* bridge */ /* synthetic */ Object A8C(Context context) {
        C24750yX.A0G(context, 0);
        C37320HnQ c37320HnQ = new C37320HnQ(context);
        c37320HnQ.A00 = AbstractC36435HSq.A0Y();
        c37320HnQ.setScaleType(ImageView.ScaleType.FIT_XY);
        Object obj = (C7n7) C1075053c.A01().AK9("primitive");
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        c37320HnQ.setImageDrawable((Drawable) obj);
        return c37320HnQ;
    }
}
