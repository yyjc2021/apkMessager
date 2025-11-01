package p000X;

import android.graphics.Rect;
import android.hardware.camera2.params.MeteringRectangle;
import android.os.Handler;
import android.os.Looper;
import java.util.List;
import java.util.Locale;

/* renamed from: X.Qmo */
/* loaded from: classes10.dex */
public final class C54040Qmo {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public Rect A04;
    public Rect A05;
    public C51801P3g A06;
    public C51802P3h A07;
    public QYE A08;
    public List A09;
    public List A0A;
    public boolean A0B;
    public MeteringRectangle[] A0C;
    public MeteringRectangle[] A0D;
    public final C8F9 A0F = AbstractC50863Ofy.A0U();
    public final Handler A0E = new Handler(Looper.getMainLooper(), new C54133Qpw(this, 1));

    /* JADX WARN: Removed duplicated region for block: B:42:0x0009  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static float A00(float f, float f2, float f3, float f4, float f5) {
        boolean z;
        boolean z2;
        String str;
        String str2;
        if (f3 >= f2) {
            z = f5 < f4;
        }
        if (f3 == f2) {
            z2 = f5 != f4;
        }
        if (!z && !z2) {
            return (f4 == f5 || f <= f2) ? f4 : f >= f3 ? f5 : (((f - f2) / (f3 - f2)) * (f5 - f4)) + f4;
        }
        if (z) {
            str = "invalid range bounds";
            str2 = z2 ? " & " : "";
            AbstractC54007Qlg.A02("Camera2Device", String.format(Locale.US, "Projecting zoom value %.3f from [%.2f, %.2f] to [%.2f, %.2f] failed - %s", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), AbstractC10760Rg.A0k(str, str2, str)));
            return 0.0f;
        }
        str = "";
        str2 = "";
        String str3 = z2 ? "zero source range" : "";
        AbstractC54007Qlg.A02("Camera2Device", String.format(Locale.US, "Projecting zoom value %.3f from [%.2f, %.2f] to [%.2f, %.2f] failed - %s", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f5), AbstractC10760Rg.A0k(str, str2, str3)));
        return 0.0f;
    }

    public static float A01(C54040Qmo c54040Qmo, float f) {
        float fA02;
        float fA022;
        List list = c54040Qmo.A0A;
        List list2 = c54040Qmo.A09;
        if (list == null || list2 == null) {
            return 0.0f;
        }
        float fA00 = A00(f, -1.0f, 1.0f, c54040Qmo.A03, c54040Qmo.A02);
        double d = fA00;
        int iFloor = (int) Math.floor(d);
        int iCeil = (int) Math.ceil(d);
        if (fA00 >= 0.0f) {
            fA02 = AbstractC50864Ofz.A02(list, iFloor) / 100.0f;
            fA022 = AbstractC50864Ofz.A02(list, iCeil);
        } else {
            fA02 = AbstractC50864Ofz.A02(list2, -iFloor) / 100.0f;
            fA022 = AbstractC50864Ofz.A02(list2, -iCeil);
        }
        return A00(fA00, iFloor, iCeil, fA02, fA022 / 100.0f);
    }

    public static void A02(Rect rect, Rect rect2, float f) {
        int iWidth = rect.width();
        int iHeight = rect.height();
        double d = f * 2.0d;
        int i = (int) (iWidth / d);
        int i2 = (int) (iHeight / d);
        int i3 = iWidth / 2;
        int i4 = iHeight / 2;
        rect2.set(i3 - i, i4 - i2, i3 + i, i4 + i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C54040Qmo c54040Qmo, float f, boolean z) {
        int i;
        QYE qye = c54040Qmo.A08;
        C51801P3g c51801P3g = c54040Qmo.A06;
        C51802P3h c51802P3h = c54040Qmo.A07;
        Rect rect = c54040Qmo.A05;
        Rect rect2 = c54040Qmo.A04;
        List list = c54040Qmo.A0A;
        if (c51801P3g == null || c51802P3h == null || qye == null || list == null || ((c54040Qmo.A0B && c54040Qmo.A09 == null) || rect2 == null || rect == null)) {
            return false;
        }
        if (!z && AbstractC165607oQ.A01(f, c54040Qmo.A05()) < c54040Qmo.A00) {
            return false;
        }
        float fA05 = c54040Qmo.A05();
        float f2 = c54040Qmo.A01;
        if (f < f2 && fA05 >= f2) {
            i = 1;
        } else if (f >= f2) {
            i = 2;
            if (fA05 >= f2) {
                i = 0;
            }
        }
        int iA00 = (int) A00(f, -1.0f, 1.0f, 0.0f, list.size() - 1);
        AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A12, Integer.valueOf(iA00));
        AbstractC53851QhI.A02(c51802P3h, AbstractC53883Qhv.A0u, Float.valueOf(f));
        if (!c54040Qmo.A0B) {
            A02(rect, rect2, A01(c54040Qmo, f));
            return true;
        }
        if (!z) {
            Handler handler = c54040Qmo.A0E;
            handler.sendMessage(handler.obtainMessage(1, iA00, 1, Integer.valueOf(i)));
        }
        return true;
    }

    public static MeteringRectangle[] A04(C54040Qmo c54040Qmo, MeteringRectangle[] meteringRectangleArr) {
        QYE qye = c54040Qmo.A08;
        C51801P3g c51801P3g = c54040Qmo.A06;
        Rect rect = c54040Qmo.A04;
        if (qye == null || !c54040Qmo.A0B) {
            if (c51801P3g == null || rect == null) {
                throw AnonymousClass001.A0P("Creating Metering Rects for zoom with mCameraSettings or mCropRectangle null.");
            }
            if (AbstractC50865Og0.A0D(AbstractC53883Qhv.A12, c51801P3g) != 0) {
                return new MeteringRectangle[]{new MeteringRectangle(new Rect(0, 0, rect.width(), rect.height()), 0)};
            }
        }
        return meteringRectangleArr;
    }

    public float A05() {
        C51801P3g c51801P3g = this.A06;
        if (c51801P3g == null) {
            return -1.0f;
        }
        return C18N.A00(AbstractC50863Ofy.A0l(AbstractC53883Qhv.A0u, c51801P3g));
    }

    public int A06() {
        C51801P3g c51801P3g = this.A06;
        if (c51801P3g == null) {
            return 0;
        }
        return AbstractC50865Og0.A0D(AbstractC53883Qhv.A12, c51801P3g);
    }

    public Rect A07(Rect rect) {
        Rect rect2 = this.A05;
        Rect rect3 = this.A04;
        if (rect2 == null || rect3 == null) {
            return rect;
        }
        float fWidth = rect3.width() / rect2.width();
        float fHeight = rect3.height() / rect2.height();
        int iWidth = (rect2.width() - rect3.width()) / 2;
        int iCenterX = (int) ((rect.centerX() * fWidth) + iWidth);
        int iCenterY = (int) ((rect.centerY() * fHeight) + ((rect2.height() - rect3.height()) / 2));
        Rect rect4 = new Rect(iCenterX, iCenterY, iCenterX, iCenterY);
        rect4.inset((-rect.width()) / 2, (-rect.height()) / 2);
        return rect4;
    }
}
