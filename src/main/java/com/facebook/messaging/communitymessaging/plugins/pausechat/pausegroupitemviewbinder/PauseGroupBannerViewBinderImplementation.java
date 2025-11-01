package com.facebook.messaging.communitymessaging.plugins.pausechat.pausegroupitemviewbinder;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PauseCommunityBottomSheetFragment;
import com.facebook.messaging.communitymessaging.pausechat.pausecommunitybottomsheet.PausedCommunityBottomSheetModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22601AoK;
import p000X.AbstractC272018e;
import p000X.AbstractC81593qX;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C1083656w;
import p000X.C18N;
import p000X.C18P;
import p000X.C1DM;
import p000X.C24750yX;
import p000X.C26808Cjt;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C28051Cd;
import p000X.C29969E3k;
import p000X.C41681s6;
import p000X.C58G;
import p000X.C58H;
import p000X.C5EA;
import p000X.CHG;
import p000X.EnumC45451zD;
import p000X.InterfaceC877646s;
import p000X.SIS;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PauseGroupBannerViewBinderImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C41681s6 A03;

    public final C26T A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        SIS sis = (SIS) interfaceC877646s;
        C26808Cjt c26808Cjt = (C26808Cjt) AbstractC272018e.A05(82267);
        String str = sis.A00;
        C0X0 c0x0 = this.A01;
        C24750yX.A0G(str, 0);
        C24750yX.A0G(c0x0, 1);
        C0M4 c0m4 = c26808Cjt.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
        C28051Cd c28051Cd = C1DM.A0v;
        if (!fbSharedPreferencesA0R.Ac7(c28051Cd, false)) {
            PausedCommunityBottomSheetModel pausedCommunityBottomSheetModel = new PausedCommunityBottomSheetModel();
            pausedCommunityBottomSheetModel.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (!c0x0.A1S()) {
                CHG chg = MigBottomSheetDialogFragment.A00;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putParcelable("PausedCommunityBottomSheetModel", new OpaqueParcelable(pausedCommunityBottomSheetModel));
                PauseCommunityBottomSheetFragment pauseCommunityBottomSheetFragment = new PauseCommunityBottomSheetFragment();
                pauseCommunityBottomSheetFragment.setArguments(bundleA0G);
                pauseCommunityBottomSheetFragment.A0x(c0x0, "PauseCommunityBottomSheetFragment");
                C18P.A14(c0m4, c28051Cd, true);
            }
        }
        C41681s6 c41681s6 = this.A03;
        C26u c26uA00 = C26D.A00(c41681s6);
        C58H c58hA05 = C58G.A05(c41681s6);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        c1083656wA0c.A00 = -1631960093L;
        c1083656wA0c.A08(c41681s6.A0P(2132030125));
        c1083656wA0c.A01();
        c1083656wA0c.A07(c41681s6.A0P(2132030124));
        c1083656wA0c.A05(migColorScheme);
        int iBCk = migColorScheme.BCk();
        Context context = this.A00;
        c1083656wA0c.A02(new C5EA(iBCk, AbstractC81593qX.A04(C18N.A0F(context), 10.0f), AbstractC81593qX.A04(C18N.A0F(context), 10.0f)));
        AbstractC22601AoK.A02(c58hA05, c1083656wA0c, migColorScheme, ImmutableList.builder(), "");
        EnumC45451zD enumC45451zD = EnumC45451zD.A03;
        AbstractC165617oR.A1H(c58hA05, enumC45451zD);
        AbstractC165617oR.A1L(c58hA05, new C29969E3k(40, sis, this));
        c26uA00.A2P(c58hA05.A2N());
        AbstractC165617oR.A1C(c26uA00, enumC45451zD);
        return c26uA00.A00;
    }
}
