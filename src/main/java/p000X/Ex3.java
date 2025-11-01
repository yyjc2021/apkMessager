package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Ex3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public View.OnClickListener A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public HRK A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2H9 A04;

    public Ex3() {
        super("CallInfoLobbyDetailsLayout");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        int i;
        C1GB c1gbA2N;
        ImmutableList immutableListAXQ;
        int i2;
        FbUserSession fbUserSession = this.A01;
        C2H9 c2h9 = this.A04;
        MigColorScheme migColorScheme = this.A03;
        HRK hrk = this.A02;
        View.OnClickListener onClickListener = this.A00;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, hrk);
        C24750yX.A0G(onClickListener, 5);
        Object objA05 = AbstractC272018e.A05(82449);
        C271918d c271918dA00 = C271918d.A00(148140);
        K4Z k4z = (K4Z) C272118f.A01(115091);
        C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0Y(1.0f);
        c26uA01.A15(migColorScheme.AeB());
        c26uA01.A0g(400.0f);
        C51762Ra c51762RaA05 = C2RZ.A05(c41681s6);
        c51762RaA05.A2P(migColorScheme.Aw9());
        c51762RaA05.A1K(C01882._name_removed__res_0x7f19000b);
        c51762RaA05.A1A(C01882._name_removed__res_0x7f19001f);
        C28u c28u = C28u.CENTER;
        c51762RaA05.A1o(c28u);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.TOP;
        c51762RaA05.A1z(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        AnonymousClass277 anonymousClass2772 = AnonymousClass277.BOTTOM;
        c51762RaA05.A1z(anonymousClass2772, C01882._name_removed__res_0x7f19001b);
        c51762RaA05.A16(C01903.active_drawer_sheet_drag_bar_background);
        c26uA01.A2P(c51762RaA05.A2N());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A2Q(c28u);
        anonymousClass273A01.A2V();
        anonymousClass273A01.A1s(anonymousClass2772, 16.0f);
        anonymousClass273A01.A2P(c2h9);
        c26uA01.A2O(anonymousClass273A01);
        C51762Ra c51762RaA052 = C2RZ.A05(c41681s6);
        c51762RaA052.A2P(migColorScheme.Aw9());
        c51762RaA052.A15(migColorScheme.Aw9());
        c51762RaA052.A0a(0.8f);
        c51762RaA052.A0L();
        c51762RaA052.A1o(C28u.STRETCH);
        c26uA01.A2P(c51762RaA052.A2N());
        if (hrk.Aym() != null) {
            throw AnonymousClass001.A0R("getMeetingDescription");
        }
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        ECF.A1R(c2heA05, enumC45451zD, anonymousClass277);
        c2heA05.A2q(c41681s6.A0P(2132024816));
        c2heA05.A2X();
        c2heA05.A2V();
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A06;
        c2heA05.A1L(enumC45451zD2.sizeRes);
        c2heA05.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA01, c2heA05);
        if (hrk.Aym() != null) {
            C26D.A01(c41681s6, null, 0);
            c271918dA00.get();
            throw AnonymousClass001.A0R("getMeetingStart");
        }
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        String strA0u = AbstractC165617oR.A0u(c41681s6, hrk.Ah0(), 2132024804);
        if (hrk.BVG()) {
            i = 2132024801;
        } else {
            if (hrk.BOt() != null) {
                throw AnonymousClass001.A0R("getName");
            }
            i = 2132024819;
        }
        String strA0P = c41681s6.A0P(i);
        SY2 sy2 = SY2.A9X;
        C24750yX.A0G(k4z, 5);
        Drawable drawableA02 = k4z.A02(C41681s6.A00(c41681s6), sy2);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A1L(enumC45451zD2.sizeRes);
        EnumC45451zD enumC45451zD3 = EnumC45451zD.A04;
        ECF.A1R(anonymousClass273A012, enumC45451zD3, anonymousClass277);
        anonymousClass273A012.A2R(C28u.FLEX_START);
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        c2ggA05.A2T(drawableA02);
        c2ggA05.A2P(migColorScheme.BOc());
        ECF.A1R(c2ggA05, EnumC45451zD.A09, anonymousClass277);
        c2ggA05.A0D();
        anonymousClass273A012.A2P(c2ggA05.A00);
        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1Q(c2heA052, strA0u);
        AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
        ECF.A1R(c2heA052, enumC45451zD3, anonymousClass2773);
        c2heA052.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA013, c2heA052);
        C2HE c2heA053 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1P(c2heA053, strA0P);
        ECF.A1R(c2heA053, enumC45451zD3, anonymousClass2773);
        c2heA053.A2p(migColorScheme);
        AbstractC165607oQ.A1L(c26uA013, c2heA053);
        anonymousClass273A012.A2O(c26uA013);
        AbstractC165607oQ.A1K(c26uA012, anonymousClass273A012);
        c26uA01.A2O(c26uA012);
        C24750yX.A0G(objA05, 4);
        C24750yX.A0G(c36571hz, 5);
        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
        c26uA014.A0Y(1.0f);
        c26uA014.A0Z(1.0f);
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
        C24750yX.A0D(interfaceC90634Ku);
        c26uA014.A2P(C1086158i.A00(c41681s6, new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, c41681s6.A0P(2132024805), null, null, null, 1, 0L, false)));
        if (hrk.AXP() <= 0 || (immutableListAXQ = hrk.AXQ()) == null) {
            C2HE c2heA054 = C2H9.A05(c41681s6, 0);
            AbstractC22358AkJ.A1Q(c2heA054, c41681s6.A0P(2132024818));
            ECF.A1R(c2heA054, enumC45451zD, anonymousClass2773);
            c2heA054.A2p(migColorScheme);
            c1gbA2N = c2heA054.A2N();
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListAXQ);
            Iterator<E> it = immutableListAXQ.iterator();
            while (it.hasNext()) {
                User userA0Z = C18N.A0Z(it);
                C24750yX.A0F(userA0Z);
                C24750yX.A0G(userA0Z, 3);
                C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
                String str = userA0Z.A0a.displayName;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                c1083656wA0c.A08(str);
                ECG.A1N(c1083656wA0c, userA0Z.A17);
                c1083656wA0c.A05(migColorScheme);
                c1083656wA0c.A08 = c36571hz.A0K(userA0Z.A0n);
                WorkUserForeignEntityInfo workUserForeignEntityInfo = userA0Z.A0p;
                String str2 = workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A01 : null;
                WorkUserInfo workUserInfo = userA0Z.A0q;
                if (workUserInfo == null || C24750yX.areEqual(str2, "ROOMS_GUEST") || C24750yX.areEqual(str2, "LIMITED_ACCOUNT") || C24750yX.areEqual(str2, "RP4SMB_GUEST") || C24750yX.areEqual(str2, "IS_EXTERNAL") || C24750yX.areEqual(str2, "EXTERNAL_ACCOUNT")) {
                    if ((workUserForeignEntityInfo != null ? workUserForeignEntityInfo.A00 : null) == EnumC28091Ch.FOREIGN) {
                        i2 = 2132032345;
                    } else if (workUserInfo == null || workUserInfo.A01 == null) {
                        i2 = 2132032344;
                    }
                    String strA0P2 = c41681s6.A0P(i2);
                    String str3 = workUserInfo != null ? workUserInfo.A01 : null;
                    C110035Du c110035Du = new C110035Du();
                    c110035Du.A02 = strA0P2;
                    c110035Du.A01 = str3;
                    c110035Du.A00 = migColorScheme;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c1083656wA0c.A02 = c110035Du;
                }
                arrayListA1R.add(AbstractC22353AkE.A0W(c1083656wA0c));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
            C2Sd c2SdA05 = C2SV.A05(c41681s6);
            AbstractC22352AkD.A1I(c41681s6);
            C22600AoJ c22600AoJ = new C22600AoJ();
            c22600AoJ.A00 = fbUserSession;
            if (immutableListCopyOf != null) {
                ECJ.A0n(c22600AoJ).add(immutableListCopyOf);
            }
            c2SdA05.A2W(c22600AoJ);
            c2SdA05.A2a(true);
            c2SdA05.A0Y(1.0f);
            c1gbA2N = c2SdA05.A2N();
        }
        AbstractC22355AkG.A1C(c26uA014, c26uA01, c1gbA2N);
        C26u c26uA015 = C26D.A01(c41681s6, null, 0);
        C22824AsI c22824AsIA05 = C22825AsJ.A05(c41681s6);
        c22824AsIA05.A2M(true);
        c22824AsIA05.A2L("");
        c22824AsIA05.A2Q(2132024802);
        c22824AsIA05.A01.A03 = onClickListener;
        c22824AsIA05.A2R(migColorScheme);
        c26uA015.A2O(c22824AsIA05);
        c26uA015.A0L();
        AbstractC165617oR.A1J(c26uA015, enumC45451zD, anonymousClass2772);
        c26uA01.A2P(c26uA015.A00);
        C26u c26uA016 = C26D.A01(c41681s6, null, 0);
        c26uA016.A0L();
        AbstractC165617oR.A1J(c26uA016, enumC45451zD, anonymousClass2772);
        c26uA01.A2O(c26uA016);
        C26T c26t = c26uA01.A00;
        C22594AoD c22594AoDA05 = C22593AoC.A05(c41681s6);
        AbstractC165617oR.A1A(c22594AoDA05);
        c22594AoDA05.A2R(12.0f);
        c22594AoDA05.A2S(migColorScheme.Abf());
        c22594AoDA05.A2P();
        c22594AoDA05.A2Y(c26t);
        return c22594AoDA05.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A03, this.A02, this.A01, this.A04};
    }
}
