package p000X;

import android.graphics.Rect;
import android.view.WindowInsets;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;

/* renamed from: X.0VX, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0VX extends AbstractC09330Kc {
    public static Constructor A02;
    public static Field A03;
    public static boolean A04;
    public static boolean A05;
    public WindowInsets A00;
    public C0PO A01;

    @Override // p000X.AbstractC09330Kc
    public C0A1 A00() {
        if (super.A00 != null) {
            A01();
        }
        C0A1 c0a1A01 = C0A1.A01(null, this.A00);
        C0PO[] c0poArr = super.A00;
        C08290Eo c08290Eo = c0a1A01.A00;
        c08290Eo.A0H(c0poArr);
        c08290Eo.A09(this.A01);
        return c0a1A01;
    }

    @Override // p000X.AbstractC09330Kc
    public void A06(C0PO c0po) {
        WindowInsets windowInsets = this.A00;
        if (windowInsets != null) {
            this.A00 = windowInsets.replaceSystemWindowInsets(c0po.A01, c0po.A03, c0po.A02, c0po.A00);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0VX() {
        WindowInsets windowInsets;
        WindowInsets windowInsets2;
        if (!A05) {
            try {
                A03 = WindowInsets.class.getDeclaredField("CONSUMED");
            } catch (ReflectiveOperationException unused) {
            }
            A05 = true;
        }
        Field field = A03;
        WindowInsets windowInsets3 = null;
        if (field != null) {
            try {
                windowInsets = (WindowInsets) field.get(null);
            } catch (ReflectiveOperationException unused2) {
            }
            if (windowInsets != null) {
                windowInsets2 = new WindowInsets(windowInsets);
            } else {
                if (!A04) {
                    try {
                        A02 = WindowInsets.class.getConstructor(Rect.class);
                    } catch (ReflectiveOperationException unused3) {
                    }
                    A04 = true;
                }
                Constructor constructor = A02;
                if (constructor != null) {
                    try {
                        windowInsets2 = (WindowInsets) constructor.newInstance(new Rect());
                    } catch (ReflectiveOperationException unused4) {
                    }
                }
            }
            windowInsets3 = windowInsets2;
        }
        this.A00 = windowInsets3;
    }

    @Override // p000X.AbstractC09330Kc
    public void A05(C0PO c0po) {
        this.A01 = c0po;
    }
}
