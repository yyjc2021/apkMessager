package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.PathShape;

/* renamed from: X.K7i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42432K7i implements InterfaceC162187iK {
    public PathShape A00;

    @Override // p000X.InterfaceC162187iK
    public Drawable AKA(Resources resources, C53F c53f, C4LQ c4lq) {
        if (!(c4lq instanceof C2D5)) {
            return null;
        }
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShaderFactory(new C5EO(((C2D5) c4lq).A04, null));
        shapeDrawable.setShape(this.A00);
        return shapeDrawable;
    }
}
