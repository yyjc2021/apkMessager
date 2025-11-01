package p000X;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* renamed from: X.54Q, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C54Q implements InterfaceC163537kc {
    public final Resources A00;
    public final InterfaceC163537kc A01;

    public C54Q(Resources resources, InterfaceC163537kc interfaceC163537kc) {
        this.A00 = resources;
        this.A01 = interfaceC163537kc;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
    @Override // p000X.InterfaceC163537kc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Drawable AK8(C4LQ c4lq) {
        Drawable drawableAK8;
        try {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("DefaultDrawableFactory#createDrawable");
            }
            if (c4lq instanceof C2D5) {
                C2D5 c2d5 = (C2D5) c4lq;
                BitmapDrawable bitmapDrawable = new BitmapDrawable(this.A00, c2d5.A04);
                int i = c2d5.A02;
                if (i != 0) {
                    boolean z = i != -1;
                    if (!z) {
                        int i2 = c2d5.A01;
                        boolean z2 = true;
                        if (i2 == 1 || i2 == 0) {
                            z2 = false;
                        }
                        if (!z2) {
                            if (C2B6.A00().Bc3()) {
                                C2B6.A02();
                            }
                            return bitmapDrawable;
                        }
                    }
                    Matrix matrix = C111655Li.A03;
                    drawableAK8 = new Hz5(bitmapDrawable, i, c2d5.A01);
                }
            } else {
                InterfaceC163537kc interfaceC163537kc = this.A01;
                if (interfaceC163537kc == null || !interfaceC163537kc.DEH(c4lq)) {
                    C2B6.A01();
                    return null;
                }
                drawableAK8 = interfaceC163537kc.AK8(c4lq);
            }
            if (C2B6.A00().Bc3()) {
                C2B6.A02();
            }
            return drawableAK8;
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    @Override // p000X.InterfaceC163537kc
    public boolean DEH(C4LQ c4lq) {
        return true;
    }
}
