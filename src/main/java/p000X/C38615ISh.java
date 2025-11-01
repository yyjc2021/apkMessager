package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38615ISh extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_OFFSET)
    public int A00;

    public C38615ISh() {
        super("FireUnderlay");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37231Hkv c37231Hkv = (C37231Hkv) obj;
        int i = this.A00;
        C24750yX.A0G(c37231Hkv, 1);
        C37106Hid c37106Hid = c37231Hkv.A00.A01;
        if (c37106Hid.A00 != i) {
            c37106Hid.A00 = i;
            c37106Hid.A01 = true;
            c37106Hid.invalidateSelf();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        return this == c1gb || (c1gb != null && getClass() == c1gb.getClass() && this.A00 == ((C38615ISh) c1gb).A00);
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C37106Hid c37106Hid = new C37106Hid(context);
        C37231Hkv c37231Hkv = new C37231Hkv(context, null, 0);
        C40192J4g c40192J4g = new C40192J4g();
        c40192J4g.A00 = c37231Hkv;
        c40192J4g.A01 = c37106Hid;
        if (!c37106Hid.A02) {
            c37106Hid.A02 = true;
            c37106Hid.A05.stop();
            c37106Hid.invalidateSelf();
        }
        c37106Hid.A02(true);
        c37106Hid.setCallback(c37231Hkv);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c37231Hkv.A00 = c40192J4g;
        c37231Hkv.A01 = new C41617JkX(c37231Hkv, AbstractC36435HSq.A1L(c37231Hkv, 2));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37231Hkv;
    }
}
