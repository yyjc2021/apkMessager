package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.Jms, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41747Jms {
    public Context A00;
    public C273418w A01;
    public C273418w A02;

    public static final int A00(int i, float f) {
        double dRed = Color.red(i) / 255.0d;
        double dGreen = Color.green(i) / 255.0d;
        double dBlue = Color.blue(i) / 255.0d;
        double d = (0.299d * dRed) + (0.587d * dGreen) + (0.114d * dBlue);
        double dMax = Math.max(dRed, Math.max(dGreen, dBlue));
        if (d <= 0.6d && dMax <= 0.5d) {
            return i;
        }
        float[] fArr = new float[3];
        Color.colorToHSV(i, fArr);
        float f2 = fArr[0];
        float f3 = fArr[1];
        float f4 = fArr[2];
        double dA00 = AbstractC066207a.A00(Math.max((d - 0.6d) / (1.0d - 0.6d), (dMax - 0.5d) / (1.0d - 0.5d)), 0.0d, 1.0d);
        float f5 = f4 * ((float) (1.0d - (f * dA00)));
        if (f3 > 0.7d) {
            f3 *= (float) (1.0d - (dA00 * 0.2d));
        }
        if (f5 >= 0.8d || dMax >= 0.9d) {
            f5 *= 0.95f;
        }
        return Color.HSVToColor(new float[]{f2, f3, f5});
    }

    public static final boolean A01(int i, int i2) {
        return (Math.pow((double) (Color.red(i) - Color.red(i2)), 2.0d) + Math.pow((double) (Color.green(i) - Color.green(i2)), 2.0d)) + Math.pow((double) (Color.blue(i) - Color.blue(i2)), 2.0d) < 0.009999999776482582d;
    }

    public final JSW A02(Bitmap bitmap, int i, boolean z) {
        JSW jsw;
        C24750yX.A0G(bitmap, 0);
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            C18960nH.A0N("InspirationMediaBackgroundGenerator", "Cannot extract colors from bitmap of [width = %s, height = %s]", AnonymousClass001.A1a(Integer.valueOf(bitmap.getWidth()), bitmap.getHeight()));
            return new JSW(i, i, 0, 0);
        }
        AbstractC93754aD.A14(this.A00);
        try {
            C34057G2i c34057G2i = (C34057G2i) AbstractC272018e.A05(99113);
            HZR hzr = new HZR(bitmap);
            hzr.A01(0, 0, bitmap.getWidth(), (int) (bitmap.getHeight() * 0.05f));
            HZS hzsA00 = hzr.A00();
            HZR hzr2 = new HZR(bitmap);
            hzr2.A01(0, (int) (bitmap.getHeight() * 0.95f), bitmap.getWidth(), bitmap.getHeight());
            HZS hzsA002 = hzr2.A00();
            if (C18N.A1X(c34057G2i.A00, 72342251586920972L)) {
                HZR hzr3 = new HZR(bitmap);
                hzr3.A01(0, 0, (int) (bitmap.getWidth() * 0.05f), bitmap.getHeight());
                HZS hzsA003 = hzr3.A00();
                HZR hzr4 = new HZR(bitmap);
                hzr4.A01((int) (bitmap.getWidth() * 0.95f), 0, bitmap.getWidth(), bitmap.getHeight());
                HZS hzsA004 = hzr4.A00();
                int i2 = i;
                C41791Jne c41791Jne = hzsA00.A01;
                if (c41791Jne != null) {
                    i2 = c41791Jne.A05;
                }
                int i3 = i;
                C41791Jne c41791Jne2 = hzsA002.A01;
                if (c41791Jne2 != null) {
                    i3 = c41791Jne2.A05;
                }
                int i4 = i;
                C41791Jne c41791Jne3 = hzsA003.A01;
                if (c41791Jne3 != null) {
                    i4 = c41791Jne3.A05;
                }
                int i5 = i;
                C41791Jne c41791Jne4 = hzsA004.A01;
                if (c41791Jne4 != null) {
                    i5 = c41791Jne4.A05;
                }
                jsw = new JSW(i2, i3, i4, i5);
            } else {
                int i6 = i;
                C41791Jne c41791Jne5 = hzsA00.A01;
                if (c41791Jne5 != null) {
                    i6 = c41791Jne5.A05;
                }
                int i7 = i;
                C41791Jne c41791Jne6 = hzsA002.A01;
                if (c41791Jne6 != null) {
                    i7 = c41791Jne6.A05;
                }
                jsw = new JSW(i6, i7, i, i);
            }
        } catch (IllegalArgumentException e) {
            C18960nH.A0K("InspirationMediaBackgroundGenerator", "Couldn't extract colors from bitmap of [width = %s, height = %s]", e, AnonymousClass001.A1a(Integer.valueOf(bitmap.getWidth()), bitmap.getHeight()));
            jsw = new JSW(i, i, i, i);
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) ((C34057G2i) AbstractC272018e.A05(99113)).A00;
        if (mobileConfigUnsafeContext.Ac4(72342251586658826L)) {
            int iA00 = A00(jsw.A03, AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73186676516847900L));
            int iA002 = A00(jsw.A00, AbstractC36435HSq.A06(mobileConfigUnsafeContext, 73186676516847900L));
            if (!mobileConfigUnsafeContext.Ac4(72342251586920972L)) {
                return new JSW(iA00, iA002, i, i);
            }
            int i8 = jsw.A01;
            C1BN.A0A();
            int iA003 = A00(i8, AbstractC36435HSq.A06((MobileConfigUnsafeContext) C1CO.A03(), 73186676517110045L));
            int i9 = jsw.A02;
            C1BN.A0A();
            return new JSW(iA00, iA002, iA003, A00(i9, AbstractC36435HSq.A06((MobileConfigUnsafeContext) C1CO.A03(), 73186676517110045L)));
        }
        if (!z) {
            return jsw;
        }
        int iHSVToColor = jsw.A03;
        int iHSVToColor2 = jsw.A00;
        if (A01(iHSVToColor, iHSVToColor2)) {
            float[] fArr = new float[3];
            Color.colorToHSV(iHSVToColor, fArr);
            float f = fArr[2];
            fArr[2] = ((double) f) > 0.5d ? f - 0.15f : f + 0.15f;
            iHSVToColor = Color.HSVToColor(fArr);
            float[] fArr2 = new float[3];
            Color.colorToHSV(iHSVToColor2, fArr2);
            float f2 = fArr2[2];
            fArr2[2] = ((double) f2) > 0.5d ? f2 - 0.15f : f2 + 0.15f;
            iHSVToColor2 = Color.HSVToColor(fArr2);
        }
        float f3 = A01(iHSVToColor, -1) ? 0.7f : 0.9f;
        float[] fArr3 = new float[3];
        Color.colorToHSV(iHSVToColor, fArr3);
        fArr3[2] = AbstractC066207a.A01(fArr3[2], 0.1f, f3);
        int iHSVToColor3 = Color.HSVToColor(fArr3);
        float f4 = A01(iHSVToColor2, -1) ? 0.7f : 0.9f;
        float[] fArr4 = new float[3];
        Color.colorToHSV(iHSVToColor2, fArr4);
        fArr4[2] = AbstractC066207a.A01(fArr4[2], 0.1f, f4);
        return new JSW(iHSVToColor3, Color.HSVToColor(fArr4), 0, 0);
    }

    public final void A03(Bitmap bitmap, InterfaceC44430KwY interfaceC44430KwY, String str) {
        C24750yX.A0G(str, 0);
        ECH.A0d(this.A02).A04(new C37819Hy1(interfaceC44430KwY, 0), Kb3.A00(ECH.A0p(this.A01), this, bitmap, 0), str);
    }

    public final void A04(C2D2 c2d2, InterfaceC44430KwY interfaceC44430KwY, String str, int i, boolean z) {
        C24750yX.A0G(str, 0);
        C2D2 c2d2A07 = c2d2.A07();
        ECH.A0d(this.A02).A04(new C37819Hy1(interfaceC44430KwY, 0), ECH.A0p(this.A01).submit(new CallableC43211Kat(c2d2A07, this, i, z)), str);
    }
}
