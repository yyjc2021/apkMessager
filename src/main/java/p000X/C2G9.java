package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.2G9, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2G9 extends AbstractC63432tz {
    public static final ImageView.ScaleType A0A = ImageView.ScaleType.FIT_CENTER;
    public static final Integer A0B = C0RG.A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImageView.ScaleType A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Integer A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A09;

    public C2G9() {
        super("BorderlessClickableImage");
        this.A07 = A0B;
        this.A00 = 0;
        this.A04 = A0A;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ImageView imageView = (ImageView) obj;
        Drawable drawableA03 = this.A03;
        int i = this.A00;
        boolean z = this.A09;
        CharSequence charSequence = this.A06;
        Integer num = this.A07;
        ImageView.ScaleType scaleType = this.A04;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(imageView, 1);
        C24750yX.A0G(num, 7);
        C24750yX.A0G(scaleType, 8);
        if (i != 0) {
            C45811zp c45811zp = C45801zo.A03;
            Resources resources = c41681s6.A0C.getResources();
            C24750yX.A0C(resources);
            drawableA03 = c45811zp.A03(resources, drawableA03, i);
        }
        imageView.setImageDrawable(drawableA03);
        imageView.setScaleType(scaleType);
        imageView.setSelected(z);
        imageView.setContentDescription(charSequence);
        C2KC.A01(imageView, num);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        View view = (View) obj;
        int i = this.A02;
        C24750yX.A0G(view, 1);
        int[] iArr = AbstractC50172Iv.A00;
        view.setBackgroundDrawable(AbstractC50182Iw.A00(null, null, i));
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
        return new ImageView(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C2G9 c2g9 = (C2G9) c1gb;
        C2G9 c2g92 = (C2G9) c1gb2;
        Integer numValueOf = c2g9 == null ? null : Integer.valueOf(c2g9.A01);
        Integer numValueOf2 = c2g92 == null ? null : Integer.valueOf(c2g92.A01);
        Integer numValueOf3 = c2g9 == null ? null : Integer.valueOf(c2g9.A02);
        return (C24750yX.areEqual(numValueOf2, numValueOf) ^ true) || (C24750yX.areEqual(c2g92 == null ? null : Integer.valueOf(c2g92.A02), numValueOf3) ^ true) || (C24750yX.areEqual(c2g92 != null ? c2g92.A08 : null, c2g9 == null ? null : c2g9.A08) ^ true);
    }
}
