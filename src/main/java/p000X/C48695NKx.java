package p000X;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.hardware.Camera;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.NKx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48695NKx {
    public int A00;
    public int A01;
    public Matrix A02;
    public Rect A03;
    public Camera A04;
    public FbUserSession A05;
    public C0NH A06;
    public C47129Mcp A07;
    public List A08;
    public List A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;

    public static void A00(Rect rect, C48695NKx c48695NKx, float f, int i, int i2) {
        Rect rect2 = c48695NKx.A03;
        int iMax = (int) ((Math.max(rect2.width(), rect2.height()) / 8) * f);
        int i3 = iMax / 2;
        int i4 = i - i3;
        Rect rect3 = c48695NKx.A03;
        int i5 = rect3.left;
        int i6 = rect3.right - iMax;
        if (i4 > i6) {
            i4 = i6;
        } else if (i4 < i5) {
            i4 = i5;
        }
        int i7 = i2 - i3;
        int i8 = rect3.top;
        int i9 = rect3.bottom - iMax;
        if (i7 > i9) {
            i7 = i9;
        } else if (i7 < i8) {
            i7 = i8;
        }
        RectF rectF = new RectF(i4, i7, i4 + iMax, i7 + iMax);
        c48695NKx.A02.mapRect(rectF);
        Preconditions.checkNotNull(rect);
        rect.left = Math.round(rectF.left);
        rect.top = Math.round(rectF.top);
        rect.right = Math.round(rectF.right);
        rect.bottom = Math.round(rectF.bottom);
    }

    public static void A01(C48695NKx c48695NKx) {
        Rect rect = c48695NKx.A03;
        if (rect.width() == 0 || rect.height() == 0) {
            return;
        }
        Matrix matrix = new Matrix();
        boolean z = c48695NKx.A0E;
        int i = c48695NKx.A00;
        Rect rect2 = new Rect(c48695NKx.A03);
        matrix.setScale(z ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(i);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(new RectF(-1000.0f, -1000.0f, 1000.0f, 1000.0f), new RectF(rect2.left, rect2.top, rect2.right, rect2.bottom), Matrix.ScaleToFit.FILL);
        matrix.setConcat(matrix2, matrix);
        matrix.invert(c48695NKx.A02);
        c48695NKx.A0C = true;
    }

    public static void A02(C48695NKx c48695NKx, int i, int i2) {
        if (c48695NKx.A08 == null) {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c48695NKx.A08 = arrayListA0t;
            arrayListA0t.add(new Camera.Area(new Rect(), 1));
        }
        A00(((Camera.Area) C18N.A0p(c48695NKx.A08)).rect, c48695NKx, 1.0f, i, i2);
    }
}
