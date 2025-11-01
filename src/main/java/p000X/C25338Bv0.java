package p000X;

import android.content.Context;
import android.graphics.Paint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.Bv0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25338Bv0 extends AbstractC63432tz {

    @Comparable(type = 0)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A03;

    public C25338Bv0() {
        super("QuicksilverCircularProgressBar");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C23017AvW c23017AvW = (C23017AvW) obj;
        float f = this.A00;
        int i = this.A02;
        int i2 = this.A01;
        int i3 = this.A03;
        C24750yX.A0G(c23017AvW, 1);
        Paint paint = c23017AvW.A02;
        paint.setColor(i);
        Paint paint2 = c23017AvW.A01;
        paint2.setColor(i2);
        float f2 = i3;
        paint.setStrokeWidth(f2);
        paint2.setStrokeWidth(f2);
        c23017AvW.A00 = f;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25338Bv0 c25338Bv0 = (C25338Bv0) c1gb;
                if (this.A01 != c25338Bv0.A01 || this.A02 != c25338Bv0.A02 || Float.compare(this.A00, c25338Bv0.A00) != 0 || this.A03 != c25338Bv0.A03) {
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
    public Object onCreateMountContent(Context context) {
        return new C23017AvW();
    }
}
