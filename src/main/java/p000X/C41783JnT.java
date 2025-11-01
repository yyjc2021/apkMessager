package p000X;

import android.content.res.Resources;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01925;

/* renamed from: X.JnT */
/* loaded from: classes8.dex */
public final class C41783JnT {
    public float A00;
    public Matrix A01;
    public Rect A02;
    public RectF A03;
    public RectF A04;
    public Drawable A05;
    public Drawable A06;
    public Drawable A07;
    public View A08;
    public boolean A0A;
    public boolean A0B;
    public Integer A09 = C0RG.A00;
    public boolean A0C = false;
    public final Paint A0D = AbstractC36435HSq.A0U();
    public final Paint A0E = AbstractC36435HSq.A0U();
    public final Paint A0F = AbstractC36435HSq.A0U();

    public C41783JnT(View view) {
        this.A08 = view;
        view.setLayerType(1, null);
    }

    public static Rect A00(C41783JnT c41783JnT) {
        RectF rectF = c41783JnT.A03;
        RectF rectFA0b = AbstractC36435HSq.A0b(rectF.left, rectF.top, rectF.right, rectF.bottom);
        c41783JnT.A01.mapRect(rectFA0b);
        return AbstractC36435HSq.A0Z(Math.round(rectFA0b.left), Math.round(rectFA0b.top), Math.round(rectFA0b.right), Math.round(rectFA0b.bottom));
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(float f, float f2) {
        boolean z;
        int i;
        Rect rectA00 = A00(this);
        float f3 = rectA00.top;
        boolean z2 = false;
        if (f2 >= f3 - 20.0f) {
            z = f2 < ((float) rectA00.bottom) + 20.0f;
        }
        float f4 = rectA00.left;
        if (f >= f4 - 20.0f && f < rectA00.right + 20.0f) {
            z2 = true;
        }
        if (AbstractC165607oQ.A01(f4, f) < 20.0f) {
            i = z ? 3 : 1;
        }
        if (AbstractC165607oQ.A01(rectA00.right, f) < 20.0f && z) {
            i |= 4;
        }
        if (AbstractC165607oQ.A01(f3, f2) < 20.0f && z2) {
            i |= 8;
        }
        if (AbstractC165607oQ.A01(rectA00.bottom, f2) < 20.0f && z2) {
            return i | 16;
        }
        if (i == 1 && rectA00.contains((int) f, (int) f2)) {
            return 32;
        }
        return i;
    }

    public Rect A02() {
        RectF rectF = this.A03;
        return AbstractC36435HSq.A0Z((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public void A03(Matrix matrix, Rect rect, RectF rectF, boolean z) {
        this.A01 = new Matrix(matrix);
        this.A03 = rectF;
        this.A04 = new RectF(rect);
        this.A0C = z;
        this.A00 = this.A03.width() / this.A03.height();
        this.A02 = A00(this);
        this.A0D.setARGB(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 50, 50, 50);
        this.A0E.setARGB(AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS, 50, 50, 50);
        Paint paint = this.A0F;
        paint.setStrokeWidth(3.0f);
        AbstractC36435HSq.A1Q(paint);
        paint.setAntiAlias(true);
        this.A09 = C0RG.A00;
        Resources resources = this.A08.getResources();
        this.A07 = resources.getDrawable(C01892.orca_camera_crop_width);
        this.A06 = resources.getDrawable(C01892.orca_camera_crop_height);
        this.A05 = resources.getDrawable(C01925.orca_indicator_autocrop);
    }
}
