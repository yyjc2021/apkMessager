package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class Ex6 extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C33842Fwk A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    public Ex6() {
        super("PageContactsListItemComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0070  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String strA0m;
        boolean z;
        String strA0r;
        FbUserSession fbUserSession = this.A02;
        int i = this.A00;
        C58462jc c58462jc = this.A03;
        int i2 = this.A01;
        MigColorScheme migColorScheme = this.A05;
        C33842Fwk c33842Fwk = this.A04;
        C24750yX.A0I(c41681s6, fbUserSession);
        C24750yX.A0G(c33842Fwk, 6);
        C33838Fwg c33838Fwg = (C33838Fwg) C272118f.A01(99582);
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        if (c58462jc == null || (strA0m = c58462jc.A0m()) == null || migColorScheme == null) {
            return new C479929i();
        }
        C58H c58hA05 = C58G.A05(c41681s6);
        Context contextA00 = C41681s6.A00(c41681s6);
        String str = ((FbUserSessionImpl) fbUserSession).A02;
        String strA0l = c58462jc.A0l();
        AbstractC93744aC.A1L(c36571hz, 8, c33838Fwg);
        C51332Ox c51332OxA0L = c36571hz.A0L(C18N.A0a(strA0m), EnumC51172Oe.A0T);
        AbstractC272018e.A05(98587);
        if (i2 <= 0 || !C18P.A1O()) {
            z = false;
        } else {
            z = true;
            if (!C18N.A1X(C1CO.A08(), 36317607799829185L)) {
            }
        }
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = Long.parseLong(strA0m);
        c1083656wA0c.A08 = c51332OxA0L;
        if (strA0l == null) {
            strA0l = "";
        }
        c1083656wA0c.A08(strA0l);
        if (z) {
            strA0r = AbstractC22360AkL.A0r(contextA00.getResources(), i2, R.plurals._name_removed__res_0x7f1200dc);
            C24750yX.A0C(strA0r);
        } else {
            strA0r = null;
        }
        c1083656wA0c.A07(strA0r);
        c1083656wA0c.A05(migColorScheme);
        c1083656wA0c.A04 = new C35589Guq(fbUserSession, c33838Fwg, c33842Fwk, strA0m, str, i);
        c1083656wA0c.A06(z ? AbstractC93734aB.A0y(C109295Ay.A00(migColorScheme)) : ImmutableList.m410of());
        c58hA05.A2P(AbstractC22353AkE.A0W(c1083656wA0c));
        return c58hA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A03, this.A02, Integer.valueOf(this.A00), this.A04, Integer.valueOf(this.A01)};
    }
}
