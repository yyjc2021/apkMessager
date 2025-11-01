package p000X;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.96L */
/* loaded from: classes5.dex */
public final class C96L extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C96O A02;

    public C96L() {
        super("OutlineOverlay");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C96G c96g = (C96G) obj;
        int i = this.A00;
        int i2 = this.A01;
        C96O c96o = this.A02;
        C18O.A1M(c96g, 1, c96o);
        c96g.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        float f = i2;
        Paint paint = c96g.A02;
        if (f != paint.getStrokeWidth()) {
            paint.setStrokeWidth(f);
            c96g.A01 = true;
            c96g.invalidateSelf();
        }
        if (c96o.equals(c96g.A00)) {
            return;
        }
        c96g.A00 = c96o;
        c96g.A01 = true;
        c96g.invalidateSelf();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0022, code lost:
    
        if (r1.equals(r0) == false) goto L35;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C96L c96l = (C96L) c1gb;
                if (this.A00 == c96l.A00) {
                    C96O c96o = this.A02;
                    C96O c96o2 = c96l.A02;
                    if (c96o == null) {
                        if (c96o2 != null) {
                            return false;
                        }
                    }
                    if (this.A01 != c96l.A01) {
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
        return new C96G();
    }
}
