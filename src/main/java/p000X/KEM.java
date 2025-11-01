package p000X;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LevelListDrawable;
import android.util.SparseArray;
import android.widget.ImageView;
import com.facebook.common.callercontext.ContextChain;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class KEM implements InterfaceC44453Kwv {
    public Drawable A00() {
        if (!(this instanceof C38906IcC)) {
            return this instanceof C38905IcB ? ((C38905IcB) this).A00 : new C23016AvV(this, 2);
        }
        C38906IcC c38906IcC = (C38906IcC) this;
        C118825ig c118825ig = c38906IcC.A01;
        L02 l02 = c38906IcC.A00;
        int iAf3 = l02.Af3(c118825ig, 45, 54, 0);
        int iAf32 = l02.Af3(c118825ig, 36, 53, 0);
        int iA00 = L02.A00(l02, 0.0f, 43);
        int iA002 = L02.A00(l02, 0.0f, 44);
        int iA003 = L02.A00(l02, 0.0f, 40);
        int iA004 = L02.A00(l02, 0.0f, 41);
        int iA005 = L02.A00(l02, 0.0f, 42);
        int iA006 = L02.A00(l02, 0.0f, 38);
        int iAf33 = l02.Af3(c118825ig, 46, 55, 0);
        C37067Hi0 c37067Hi0 = new C37067Hi0();
        c37067Hi0.A09 = AbstractC36435HSq.A0V(1);
        c37067Hi0.A0A = AbstractC36435HSq.A0Y();
        c37067Hi0.A0B = AbstractC36435HSq.A0a();
        c37067Hi0.A04 = iAf3;
        c37067Hi0.A00 = iAf32;
        c37067Hi0.A01 = iA00;
        c37067Hi0.A03 = iA002;
        c37067Hi0.A05 = iA003;
        c37067Hi0.A07 = iA004;
        c37067Hi0.A08 = iA005;
        c37067Hi0.A02 = iA006;
        c37067Hi0.A06 = iAf33;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        float fA00 = L02.A00(l02, 0.0f, 48);
        if (fA00 == 0.0f) {
            return c37067Hi0;
        }
        float fA002 = L02.A00(l02, 0.0f, 44);
        int iAf34 = l02.Af3(c118825ig, 49, 56, Color.argb(68, 0, 0, 0));
        C37362Hol c37362Hol = new C37362Hol();
        AbstractC36437HSs.A1G(((AbstractC36484HVb) c37362Hol).A00);
        ((AbstractC36484HVb) c37362Hol).A00 = c37067Hi0;
        c37067Hi0.setCallback(c37362Hol);
        c37362Hol.A0A = true;
        c37362Hol.A09 = true;
        c37362Hol.A04 = iAf34;
        c37362Hol.A03 = Color.argb((int) (Color.alpha(iAf34) * 0.078f), Color.red(iAf34), Color.green(iAf34), Color.blue(iAf34));
        Paint paintA0V = AbstractC36435HSq.A0V(5);
        c37362Hol.A05 = paintA0V;
        AbstractC36435HSq.A1R(paintA0V);
        c37362Hol.A00 = Math.round(fA002);
        c37362Hol.A08 = AbstractC36435HSq.A0a();
        Paint paint = new Paint(paintA0V);
        c37362Hol.A06 = paint;
        paint.setAntiAlias(false);
        if (fA00 < 0.0f) {
            throw AnonymousClass001.A0L(AbstractC22351AkC.A00(569));
        }
        int iRound = Math.round(fA00);
        if (iRound % 2 == 1) {
            iRound--;
        }
        float f = iRound;
        if (c37362Hol.A01 != f) {
            c37362Hol.A01 = f;
            c37362Hol.A02 = AbstractC36435HSq.A0A(f, 1.5f);
            c37362Hol.A0A = true;
            c37362Hol.invalidateSelf();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37362Hol;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0059  */
    @Override // p000X.InterfaceC44453Kwv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public AbstractC88894Cm ACZ(PointF pointF, ContextChain contextChain, C41681s6 c41681s6, String str, int i) {
        ImageView.ScaleType scaleType;
        char cCharAt;
        ColorFilter porterDuffColorFilter;
        Context context = c41681s6.A0C;
        Drawable drawableA00 = A00();
        if (i != 0) {
            int level = drawableA00.getLevel();
            Drawable.ConstantState constantState = drawableA00.getConstantState();
            if (constantState != null) {
                drawableA00 = constantState.newDrawable(context.getResources()).mutate();
            }
            SparseArray sparseArray = JJ0.A00;
            synchronized (sparseArray) {
                porterDuffColorFilter = (ColorFilter) sparseArray.get(i);
                if (porterDuffColorFilter == null) {
                    porterDuffColorFilter = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
                    sparseArray.put(i, porterDuffColorFilter);
                }
            }
            drawableA00.setColorFilter(porterDuffColorFilter);
            if (drawableA00 instanceof LevelListDrawable) {
                drawableA00.setLevel(level);
            }
        }
        AbstractC93744aC.A17(context);
        C49312Fh c49312FhA0g = AbstractC165607oQ.A0g(drawableA00, c41681s6, 0);
        if (str != null) {
            try {
                cCharAt = str.charAt(2);
            } catch (Exception unused) {
            }
            scaleType = cCharAt != 'N' ? cCharAt == 'R' ? ImageView.ScaleType.FIT_XY : ImageView.ScaleType.CENTER_CROP : ImageView.ScaleType.FIT_CENTER;
        }
        c49312FhA0g.A2T(scaleType);
        return c49312FhA0g;
    }

    @Override // p000X.InterfaceC44453Kwv
    public final void Cj1(InterfaceC44454Kww interfaceC44454Kww) {
        interfaceC44454Kww.CjA(this);
    }
}
