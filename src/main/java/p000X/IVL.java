package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IVL extends AbstractC63432tz {
    public static final EnumC39772Iuf A0A = EnumC39772Iuf.A02;
    public static final EnumC39772Iuf A0B = EnumC39772Iuf.A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39772Iuf A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public EnumC39772Iuf A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JOR A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC78183kB A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    public IVL() {
        super("QuicksilverNotification");
        this.A02 = A0B;
        this.A03 = A0A;
        this.A00 = 12;
    }

    public static C38387IJk A05(C41681s6 c41681s6) {
        IVL ivl = new IVL();
        C38387IJk c38387IJk = new C38387IJk(ivl, c41681s6, 0, 0);
        c38387IJk.A03 = new String[]{"fbUserSession", "shouldCenterText", "shouldShowCloseButton", "text"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        c38387IJk.A02 = bitSetA1D;
        c38387IJk.A01 = ivl;
        c38387IJk.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38387IJk;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        JOR jor;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == 706766902 && (jor = (JOR) AbstractC22354AkF.A0v(c89744Gn)) != null) {
            JUP jup = jor.A00;
            View view = jup.A02;
            if (view != null) {
                view.removeCallbacks(jup.A07);
            }
            jup.A07.run();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x013a  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        FbUserSession fbUserSession = this.A01;
        String str = this.A07;
        boolean z = this.A09;
        boolean z2 = this.A08;
        int i2 = this.A00;
        EnumC39772Iuf enumC39772Iuf = this.A03;
        InterfaceC78183kB interfaceC78183kB = this.A06;
        InterfaceC78183kB interfaceC78183kB2 = this.A05;
        EnumC39772Iuf enumC39772Iuf2 = this.A02;
        JOR jor = this.A04;
        boolean zA0U = C24750yX.A0U(c41681s6, fbUserSession);
        AbstractC93744aC.A1L(enumC39772Iuf, 6, enumC39772Iuf2);
        Context contextA00 = C41681s6.A00(c41681s6);
        if (C28231Dh.A01(contextA00, 115096) == null) {
            return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        C28u c28u = C28u.CENTER;
        anonymousClass273A01.A2R(c28u);
        anonymousClass273A01.A21(AnonymousClass277.HORIZONTAL, 2132344837);
        anonymousClass273A01.A1O(C01882._name_removed__res_0x7f19001f);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        if (interfaceC78183kB2 == null) {
            if (interfaceC78183kB == null) {
                i = 0;
            } else {
                anonymousClass273A012.A1z(AnonymousClass277.RIGHT, 2132344837);
                i = 28;
            }
        } else if (interfaceC78183kB != null) {
            anonymousClass273A012.A1z(AnonymousClass277.RIGHT, 2132344837);
            i = 52;
        }
        anonymousClass273A012.A0h(i);
        if (interfaceC78183kB2 != null) {
            AnonymousClass334 anonymousClass334A05 = C2KA.A05(c41681s6);
            anonymousClass334A05.A2O(fbUserSession);
            anonymousClass334A05.A2P(interfaceC78183kB2);
            anonymousClass334A05.A1A(C01882._name_removed__res_0x7f190020);
            anonymousClass334A05.A1K(C01882._name_removed__res_0x7f190020);
            anonymousClass334A05.A16(C01903.facecast_white_circle);
            anonymousClass334A05.A1P(C01882._name_removed__res_0x7f190008);
            anonymousClass334A05.A0R();
            anonymousClass334A05.A1z(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190009);
            anonymousClass273A012.A2O(anonymousClass334A05);
        }
        if (interfaceC78183kB != null) {
            AnonymousClass334 anonymousClass334A052 = C2KA.A05(c41681s6);
            anonymousClass334A052.A2O(fbUserSession);
            anonymousClass334A052.A2P(interfaceC78183kB);
            anonymousClass334A052.A1A(C01882._name_removed__res_0x7f190020);
            anonymousClass334A052.A1K(C01882._name_removed__res_0x7f190020);
            anonymousClass334A052.A16(C01903.facecast_white_circle);
            anonymousClass334A052.A1P(C01882._name_removed__res_0x7f190008);
            anonymousClass273A012.A2O(anonymousClass334A052);
        }
        anonymousClass273A01.A2O(anonymousClass273A012);
        C26u c26uA0h = AbstractC36436HSr.A0h(c41681s6, null, zA0U ? 1 : 0);
        if (str == null) {
            str = "";
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(AbstractC22354AkF.A0U(contextA00));
        int iOrdinal = enumC39772Iuf.ordinal();
        U9Q u9q = iOrdinal != 2 ? iOrdinal != 1 ? C29V.A09 : EnumC84673wg.A08 : C29V.A0B;
        C29T c29t = (i2 == 12 || i2 != 16) ? C29T.A05 : C29T.A0C;
        C2HE c2heA0h = AbstractC22359AkK.A0h(c41681s6, migColorSchemeA0o, str, zA0U ? 1 : 0);
        c2heA0h.A2o(c29t);
        c2heA0h.A2n(u9q);
        c26uA0h.A2O(c2heA0h);
        if (z2) {
            c26uA0h.A2R(c28u);
        }
        anonymousClass273A01.A2O(c26uA0h);
        if (z) {
            int i3 = C01892.ic_close_button;
            C89744Gn c89744GnA0G = c41681s6.A0G(IVL.class, "QuicksilverNotification", new Object[]{jor}, 706766902);
            int i4 = C01872._name_removed__res_0x7f180237;
            C29Y c29y = C29X.A02;
            anonymousClass273A01.A2P(new C25029BpK(c89744GnA0G, AbstractC165637oT.A0U(C61692qy.A01(null, C0RG.A08, "quicksilver_close_notification_button", 2), c41681s6.A0P(2132031288), zA0U ? 1 : 0), i3, i4, 36, zA0U ? 1 : 0, 112));
        }
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        JOR jor = this.A04;
        InterfaceC78183kB interfaceC78183kB = this.A05;
        FbUserSession fbUserSession = this.A01;
        Float fA0o = AbstractC22355AkG.A0o();
        EnumC39772Iuf enumC39772Iuf = this.A02;
        Boolean boolA0g = C18N.A0g();
        return new Object[]{jor, interfaceC78183kB, null, fbUserSession, fA0o, null, enumC39772Iuf, boolA0g, Boolean.valueOf(this.A08), Boolean.valueOf(this.A09), boolA0g, boolA0g, this.A07, this.A03, Integer.valueOf(this.A00), this.A06};
    }
}
