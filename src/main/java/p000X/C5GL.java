package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

@Deprecated
/* renamed from: X.5GL */
/* loaded from: classes4.dex */
public final class C5GL extends AbstractC63432tz {
    public static final EnumC51172Oe A02 = EnumC51172Oe.A0T;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC51172Oe A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C53612aB A01;

    public C5GL() {
        super("UserBadgeComponent");
        this.A00 = A02;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C53612aB c53612aB = this.A01;
        EnumC51172Oe enumC51172Oe = this.A00;
        AbstractC272018e.A05(16804);
        C53882ac.A00(c41681s6.A0C, enumC51172Oe, c53612aB, (C53892ad) obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L35;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C5GL c5gl = (C5GL) c1gb;
                C53612aB c53612aB = this.A01;
                C53612aB c53612aB2 = c5gl.A01;
                if (c53612aB == null) {
                    if (c53612aB2 != null) {
                        return false;
                    }
                }
                EnumC51172Oe enumC51172Oe = this.A00;
                EnumC51172Oe enumC51172Oe2 = c5gl.A00;
                if (enumC51172Oe != null) {
                    if (!enumC51172Oe.equals(enumC51172Oe2)) {
                        return false;
                    }
                } else if (enumC51172Oe2 != null) {
                    return false;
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
        return new C53892ad(context.getResources());
    }
}
