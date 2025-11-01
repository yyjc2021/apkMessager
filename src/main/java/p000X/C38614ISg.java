package p000X;

import android.content.Context;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import redex.C$StoreFenceHelper;

/* renamed from: X.ISg, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38614ISg extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_OFFSET)
    public int A00;

    public C38614ISg() {
        super("FireOverlay");
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37230Hku c37230Hku = (C37230Hku) obj;
        int i = this.A00;
        C24750yX.A0G(c37230Hku, 1);
        C37106Hid c37106Hid = c37230Hku.A00;
        if (c37106Hid.A00 != i) {
            c37106Hid.A00 = i;
            c37106Hid.A01 = true;
            c37106Hid.invalidateSelf();
        }
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        return this == c1gb || (c1gb != null && getClass() == c1gb.getClass() && this.A00 == ((C38614ISg) c1gb).A00);
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C24750yX.A0G(context, 0);
        C37106Hid c37106Hid = new C37106Hid(context);
        C37230Hku c37230Hku = new C37230Hku(context, null, 0);
        c37230Hku.A00 = c37106Hid;
        c37230Hku.A01 = new C41617JkX(c37230Hku, AbstractC36435HSq.A1L(c37230Hku, 1));
        c37106Hid.setCallback(c37230Hku);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37230Hku;
    }
}
