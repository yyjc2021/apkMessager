package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.Buv */
/* loaded from: classes6.dex */
public final class C25333Buv extends AbstractC63432tz {
    public C25333Buv() {
        super("HaloSettingsMount");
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
        C25243Bsw c25243Bsw = new C25243Bsw(context, null);
        c25243Bsw.A01 = AnonymousClass016.A01(new C90W(18, context, c25243Bsw));
        c25243Bsw.A00 = C273318u.A01(context, 66204);
        AbstractC165627oS.A1J(AbstractC22354AkF.A0a(c25243Bsw), c25243Bsw, false);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25243Bsw;
    }
}
