package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: X.Ts4, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59545Ts4 implements UA1 {
    public Context A00;
    public C56373S3s A01;
    public C56373S3s A02;

    @Override // p000X.UA1
    public Drawable APt(Context context, int i) {
        Drawable drawableNewDrawable;
        C24750yX.A0G(context, 0);
        if (context != this.A00) {
            return context.getDrawable(i);
        }
        C56373S3s c56373S3s = this.A01;
        Drawable.ConstantState constantState = (Drawable.ConstantState) c56373S3s.A02(i);
        if (constantState != null && (drawableNewDrawable = constantState.newDrawable(context.getResources())) != null) {
            return drawableNewDrawable;
        }
        Drawable drawable = context.getDrawable(i);
        if (drawable != null) {
            c56373S3s.A06(i, drawable.getConstantState());
        }
        return drawable;
    }

    @Override // p000X.UA1
    public String DDg(Context context, int i) {
        C24750yX.A0G(context, 0);
        if (context != this.A00) {
            String string = context.getString(i);
            C24750yX.A0F(string);
            return string;
        }
        C56373S3s c56373S3s = this.A02;
        Object objA02 = c56373S3s.A02(i);
        if (objA02 == null) {
            objA02 = C18N.A0t(context, i);
            c56373S3s.A06(i, objA02);
        }
        return (String) objA02;
    }
}
