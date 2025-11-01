package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class HWS {
    public C127185yz A00;
    public final Resources A01;
    public final Drawable A02;
    public final HTj A03;
    public final C111655Li A04;
    public final HWU A05;

    public HWS(HWR hwr) {
        int size;
        ColorDrawable colorDrawableA06 = AbstractC22352AkD.A06(0);
        this.A02 = colorDrawableA06;
        if (C2B6.A04()) {
            C2B6.A03("GenericDraweeHierarchy()");
        }
        this.A01 = hwr.A02;
        this.A00 = hwr.A0E;
        C111655Li c111655Li = new C111655Li(colorDrawableA06);
        this.A04 = c111655Li;
        List list = hwr.A0F;
        int i = 1;
        int i2 = ((list == null || (size = list.size()) == 0) ? 1 : size) + (AnonymousClass001.A1S(hwr.A06) ? 1 : 0);
        Drawable[] drawableArr = new Drawable[i2 + 6];
        drawableArr[0] = A00(hwr.A03, null, this);
        drawableArr[1] = A00(hwr.A05, hwr.A0B, this);
        InterfaceC84623wX interfaceC84623wX = hwr.A09;
        c111655Li.setColorFilter(null);
        drawableArr[2] = HWT.A02(c111655Li, interfaceC84623wX);
        drawableArr[3] = A00(hwr.A07, hwr.A0C, this);
        drawableArr[4] = A00(hwr.A08, hwr.A0D, this);
        drawableArr[5] = A00(hwr.A04, hwr.A0A, this);
        if (i2 > 0) {
            List list2 = hwr.A0F;
            if (list2 != null) {
                Iterator it = list2.iterator();
                i = 0;
                while (it.hasNext()) {
                    drawableArr[i + 6] = A00((Drawable) it.next(), null, this);
                    i++;
                }
            }
            Drawable drawable = hwr.A06;
            if (drawable != null) {
                drawableArr[i + 6] = A00(drawable, null, this);
            }
        }
        HTj hTj = new HTj(drawableArr, 2);
        this.A03 = hTj;
        hTj.A01 = hwr.A01;
        if (hTj.A03 == 1) {
            hTj.A03 = 0;
        }
        HWU hwu = new HWU(HWT.A03(hTj, this.A00));
        hwu.A00 = null;
        this.A05 = hwu;
        hwu.mutate();
        A04(this);
        if (C2B6.A04()) {
            C2B6.A02();
        }
    }

    public static Drawable A00(Drawable drawable, InterfaceC84623wX interfaceC84623wX, HWS hws) {
        return HWT.A02(HWT.A01(hws.A01, drawable, hws.A00), interfaceC84623wX);
    }

    public static InterfaceC111635Lg A01(HWS hws, int i) {
        HTj hTj = hws.A03;
        C0CO.A01(Boolean.valueOf(C18O.A1S(i)));
        InterfaceC111635Lg[] interfaceC111635LgArr = ((HTi) hTj).A05;
        C0CO.A01(Boolean.valueOf(i < interfaceC111635LgArr.length));
        if (interfaceC111635LgArr[i] == null) {
            interfaceC111635LgArr[i] = new K5L(hTj, i);
        }
        InterfaceC111635Lg interfaceC111635Lg = interfaceC111635LgArr[i];
        interfaceC111635Lg.AkZ();
        return interfaceC111635Lg.AkZ() instanceof C111675Lk ? (C111655Li) interfaceC111635Lg.AkZ() : interfaceC111635Lg;
    }

    private void A02(int i) {
        HTj hTj = this.A03;
        hTj.A03 = 0;
        hTj.A0A[i] = false;
        hTj.invalidateSelf();
    }

    public static void A03(HWS hws) {
        hws.A02(1);
        hws.A02(2);
        hws.A02(3);
        hws.A02(4);
        hws.A02(5);
    }

    public static void A04(HWS hws) {
        HTj hTj = hws.A03;
        if (hTj != null) {
            hTj.A02++;
            hTj.A03 = 0;
            Arrays.fill(hTj.A0A, true);
            hTj.invalidateSelf();
            A03(hws);
            A06(hws, 1);
            hTj.A05();
            hTj.A04();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void A05(HWS hws, float f) {
        Drawable drawableA02 = hws.A03.A02(3);
        if (drawableA02 != 0) {
            boolean z = drawableA02 instanceof Animatable;
            if (f >= 0.999f) {
                if (z) {
                    ((Animatable) drawableA02).stop();
                }
                hws.A02(3);
            } else {
                if (z) {
                    ((Animatable) drawableA02).start();
                }
                A06(hws, 3);
            }
            drawableA02.setLevel(AbstractC36435HSq.A0A(f, 10000.0f));
        }
    }

    public static void A06(HWS hws, int i) {
        HTj hTj = hws.A03;
        hTj.A03 = 0;
        hTj.A0A[i] = true;
        hTj.invalidateSelf();
    }

    public void A07(Drawable drawable, float f, boolean z) {
        Drawable drawableA01 = HWT.A01(this.A01, drawable, this.A00);
        drawableA01.mutate();
        this.A04.A03(drawableA01);
        HTj hTj = this.A03;
        hTj.A02++;
        A03(this);
        A06(this, 2);
        A05(this, f);
        if (z) {
            hTj.A05();
        }
        hTj.A04();
    }
}
