package p000X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.Arrays;

/* renamed from: X.8yX */
/* loaded from: classes5.dex */
public final class C190768yX extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PointF A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public PointF A01;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int[] A02;

    public C190768yX() {
        super("LinearGradient");
    }

    public static C190758yW A05(C41681s6 c41681s6) {
        return new C190758yW(new C190768yX(), c41681s6);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ShapeDrawable shapeDrawable = (ShapeDrawable) obj;
        int[] iArr = this.A02;
        PointF pointF = this.A01;
        PointF pointF2 = this.A00;
        C18P.A1I(shapeDrawable, iArr);
        if (pointF == null) {
            pointF = new PointF(0.0f, 0.0f);
        }
        if (pointF2 == null) {
            pointF2 = new PointF(0.0f, 1.0f);
        }
        shapeDrawable.setShaderFactory(new HWJ(pointF, pointF2, iArr));
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C190768yX c190768yX = (C190768yX) c1gb;
                if (Arrays.equals(this.A02, c190768yX.A02)) {
                    PointF pointF = this.A00;
                    PointF pointF2 = c190768yX.A00;
                    if (pointF != null) {
                        if (pointF.equals(pointF2)) {
                        }
                    } else if (pointF2 != null) {
                        return false;
                    }
                    if (Arrays.equals((float[]) null, (float[]) null)) {
                        PointF pointF3 = this.A01;
                        PointF pointF4 = c190768yX.A01;
                        if (pointF3 != null) {
                            if (!pointF3.equals(pointF4)) {
                                return false;
                            }
                        } else if (pointF4 != null) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        return new ShapeDrawable() { // from class: X.8ys
            {
                new RectShape();
            }
        };
    }
}
