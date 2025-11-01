package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Buu */
/* loaded from: classes6.dex */
public final class C25332Buu extends AbstractC63432tz {
    public C25332Buu() {
        super("HaloScreenSharingMount");
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            return c1gb != null && getClass() == c1gb.getClass();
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
        C25246Bsz c25246Bsz = new C25246Bsz(context, null);
        c25246Bsz.A02 = AnonymousClass016.A01(new EGH(c25246Bsz, 38));
        c25246Bsz.A00 = C273318u.A01(c25246Bsz.getContext(), 66204);
        c25246Bsz.A01 = new Cn0(c25246Bsz);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(c25246Bsz), c25246Bsz, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25246Bsz;
    }
}
