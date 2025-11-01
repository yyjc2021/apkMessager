package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;

/* renamed from: X.2JN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2JN extends AbstractC63432tz {
    public final Drawable A00;
    public final int A01;
    public final int A02;

    public C2JN(Drawable drawable, int i, int i2) {
        super("DrawableComponent");
        this.A00 = drawable;
        this.A02 = i;
        this.A01 = i2;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C24750yX.A0G(obj, 1);
        ((C2K6) obj).A02(this.A02, this.A01);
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
        return new C2K6();
    }
}
