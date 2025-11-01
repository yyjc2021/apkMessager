package p000X;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;

/* renamed from: X.S0k */
/* loaded from: classes11.dex */
public final class C56316S0k extends Property {

    /* renamed from: $t */
    public final int f3296$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C56316S0k(int i) {
        Class cls;
        String str;
        this.f3296$t = i;
        switch (i) {
            case 0:
            case 3:
                cls = PointF.class;
                str = "topLeft";
                break;
            case 1:
            case 2:
                cls = PointF.class;
                str = "bottomRight";
                break;
            case 4:
                cls = PointF.class;
                str = "position";
                break;
            case 5:
                cls = float[].class;
                str = "nonTranslations";
                break;
            case 6:
                cls = PointF.class;
                str = "translations";
                break;
            case 7:
                cls = Float.class;
                str = "translationAlpha";
                break;
            default:
                cls = Rect.class;
                str = "clipBounds";
                break;
        }
        super(cls, str);
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ Object get(Object obj) {
        switch (this.f3296$t) {
            case 7:
                return Float.valueOf(T9E.A02.A00((View) obj));
            case 8:
                return ((View) obj).getClipBounds();
            default:
                return null;
        }
    }

    @Override // android.util.Property
    public /* bridge */ /* synthetic */ void set(Object obj, Object obj2) {
        TDB tdb;
        View view;
        int iRound;
        int iRound2;
        int width;
        int height;
        C57183SiD c57183SiD;
        int iRound3;
        int iRound4;
        View view2;
        int iRound5;
        int iRound6;
        switch (this.f3296$t) {
            case 0:
                c57183SiD = (C57183SiD) obj;
                PointF pointF = (PointF) obj2;
                iRound5 = Math.round(pointF.x);
                c57183SiD.A02 = iRound5;
                iRound6 = Math.round(pointF.y);
                c57183SiD.A04 = iRound6;
                int i = c57183SiD.A05 + 1;
                c57183SiD.A05 = i;
                if (i == c57183SiD.A01) {
                    view2 = c57183SiD.A06;
                    iRound3 = c57183SiD.A03;
                    iRound4 = c57183SiD.A00;
                    T9E.A02.A06(view2, iRound5, iRound6, iRound3, iRound4);
                    c57183SiD.A05 = 0;
                    c57183SiD.A01 = 0;
                    break;
                }
                break;
            case 1:
                c57183SiD = (C57183SiD) obj;
                PointF pointF2 = (PointF) obj2;
                iRound3 = Math.round(pointF2.x);
                c57183SiD.A03 = iRound3;
                iRound4 = Math.round(pointF2.y);
                c57183SiD.A00 = iRound4;
                int i2 = c57183SiD.A01 + 1;
                c57183SiD.A01 = i2;
                if (c57183SiD.A05 == i2) {
                    view2 = c57183SiD.A06;
                    iRound5 = c57183SiD.A02;
                    iRound6 = c57183SiD.A04;
                    T9E.A02.A06(view2, iRound5, iRound6, iRound3, iRound4);
                    c57183SiD.A05 = 0;
                    c57183SiD.A01 = 0;
                    break;
                }
                break;
            case 2:
                view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                iRound = view.getLeft();
                iRound2 = view.getTop();
                width = Math.round(pointF3.x);
                height = Math.round(pointF3.y);
                T9E.A02.A06(view, iRound, iRound2, width, height);
                break;
            case 3:
                view = (View) obj;
                PointF pointF4 = (PointF) obj2;
                iRound = Math.round(pointF4.x);
                iRound2 = Math.round(pointF4.y);
                width = view.getRight();
                height = view.getBottom();
                T9E.A02.A06(view, iRound, iRound2, width, height);
                break;
            case 4:
                view = (View) obj;
                PointF pointF5 = (PointF) obj2;
                iRound = Math.round(pointF5.x);
                iRound2 = Math.round(pointF5.y);
                width = view.getWidth() + iRound;
                height = view.getHeight() + iRound2;
                T9E.A02.A06(view, iRound, iRound2, width, height);
                break;
            case 5:
                tdb = (TDB) obj;
                float[] fArr = (float[]) obj2;
                System.arraycopy(fArr, 0, tdb.A04, 0, fArr.length);
                float[] fArr2 = tdb.A04;
                fArr2[2] = tdb.A00;
                fArr2[5] = tdb.A01;
                Matrix matrix = tdb.A02;
                matrix.setValues(fArr2);
                T9E.A02.A01(matrix, tdb.A03);
                break;
            case 6:
                tdb = (TDB) obj;
                PointF pointF6 = (PointF) obj2;
                tdb.A00 = pointF6.x;
                tdb.A01 = pointF6.y;
                float[] fArr22 = tdb.A04;
                fArr22[2] = tdb.A00;
                fArr22[5] = tdb.A01;
                Matrix matrix2 = tdb.A02;
                matrix2.setValues(fArr22);
                T9E.A02.A01(matrix2, tdb.A03);
                break;
            case 7:
                float fA00 = C18N.A00(obj2);
                T9E.A02.A04((View) obj, fA00);
                break;
            default:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
        }
    }
}
