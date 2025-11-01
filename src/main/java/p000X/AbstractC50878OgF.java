package p000X;

import android.graphics.RectF;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.base.Preconditions;
import java.util.List;

/* renamed from: X.OgF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC50878OgF {
    public static final RectF A01 = AbstractC50864Ofz.A0R();
    public boolean A00 = true;

    /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C50932OhE A00(RectF rectF, AbstractC50878OgF abstractC50878OgF, Op0 op0, List list, float f, int i, int i2, int i3, int i4, int i5, boolean z) {
        int i6;
        int i7;
        boolean z2;
        int i8;
        int i9 = i5;
        C83373ty c83373tyA01 = abstractC50878OgF.A01();
        int i10 = c83373tyA01.A01;
        if (i10 > 0) {
            i9 = i10;
        }
        if (i <= 0 || i2 <= 0) {
            return new C50932OhE(null, A01, op0, null, list, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 480, i3, HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_HEIGHT, 480, 0, i4, i9, i9, Math.round(c83373tyA01.A00), c83373tyA01.A02, c83373tyA01.A04, false, c83373tyA01.A05);
        }
        if (i3 != 90) {
            i6 = i;
            i7 = i2;
            if (i3 == 270) {
                i6 = i2;
                i7 = i;
            }
        }
        float f2 = i6;
        float fWidth = f2 * rectF.width();
        float f3 = i7;
        float fHeight = f3 * rectF.height();
        int i11 = (int) fWidth;
        int i12 = (int) fHeight;
        float f4 = fWidth / fHeight;
        if (f <= 0.0f || AbstractC18580mU.A00(f, f4)) {
            z2 = false;
        } else {
            if (f4 > f) {
                i12 = (int) (fWidth / f);
            } else {
                i11 = (int) (f * fHeight);
            }
            z2 = true;
        }
        int i13 = c83373tyA01.A03;
        if (i12 > i13 || i11 > i13) {
            if (i11 > i12) {
                i12 = (i12 * i13) / i11;
                i11 = i13;
            } else {
                i11 = (i11 * i13) / i12;
                i12 = i13;
            }
        }
        int i14 = i11 % 16;
        if (i14 != 0) {
            int i15 = (16 - i14) + i11;
            i12 = (int) (i12 * (i15 / i11));
            i11 = i15;
        }
        int i16 = i12 % 16;
        if (i16 != 0) {
            i12 += 16 - i16;
        }
        int i17 = new int[]{i11, i12}[0];
        float f5 = i17;
        float f6 = f5 / fWidth;
        float f7 = i12;
        float f8 = f7 / fHeight;
        float f9 = rectF.left;
        float f10 = rectF.top;
        RectF rectF2 = new RectF(f9, f10, f9 + (f5 / (f6 * f2)), f10 + (f7 / (f8 * f3)));
        if (i12 <= i17 || !abstractC50878OgF.A00) {
            i8 = 0;
        } else {
            i8 = 90;
            i17 = i12;
            i12 = i17;
        }
        if (z) {
            if (i4 % 180 != 0) {
                int i18 = i17;
                i17 = i12;
                i12 = i18;
            }
            i8 = -i4;
        }
        return new C50932OhE(null, rectF2, op0, null, list, i, i2, i3, i17, i12, i8, i4, i9, i9, Math.round(c83373tyA01.A00), c83373tyA01.A02, c83373tyA01.A04, z2, c83373tyA01.A05);
    }

    public abstract C83373ty A01();

    /* JADX WARN: Removed duplicated region for block: B:10:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C50932OhE A02(RectF rectF, EFY efy, Op0 op0, List list, float f, int i, boolean z) {
        boolean z2;
        AbstractC22360AkL.A1O(rectF, op0);
        C24750yX.A0G(list, 6);
        if (i == 0 || i == 90 || i == 180) {
            z2 = true;
        } else {
            z2 = false;
            if (i == 270) {
            }
        }
        C55296Rev c55296Rev = C55296Rev.A00;
        if (z2) {
            return A00(rectF, this, op0, list, f, efy.A0C, efy.A0A, efy.A0B, i, efy.A09, z);
        }
        Preconditions.checkArgument(z2, c55296Rev);
        throw C0RU.createAndThrow();
    }
}
