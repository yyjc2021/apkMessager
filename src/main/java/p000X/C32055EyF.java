package p000X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.EyF, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32055EyF extends AbstractC63432tz {
    public static final ImageView.ScaleType A01 = ImageView.ScaleType.FIT_CENTER;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A00;

    public C32055EyF() {
        super("PreviewBitmapComponent");
        this.A00 = A01;
    }

    public static C31875Eus A05(C41681s6 c41681s6) {
        C32055EyF c32055EyF = new C32055EyF();
        C31875Eus c31875Eus = new C31875Eus(c32055EyF, c41681s6, 0, 0);
        c31875Eus.A03 = new String[]{"previewBitmap"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c31875Eus.A02 = bitSetA1D;
        c31875Eus.A01 = c32055EyF;
        c31875Eus.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c31875Eus;
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C24750yX.A0G(c44301x5, 4);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        ImageView.ScaleType scaleType = this.A00;
        C24750yX.A0I(c41681s6, viewGroup);
        C24750yX.A0G(scaleType, 3);
        C37315HnL c37315HnL = new C37315HnL(C41681s6.A00(c41681s6));
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(-7829368);
        c37315HnL.setImageDrawable(gradientDrawable);
        c37315HnL.setScaleType(scaleType);
        viewGroup.addView(c37315HnL);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ViewGroup viewGroup = (ViewGroup) obj;
        C24750yX.A0G(viewGroup, 1);
        viewGroup.setOnTouchListener(null);
        viewGroup.removeAllViews();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                ImageView.ScaleType scaleType = this.A00;
                ImageView.ScaleType scaleType2 = ((C32055EyF) c1gb).A00;
                if (scaleType != null) {
                    if (!scaleType.equals(scaleType2)) {
                    }
                } else if (scaleType2 != null) {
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
    public boolean implementsShouldUpdate() {
        return true;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new FrameLayout(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        return false;
    }
}
