package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$style.C01942;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P1h extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A01;

    public P1h() {
        super("MontageInboxGradientSpinner");
    }

    public static C24002BXb A05(C41681s6 c41681s6) {
        P1h p1h = new P1h();
        C24002BXb c24002BXb = new C24002BXb(p1h, c41681s6, 0, 0);
        c24002BXb.A03 = new String[]{"isLoading", "targetSize"};
        BitSet bitSet = new BitSet(2);
        c24002BXb.A02 = bitSet;
        c24002BXb.A01 = p1h;
        c24002BXb.A00 = c41681s6;
        bitSet.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24002BXb;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        int i3 = this.A00;
        C24750yX.A0G(c44301x5, 4);
        c44301x5.A00 = i3;
        c44301x5.A01 = i3;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        int i;
        C51386OsD c51386OsD = (C51386OsD) obj;
        boolean z = this.A01;
        C24750yX.A0G(c51386OsD, 1);
        TypedArray typedArrayObtainStyledAttributes = c51386OsD.getContext().getTheme().obtainStyledAttributes(null, AbstractC43441vY.A1V, 0, C01942._name_removed__res_0x7f1f01bd);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        c51386OsD.A00 = typedArrayObtainStyledAttributes.getDimension(1, 4.0f);
        int i2 = 30;
        if (z) {
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                float interpolation = C51386OsD.A0Q.getInterpolation(i2 * 0.033333335f);
                C52592Ppz[] c52592PpzArr = c51386OsD.A0P;
                C52592Ppz c52592Ppz = new C52592Ppz();
                c52592Ppz.A03 = i2;
                c52592Ppz.A01 = -interpolation;
                c52592Ppz.A02 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52592PpzArr[i2] = c52592Ppz;
            }
            c51386OsD.A0A = SystemClock.elapsedRealtime();
            i = c51386OsD.A05;
        } else {
            while (true) {
                i2--;
                if (i2 < 0) {
                    break;
                }
                float interpolation2 = C51386OsD.A0Q.getInterpolation(i2 * 0.016666668f);
                C52592Ppz[] c52592PpzArr2 = c51386OsD.A0P;
                C52592Ppz c52592Ppz2 = new C52592Ppz();
                c52592Ppz2.A03 = i2;
                c52592Ppz2.A01 = -interpolation2;
                c52592Ppz2.A02 = -1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52592PpzArr2[i2] = c52592Ppz2;
            }
            c51386OsD.A0A = SystemClock.elapsedRealtime();
            i = c51386OsD.A04;
        }
        if (c51386OsD.A09 != i) {
            c51386OsD.A09 = i;
            c51386OsD.invalidate();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                P1h p1h = (P1h) c1gb;
                if (this.A01 != p1h.A01 || this.A00 != p1h.A00) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C51386OsD c51386OsD = new C51386OsD(context, null);
        c51386OsD.A05 = 1;
        c51386OsD.A06 = 2;
        c51386OsD.A04 = 3;
        c51386OsD.A08 = 1;
        c51386OsD.A07 = 2;
        c51386OsD.A0I = new Picture();
        c51386OsD.A0D = AbstractC36435HSq.A0T();
        int[] iArr = new int[5];
        c51386OsD.A0N = iArr;
        c51386OsD.A0O = new int[5];
        c51386OsD.A0K = new AccelerateDecelerateInterpolator();
        c51386OsD.A0P = new C52592Ppz[30];
        c51386OsD.A0C = AbstractC53099Q1u.A00(iArr, 0, 0);
        c51386OsD.A09 = 0;
        c51386OsD.A0B = -1L;
        c51386OsD.A0L = C2CI.A00().A05();
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC43441vY.A1V, 0, C01942._name_removed__res_0x7f1f01bd);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        try {
            c51386OsD.A00 = typedArrayObtainStyledAttributes.getDimension(0, 4.0f);
            c51386OsD.A02 = typedArrayObtainStyledAttributes.getDimension(2, 4.0f);
            c51386OsD.A0M = Integer.valueOf(typedArrayObtainStyledAttributes.getResourceId(4, C01942._name_removed__res_0x7f1f01bc));
            int color = typedArrayObtainStyledAttributes.getColor(5, -16777216);
            int color2 = typedArrayObtainStyledAttributes.getColor(3, -65536);
            typedArrayObtainStyledAttributes.recycle();
            Integer num = c51386OsD.A0M;
            typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, AbstractC43441vY.A1U, 0, num != null ? num.intValue() : C01942._name_removed__res_0x7f1f01bc);
            C24750yX.A0C(typedArrayObtainStyledAttributes);
            try {
                iArr[0] = typedArrayObtainStyledAttributes.getColor(0, -16777216);
                iArr[1] = typedArrayObtainStyledAttributes.getColor(1, -16777216);
                iArr[2] = typedArrayObtainStyledAttributes.getColor(2, -16777216);
                iArr[3] = typedArrayObtainStyledAttributes.getColor(3, -16777216);
                iArr[4] = typedArrayObtainStyledAttributes.getColor(4, -16777216);
                typedArrayObtainStyledAttributes.recycle();
                Paint paint = new Paint(1);
                c51386OsD.A0E = paint;
                paint.setStyle(Paint.Style.STROKE);
                paint.setStrokeWidth(c51386OsD.A00);
                paint.setStrokeCap(Paint.Cap.ROUND);
                Paint paint2 = new Paint(paint);
                c51386OsD.A0G = paint2;
                C2D2 c2d2A03 = c51386OsD.A0L.A03(1, 1);
                AbstractC22360AkL.A0D(c2d2A03).drawColor(color);
                Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A03);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                paint2.setShader(new BitmapShader(bitmapA0D, tileMode, tileMode));
                paint2.setStrokeWidth(c51386OsD.A02);
                Paint paint3 = new Paint(paint2);
                c51386OsD.A0F = paint3;
                C2D2 c2d2A032 = c51386OsD.A0L.A03(1, 1);
                AbstractC22360AkL.A0D(c2d2A032).drawColor(color2);
                paint3.setShader(new BitmapShader(AbstractC22353AkE.A0D(c2d2A032), tileMode, tileMode));
                c51386OsD.A0H = new Paint(paint);
                c51386OsD.A0J = AbstractC36435HSq.A0a();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c51386OsD;
            } finally {
            }
        } finally {
        }
    }
}
