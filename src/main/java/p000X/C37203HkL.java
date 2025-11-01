package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.SwitchCompat;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;

/* renamed from: X.HkL */
/* loaded from: classes8.dex */
public final class C37203HkL extends Property {

    /* renamed from: $t */
    public final int f2203$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C37203HkL(Class cls, int i) {
        String str;
        this.f2203$t = i;
        switch (i) {
            case 7:
            case 10:
                str = "stepProgress";
                break;
            case 8:
                str = "drawingAlpha";
                break;
            case 9:
            default:
                str = "stepChangeProgress";
                break;
        }
        super(cls, str);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        float f;
        switch (this.f2203$t) {
            case 0:
                f = ((SwitchCompat) obj).A00;
                break;
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            default:
                return null;
            case 7:
                C37103Hia c37103Hia = (C37103Hia) obj;
                C24750yX.A0G(c37103Hia, 0);
                f = c37103Hia.A00;
                break;
            case 8:
                FaceCaptureProgressView faceCaptureProgressView = (FaceCaptureProgressView) obj;
                C24750yX.A0G(faceCaptureProgressView, 0);
                f = faceCaptureProgressView.A00;
                break;
            case 9:
                C37236Hl2 c37236Hl2 = (C37236Hl2) obj;
                C24750yX.A0G(c37236Hl2, 0);
                f = c37236Hl2.A03;
                break;
            case 10:
                C37236Hl2 c37236Hl22 = (C37236Hl2) obj;
                C24750yX.A0G(c37236Hl22, 0);
                f = c37236Hl22.A04;
                break;
        }
        return Float.valueOf(f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        View view;
        int iRound;
        int iRound2;
        int right;
        int bottom;
        J61 j61;
        int i;
        int iRound3;
        int iRound4;
        View view2;
        int iRound5;
        int iRound6;
        C37236Hl2 c37236Hl2;
        switch (this.f2203$t) {
            case 0:
                SwitchCompat switchCompat = (SwitchCompat) obj;
                switchCompat.A00 = C18N.A00(obj2);
                c37236Hl2 = switchCompat;
                c37236Hl2.invalidate();
                return;
            case 1:
                view = (View) obj;
                PointF pointF = (PointF) obj2;
                C24750yX.A0I(view, pointF);
                iRound = view.getLeft();
                iRound2 = view.getTop();
                right = Math.round(pointF.x);
                bottom = Math.round(pointF.y);
                AbstractC40555JIw.A00.A00(view, iRound, iRound2, right, bottom);
                return;
            case 2:
                j61 = (J61) obj;
                PointF pointF2 = (PointF) obj2;
                i = 0;
                C24750yX.A0G(j61, 0);
                if (pointF2 == null) {
                    throw AnonymousClass001.A0O();
                }
                iRound5 = Math.round(pointF2.x);
                j61.A03 = iRound5;
                iRound6 = Math.round(pointF2.y);
                j61.A00 = iRound6;
                int i2 = j61.A01 + 1;
                j61.A01 = i2;
                if (j61.A05 == i2) {
                    view2 = j61.A06;
                    iRound3 = j61.A02;
                    iRound4 = j61.A04;
                    C24750yX.A0G(view2, i);
                    AbstractC40555JIw.A00.A00(view2, iRound3, iRound4, iRound5, iRound6);
                    j61.A05 = i;
                    j61.A01 = i;
                    return;
                }
                return;
            case 3:
                view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                C24750yX.A0I(view, pointF3);
                iRound = Math.round(pointF3.x);
                iRound2 = Math.round(pointF3.y);
                right = view.getWidth() + iRound;
                bottom = view.getHeight() + iRound2;
                AbstractC40555JIw.A00.A00(view, iRound, iRound2, right, bottom);
                return;
            case 4:
                view = (View) obj;
                PointF pointF4 = (PointF) obj2;
                C24750yX.A0I(view, pointF4);
                iRound = Math.round(pointF4.x);
                iRound2 = Math.round(pointF4.y);
                right = view.getRight();
                bottom = view.getBottom();
                AbstractC40555JIw.A00.A00(view, iRound, iRound2, right, bottom);
                return;
            case 5:
                j61 = (J61) obj;
                PointF pointF5 = (PointF) obj2;
                i = 0;
                C24750yX.A0G(j61, 0);
                if (pointF5 == null) {
                    throw AnonymousClass001.A0O();
                }
                iRound3 = Math.round(pointF5.x);
                j61.A02 = iRound3;
                iRound4 = Math.round(pointF5.y);
                j61.A04 = iRound4;
                int i3 = j61.A05 + 1;
                j61.A05 = i3;
                if (i3 == j61.A01) {
                    view2 = j61.A06;
                    iRound5 = j61.A03;
                    iRound6 = j61.A00;
                    C24750yX.A0G(view2, i);
                    AbstractC40555JIw.A00.A00(view2, iRound3, iRound4, iRound5, iRound6);
                    j61.A05 = i;
                    j61.A01 = i;
                    return;
                }
                return;
            case 6:
                ImageView imageView = (ImageView) obj;
                C24750yX.A0G(imageView, 0);
                AbstractC40553JIu.A00((Matrix) obj2, imageView);
                return;
            case 7:
                C37103Hia c37103Hia = (C37103Hia) obj;
                c37103Hia.A00 = AbstractC22360AkL.A01(obj2, c37103Hia);
                c37103Hia.invalidateSelf();
                return;
            case 8:
                FaceCaptureProgressView faceCaptureProgressView = (FaceCaptureProgressView) obj;
                faceCaptureProgressView.setDrawingAlpha(AbstractC22360AkL.A01(obj2, faceCaptureProgressView));
                return;
            case 9:
                C37236Hl2 c37236Hl22 = (C37236Hl2) obj;
                c37236Hl22.A03 = AbstractC22360AkL.A01(obj2, c37236Hl22);
                c37236Hl2 = c37236Hl22;
                c37236Hl2.invalidate();
                return;
            default:
                C37236Hl2 c37236Hl23 = (C37236Hl2) obj;
                c37236Hl23.A04 = AbstractC22360AkL.A01(obj2, c37236Hl23);
                c37236Hl2 = c37236Hl23;
                c37236Hl2.invalidate();
                return;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C37203HkL(int i) {
        Class cls;
        String str;
        this.f2203$t = i;
        switch (i) {
            case 0:
                cls = Float.class;
                str = "thumbPos";
                break;
            case 1:
            case 2:
                cls = PointF.class;
                str = "bottomRight";
                break;
            case 3:
                cls = PointF.class;
                str = "position";
                break;
            case 4:
            case 5:
                cls = PointF.class;
                str = "topLeft";
                break;
            default:
                cls = Matrix.class;
                str = "animatedTransform";
                break;
        }
        super(cls, str);
    }
}
