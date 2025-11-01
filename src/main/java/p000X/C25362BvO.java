package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.BvO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25362BvO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A01;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A03;

    @Comparable(type = 12)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C89744Gn A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public BOE A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    public C25362BvO() {
        super("CoplayEditPermissionsAppVisibilityComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -1370976166) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Boolean boolValueOf = Boolean.valueOf(((C27090Coh) obj).A01);
            Object[] objArr = c89744Gn.A03;
            Object obj2 = objArr[0];
            C89744Gn c89744Gn2 = (C89744Gn) objArr[1];
            C18O.A1L(c41681s6, 0, c89744Gn2);
            if (boolValueOf != null && boolValueOf.booleanValue()) {
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC165627oS.A0W(obj2, 0), "updateState:CoplayEditPermissionsAppVisibilityComponent.updateAppVisibilityState");
                }
                c89744Gn2.A00(new C4b5());
                return null;
            }
        } else if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C25523Bxz c25523Bxz = (C25523Bxz) AbstractC165617oR.A0K(c41681s6);
        FbUserSession fbUserSession = this.A00;
        BOE boe = this.A05;
        C89744Gn c89744Gn = this.A03;
        C89744Gn c89744Gn2 = this.A02;
        C89744Gn c89744Gn3 = this.A01;
        C89744Gn c89744Gn4 = this.A04;
        String str = c25523Bxz.A00;
        boolean zA1W = AbstractC93744aC.A1W(fbUserSession);
        AbstractC22363AkO.A0u(2, boe, c89744Gn, c89744Gn2, c89744Gn3);
        AbstractC22360AkL.A1Q(c89744Gn4, str);
        MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66204);
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0P();
        c26uA00.A11(24.0f);
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorSchemeA0d, zA1W ? 1 : 0);
        AbstractC165607oQ.A1P(c41681s6, c2heA0n, 2132021037);
        c2heA0n.A2V();
        c2heA0n.A2c();
        c2heA0n.A2O(Layout.Alignment.ALIGN_NORMAL);
        AbstractC165607oQ.A1L(c26uA00, c2heA0n);
        c26uA00.A2P(AbstractC26354Cc6.A00(fbUserSession, c45761zkA0O, c41681s6, c89744Gn3, boe, migColorSchemeA0d, "EVERYONE", str));
        c26uA00.A2P(AbstractC26354Cc6.A00(fbUserSession, c45761zkA0O, c41681s6, c89744Gn, boe, migColorSchemeA0d, "FRIENDS_AND_MUTUAL_GAME_PLAYERS", str));
        c26uA00.A2P(AbstractC26354Cc6.A00(fbUserSession, c45761zkA0O, c41681s6, c89744Gn2, boe, migColorSchemeA0d, "FRIENDS", str));
        return AbstractC165607oQ.A0X(c26uA00, AbstractC26354Cc6.A00(fbUserSession, c45761zkA0O, c41681s6, c89744Gn4, boe, migColorSchemeA0d, "ONLY_ME", str));
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25523Bxz();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C25523Bxz) abstractC64162vT).A00 = this.A06;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A05, this.A00, this.A06, this.A01, this.A02, this.A03, this.A04};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }
}
