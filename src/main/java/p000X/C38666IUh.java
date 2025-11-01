package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.IUh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38666IUh extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A03;

    public C38666IUh() {
        super("GlimmerComponent");
    }

    public static C38328IHd A05(C41681s6 c41681s6) {
        C38666IUh c38666IUh = new C38666IUh();
        C38328IHd c38328IHd = new C38328IHd(c38666IUh, c41681s6, 0, 0);
        c38328IHd.A03 = new String[]{"index", "migColorScheme", "shapeType"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(3);
        c38328IHd.A02 = bitSetA1D;
        c38328IHd.A01 = c38666IUh;
        c38328IHd.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38328IHd;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37102HiZ c37102HiZ;
        C37317HnN c37317HnN = (C37317HnN) obj;
        C24750yX.A0G(c37317HnN, 1);
        if (c37317HnN.A00) {
            Drawable drawable = c37317HnN.getDrawable();
            if (!(drawable instanceof C37102HiZ) || (c37102HiZ = (C37102HiZ) drawable) == null) {
                return;
            }
            c37102HiZ.start();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ImageView imageView = (ImageView) obj;
        Integer num = this.A03;
        MigColorScheme migColorScheme = this.A02;
        int i = this.A01;
        int i2 = this.A00;
        C18Q.A0W(imageView, num, migColorScheme);
        if (i < 0) {
            throw AnonymousClass001.A0P("index must be >= 0");
        }
        if (i2 < 0) {
            throw AnonymousClass001.A0P("cornerRadius must be >= 0");
        }
        Drawable drawable = imageView.getDrawable();
        C24750yX.A0K(drawable, "null cannot be cast to non-null type com.facebook.messaging.ui.glimmer.GlimmerDrawable");
        C37102HiZ c37102HiZ = (C37102HiZ) drawable;
        if (num == c37102HiZ.A03 && i2 == c37102HiZ.A00 && c37102HiZ.A01 == i) {
            return;
        }
        ValueAnimator valueAnimator = c37102HiZ.A02;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            ValueAnimator valueAnimator2 = c37102HiZ.A02;
            C24750yX.A0F(valueAnimator2);
            valueAnimator2.removeAllUpdateListeners();
            ValueAnimator valueAnimator3 = c37102HiZ.A02;
            C24750yX.A0F(valueAnimator3);
            valueAnimator3.removeAllListeners();
        }
        c37102HiZ.A03 = num;
        c37102HiZ.A00 = i2;
        c37102HiZ.A01 = i;
        RectF rectF = c37102HiZ.A07;
        rectF.set(rectF);
        Paint paint = c37102HiZ.A06;
        paint.reset();
        AbstractC36437HSs.A1D(paint);
        ValueAnimator valueAnimator4 = new ValueAnimator();
        c37102HiZ.A02 = valueAnimator4;
        valueAnimator4.addUpdateListener(c37102HiZ.A05);
        ValueAnimator valueAnimator5 = c37102HiZ.A02;
        C24750yX.A0F(valueAnimator5);
        valueAnimator5.setRepeatCount(-1);
        ValueAnimator valueAnimator6 = c37102HiZ.A02;
        C24750yX.A0F(valueAnimator6);
        valueAnimator6.setStartDelay((c37102HiZ.A01 % 10) * 200);
        ValueAnimator valueAnimator7 = c37102HiZ.A02;
        C24750yX.A0F(valueAnimator7);
        valueAnimator7.setDuration(2000L);
        ValueAnimator valueAnimator8 = c37102HiZ.A02;
        C24750yX.A0F(valueAnimator8);
        valueAnimator8.setInterpolator(C37102HiZ.A08);
        paint.setColor(migColorScheme.AbE());
        int iA0A = AbstractC36435HSq.A0A(255.0f, 0.17f);
        int iA0A2 = AbstractC36435HSq.A0A(255.0f, 0.04f);
        c37102HiZ.setAlpha(iA0A);
        ValueAnimator valueAnimator9 = c37102HiZ.A02;
        C24750yX.A0F(valueAnimator9);
        valueAnimator9.setIntValues(iA0A, iA0A2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37102HiZ c37102HiZ;
        C37317HnN c37317HnN = (C37317HnN) obj;
        C24750yX.A0G(c37317HnN, 1);
        Drawable drawable = c37317HnN.getDrawable();
        if ((drawable instanceof C37102HiZ) && (c37102HiZ = (C37102HiZ) drawable) != null) {
            c37102HiZ.stop();
        }
        c37317HnN.A01 = false;
        c37317HnN.A00 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r1.equals(r0) == false) goto L16;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38666IUh c38666IUh = (C38666IUh) c1gb;
                if (this.A00 == c38666IUh.A00 && this.A01 == c38666IUh.A01) {
                    MigColorScheme migColorScheme = this.A02;
                    MigColorScheme migColorScheme2 = c38666IUh.A02;
                    if (migColorScheme == null) {
                        if (migColorScheme2 != null) {
                            return false;
                        }
                    }
                    Integer num = this.A03;
                    Integer num2 = c38666IUh.A03;
                    if (num != null) {
                        if (!num.equals(num2)) {
                            return false;
                        }
                    } else if (num2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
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
        C37317HnN c37317HnN = new C37317HnN(context);
        c37317HnN.setImageDrawable(new C37102HiZ());
        return c37317HnN;
    }
}
