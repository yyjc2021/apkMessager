package p000X;

import android.content.Context;
import android.graphics.Paint;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.IUa, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38659IUa extends AbstractC63432tz {
    public static final Paint.Style A06 = Paint.Style.STROKE;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public float A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Paint.Style A05;

    public C38659IUa() {
        super("RtcPulsingCircle");
        this.A00 = 0.4f;
        this.A01 = 0.35f;
        this.A05 = A06;
        this.A03 = 3;
        this.A02 = 0.1f;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37232Hkw c37232Hkw = (C37232Hkw) obj;
        C24750yX.A0G(c37232Hkw, 1);
        c37232Hkw.A00();
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37232Hkw c37232Hkw = (C37232Hkw) obj;
        int i = this.A04;
        int i2 = this.A03;
        Paint.Style style = this.A05;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        AbstractC22360AkL.A1N(c37232Hkw, style);
        c37232Hkw.A05 = i;
        c37232Hkw.A07 = i2;
        c37232Hkw.A0B = style;
        c37232Hkw.A04 = f;
        c37232Hkw.A00 = f2;
        c37232Hkw.A01 = f3;
        c37232Hkw.setZ(-100.0f);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37232Hkw c37232Hkw = (C37232Hkw) obj;
        C24750yX.A0G(c37232Hkw, 1);
        c37232Hkw.A01();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38659IUa c38659IUa = (C38659IUa) c1gb;
                if (Float.compare(this.A00, c38659IUa.A00) == 0 && Float.compare(this.A01, c38659IUa.A01) == 0) {
                    Paint.Style style = this.A05;
                    Paint.Style style2 = c38659IUa.A05;
                    if (style != null) {
                        if (style.equals(style2)) {
                        }
                    } else if (style2 != null) {
                        return false;
                    }
                    if (this.A03 != c38659IUa.A03 || Float.compare(this.A02, c38659IUa.A02) != 0 || this.A04 != c38659IUa.A04) {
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
    public Object onCreateMountContent(Context context) {
        AbstractC22357AkI.A1P(context);
        C37232Hkw c37232Hkw = new C37232Hkw(context);
        c37232Hkw.A0B = Paint.Style.STROKE;
        c37232Hkw.A04 = 0.1f;
        c37232Hkw.A00 = 0.4f;
        c37232Hkw.A01 = 0.35f;
        c37232Hkw.A05 = AbstractC36435HSq.A0H(c37232Hkw.getContext());
        return c37232Hkw;
    }
}
