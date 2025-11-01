package p000X;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: X.54A, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54A implements InterfaceC162187iK {
    private final Drawable A00(Resources resources, C53F c53f, C2D5 c2d5) {
        Drawable c112675Pv;
        int i;
        C24750yX.A0G(c2d5, 1);
        C53V c53v = ((HTG) c53f).A05;
        JZA jza = ((HTG) c53f).A04;
        Boolean bool = true;
        if (bool.equals(c2d5.Anh().get("is_rounded")) && c53v != null && c53v.A02) {
            c112675Pv = (jza == null || jza.A01 <= 0.0f) ? new BitmapDrawable(resources, c2d5.A04) : new C37052Hhl(resources, c2d5.A04, jza);
        } else {
            Bitmap bitmap = c2d5.A04;
            C24750yX.A0C(bitmap);
            if (jza != null && jza.A01 > 0.0f) {
                c112675Pv = new C112675Pv(resources, bitmap, null, false);
                if (c53v == null) {
                    C112685Pw.A01(c112675Pv, jza);
                } else {
                    C112685Pw.A02(c112675Pv, jza, c53v);
                }
            } else if (c53v == null) {
                c112675Pv = new BitmapDrawable(resources, bitmap);
            } else {
                c112675Pv = new C112675Pv(resources, bitmap, null, false);
                C112685Pw.A02(c112675Pv, null, c53v);
            }
        }
        int i2 = c2d5.A02;
        return ((i2 == 0 || i2 == -1) && ((i = c2d5.A01) == 1 || i == 0)) ? c112675Pv : new Hz5(c112675Pv, i2, c2d5.A01);
    }

    @Override // p000X.InterfaceC162187iK
    public Drawable AKA(Resources resources, C53F c53f, C4LQ c4lq) {
        C24750yX.A0G(c4lq, 1);
        if (C2B6.A00().Bc3()) {
            C2B6.A03("BitmapDrawableFactory#createDrawable");
            try {
                drawableA00 = c4lq instanceof C2D5 ? A00(resources, c53f, (C2D5) c4lq) : null;
            } finally {
                C2B6.A02();
            }
        } else if (c4lq instanceof C2D5) {
            return A00(resources, c53f, (C2D5) c4lq);
        }
        return drawableA00;
    }
}
