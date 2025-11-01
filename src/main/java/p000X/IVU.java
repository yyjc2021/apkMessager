package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R$dimen.C01882;

/* loaded from: classes8.dex */
public final class IVU extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58462jc A01;
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 2)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC164787ml[] A04;
    public static final MigColorScheme A06 = LightColorScheme.A00();
    public static final C29T A05 = C29T.A03;

    public IVU() {
        super("MarketplaceBannerActionBarComponent");
        this.A03 = A06;
    }

    public static AnonymousClass273 A05(C41681s6 c41681s6, InterfaceC164787ml interfaceC164787ml, MigColorScheme migColorScheme, int i) {
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2v(false);
        c2heA05.A2o(A05);
        c2heA05.A2U();
        c2heA05.A2q(interfaceC164787ml.BK2(c41681s6.A0C));
        c2heA05.A2p(migColorScheme);
        c2heA05.A2g(1);
        C2H9 c2h9A2N = c2heA05.A2N();
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2P(c2h9A2N);
        anonymousClass273A01.A1m(null);
        anonymousClass273A01.A1Q(AbstractC50172Iv.A03(AbstractC36437HSs.A09(r1, C01882._name_removed__res_0x7f19000d), migColorScheme.BCJ(), migColorScheme.AbE()));
        anonymousClass273A01.A1a(c41681s6.A0G(IVU.class, "MarketplaceBannerActionBarComponent", new Object[]{Integer.valueOf(i), interfaceC164787ml}, -40421984));
        anonymousClass273A01.A1l(null);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A1P(C01882._name_removed__res_0x7f19000d);
        anonymousClass273A01.A0s(10.0f);
        return anonymousClass273A01;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == -1954158930) {
            c89744Gn.A00.A00.A0I();
            C272118f.A01(131098);
            throw AnonymousClass001.A0R("canShowTooltip");
        }
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -40421984) {
            C41681s6 c41681s6 = c89744Gn.A00.A00;
            Object[] objArr = c89744Gn.A03;
            int iA0N = AbstractC36437HSs.A0N(objArr, 0);
            InterfaceC164787ml interfaceC164787ml = (InterfaceC164787ml) objArr[1];
            C1GB c1gb = c41681s6.A02;
            if (c1gb != null && (c89744Gn2 = ((IVU) c1gb).A02) != null) {
                String str = iA0N == 0 ? "MESSENGER_BANNER_PRIMARY_BUTTON" : iA0N == 1 ? "MESSENGER_BANNER_SECONDARY_BUTTON" : null;
                C40727JPw c40727JPw = new C40727JPw();
                c40727JPw.A00 = interfaceC164787ml;
                c40727JPw.A01 = str;
                c89744Gn2.A00(c40727JPw);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        c41681s6.A0I();
        InterfaceC164787ml[] interfaceC164787mlArr = this.A04;
        MigColorScheme migColorScheme = this.A03;
        C272118f.A01(131098);
        Context context = c41681s6.A0C;
        Resources resources = context.getResources();
        int iA0J = AbstractC36435HSq.A0J(resources, C01882._name_removed__res_0x7f19000d);
        int iA00 = (int) (AbstractC165617oR.A00(resources, resources.getConfiguration().screenWidthDp) + 0.5f);
        int length = interfaceC164787mlArr.length;
        for (InterfaceC164787ml interfaceC164787ml : interfaceC164787mlArr) {
            if ((AbstractC22358AkJ.A06(interfaceC164787ml.BK2(context)) * ((int) (C0CS.A04(resources, AbstractC49822Hj.A03(A05).textSizeSp) * 0.75d))) + (iA0J * 2) > iA00 / 2) {
                C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                c26uA01.A2R(C28u.STRETCH);
                for (int i = 0; i < length; i++) {
                    c26uA01.A2O(A05(c41681s6, interfaceC164787mlArr[i], migColorScheme, i));
                }
                return c26uA01.A00;
            }
        }
        AnonymousClass273 anonymousClass273A0S = AbstractC22353AkE.A0S(c41681s6);
        anonymousClass273A0S.A2R(C28u.STRETCH);
        for (int i2 = 0; i2 < length; i2++) {
            AnonymousClass273 anonymousClass273A05 = A05(c41681s6, interfaceC164787mlArr[i2], migColorScheme, i2);
            int i3 = 2132344837;
            if (i2 >= length - 1) {
                i3 = 0;
            }
            anonymousClass273A05.A1z(AnonymousClass277.RIGHT, i3);
            anonymousClass273A05.A0q(100.0f / length);
            anonymousClass273A0S.A2O(anonymousClass273A05);
        }
        return anonymousClass273A0S.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38708IVx();
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C38708IVx) abstractC64162vT).A00 = new C57162hE();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A03, this.A00, this.A01};
    }
}
