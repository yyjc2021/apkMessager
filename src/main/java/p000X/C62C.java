package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.62C */
/* loaded from: classes4.dex */
public abstract class C62C {
    public static final void A00(View view, C45441zC c45441zC, int i) {
        switch (i) {
            case 1:
                view.setAlpha(((Number) c45441zC.A00).floatValue());
                break;
            case 2:
                view.setTranslationX(((Number) c45441zC.A00).floatValue());
                break;
            case 3:
                view.setTranslationY(((Number) c45441zC.A00).floatValue());
                break;
            case 4:
                view.setTranslationZ(C18N.A00(c45441zC.A00));
                break;
            case 5:
                view.setScaleX(((Number) c45441zC.A00).floatValue());
                break;
            case 6:
                view.setScaleY(((Number) c45441zC.A00).floatValue());
                break;
            case 7:
                view.setElevation(((Number) c45441zC.A00).floatValue());
                break;
            case 8:
                view.setBackgroundColor(AnonymousClass001.A01(c45441zC.A00));
                break;
            case 9:
                view.setRotation(((Number) c45441zC.A00).floatValue());
                break;
            case 10:
                view.setRotationX(C18N.A00(c45441zC.A00));
                break;
            case 11:
                view.setRotationY(C18N.A00(c45441zC.A00));
                break;
            case 12:
                view.setBackground((Drawable) c45441zC.A00);
                break;
            case 13:
                view.setForeground(new C480229l(AnonymousClass001.A01(c45441zC.A00)));
                break;
        }
    }
}
