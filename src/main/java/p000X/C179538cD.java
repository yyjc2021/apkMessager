package p000X;

import android.content.Context;
import android.graphics.PorterDuff;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.8cD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C179538cD extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C21060A0n A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1290065y A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A06;

    public C179538cD() {
        super("Bubble");
        this.A00 = -1;
        this.A02 = 255;
        this.A03 = -1;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C82S c82s = (C82S) obj;
        int i = this.A01;
        C1290065y c1290065y = this.A05;
        int i2 = this.A03;
        boolean z = this.A06;
        int i3 = this.A02;
        C21060A0n c21060A0n = this.A04;
        int i4 = this.A00;
        C24750yX.A0G(c82s, 1);
        C24750yX.A0G(c1290065y, 3);
        if (i4 != c82s.A00) {
            c82s.A00 = i4;
            C82S.A04(c82s);
            c82s.invalidateSelf();
        }
        c82s.A05(i, z);
        c82s.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
        if (c82s.A01 != c21060A0n) {
            c82s.A01 = c21060A0n;
            c82s.invalidateSelf();
        }
        c82s.A06(c1290065y);
        c82s.setAlpha(i3);
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C179538cD c179538cD = (C179538cD) c1gb;
                if (this.A00 == c179538cD.A00 && this.A01 == c179538cD.A01) {
                    C1290065y c1290065y = this.A05;
                    C1290065y c1290065y2 = c179538cD.A05;
                    if (c1290065y != null) {
                        if (c1290065y.equals(c1290065y2)) {
                        }
                    } else if (c1290065y2 != null) {
                        return false;
                    }
                    C21060A0n c21060A0n = this.A04;
                    C21060A0n c21060A0n2 = c179538cD.A04;
                    if (c21060A0n != null) {
                        if (!c21060A0n.equals(c21060A0n2)) {
                            return false;
                        }
                    } else if (c21060A0n2 != null) {
                        return false;
                    }
                    if (this.A02 != c179538cD.A02 || this.A03 != c179538cD.A03 || this.A06 != c179538cD.A06) {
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
        return EnumC472725y.DRAWABLE;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        return new C82S();
    }
}
