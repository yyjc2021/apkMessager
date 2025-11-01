package p000X;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ProgressBar;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class IV8 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A00;

    public IV8() {
        super("ProgressDup");
    }

    public static Drawable A05(C41681s6 c41681s6, int i) {
        TypedArray typedArrayA03 = c41681s6.A03(i, AbstractC179338bs.A01);
        int indexCount = typedArrayA03.getIndexCount();
        Drawable drawable = null;
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayA03.getIndex(i2);
            if (index == 0) {
                drawable = c41681s6.A0C.getDrawable(typedArrayA03.getResourceId(index, 0));
            }
        }
        typedArrayA03.recycle();
        return drawable;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ InterfaceC44101Kr7 A0O() {
        return new C42491K9p();
    }

    @Override // p000X.AbstractC63432tz
    public void A0V(C41681s6 c41681s6) {
        Drawable drawableA05 = this.A00;
        if (drawableA05 == null) {
            drawableA05 = A05(c41681s6, R.attr.progressBarStyle);
        }
        ((C42491K9p) AbstractC63432tz.A0C(c41681s6)).A00 = drawableA05;
    }

    @Override // p000X.AbstractC63432tz
    public void A0Z(InterfaceC44101Kr7 interfaceC44101Kr7, InterfaceC44101Kr7 interfaceC44101Kr72) {
        ((C42491K9p) interfaceC44101Kr7).A00 = ((C42491K9p) interfaceC44101Kr72).A00;
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        Drawable drawableA05 = A05(c41681s6, 0);
        if (drawableA05 != null) {
            this.A00 = drawableA05;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 0 || View.MeasureSpec.getMode(i2) != 0) {
            AbstractC53732aN.A04(c44301x5, i, i2);
        } else {
            c44301x5.A01 = 50;
            c44301x5.A00 = 50;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ProgressBar progressBar = (ProgressBar) obj;
        Drawable drawable = ((C42491K9p) AbstractC63432tz.A0C(c41681s6)).A00;
        if (drawable != null) {
            progressBar.setIndeterminateDrawable(drawable);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AbstractC63432tz.A0C(c41681s6);
        ((ProgressBar) obj).setIndeterminateDrawable(null);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                Drawable drawable = this.A00;
                Drawable drawable2 = ((IV8) c1gb).A00;
                if (drawable != null) {
                    if (!drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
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
        return new C37339Ho7(context);
    }
}
