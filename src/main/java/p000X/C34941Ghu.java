package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ghu */
/* loaded from: classes7.dex */
public final class C34941Ghu implements L0J {
    public static final String __redex_internal_original_name = "FriendsTabFragment$7$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C30214EDj A01;
    public final /* synthetic */ EJ2 A02;

    public C34941Ghu(C30214EDj c30214EDj, EJ2 ej2, long j) {
        this.A01 = c30214EDj;
        this.A02 = ej2;
        this.A00 = j;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    @Override // p000X.L0J
    public void BxF(Object obj) throws NumberFormatException {
        C145666r4 c145666r4;
        String strValueOf;
        FbUserSession fbUserSession;
        String str;
        FriendsTabFragment friendsTabFragment = this.A01.A00;
        ((C40691qE) friendsTabFragment.A0i.get()).A01(C18M.A00(46));
        EJ2 ej2 = this.A02;
        if (ej2.A05 == EnumC32461FLd.A03) {
            C30220EDr c30220EDr = (C30220EDr) friendsTabFragment.A07.get();
            FbUserSession fbUserSession2 = friendsTabFragment.A03;
            ECH.A1V(fbUserSession2);
            AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30491EPw.A00(ECH.A08(c30220EDr.A03)), "inbox2_click");
            if (abstractC62122riA0G.A0C()) {
                ECJ.A0t(abstractC62122riA0G, C30220EDr.A01(ej2), "i");
            }
            C81393qD c81393qD = (C81393qD) C273418w.A0D(c30220EDr.A00);
            long j = ej2.A04;
            String str2 = ej2.A09;
            if (ECJ.A1R(c81393qD)) {
                C81393qD.A02(fbUserSession2, c81393qD, "tab", "story", str2, 4, -1, 3, j);
            }
        }
        FriendsSubTabTag friendsSubTabTag = friendsTabFragment.A0L;
        if (friendsSubTabTag != null && (friendsSubTabTag == FriendsSubTabTag.A02 || friendsSubTabTag == FriendsSubTabTag.A05)) {
            friendsTabFragment.A1Y(friendsTabFragment.A1X(), this.A00);
            return;
        }
        EE7 ee7 = friendsTabFragment.A0T;
        if (ee7 != null) {
            EE6 ee6 = ee7.A00.A00;
            C18N.A19();
            C1YE c1ye = ee6.A00;
            c1ye.A05("messaging.montage.viewer.launcher.MontageViewerLauncherSpec", "canLaunchViewer");
            c1ye.A00();
        }
        long j2 = this.A00;
        String str3 = ej2.A09;
        EnumC143056mU enumC143056mUA1X = friendsTabFragment.A1X();
        AnonymousClass644 anonymousClass644B13 = friendsTabFragment.A0O.B13();
        ImmutableList immutableListM410of = anonymousClass644B13 != null ? anonymousClass644B13.A00.A00 : ImmutableList.m410of();
        if (C0DB.A01(immutableListM410of)) {
            c145666r4 = (C145666r4) friendsTabFragment.A10.get();
            strValueOf = String.valueOf(j2);
            fbUserSession = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession);
            str = "empty ranked items";
        } else {
            FV2 fv2A00 = ((C3LE) friendsTabFragment.A11.get()).A00(immutableListM410of, j2);
            if (!fv2A00.A01.isEmpty()) {
                if (friendsTabFragment.A0a) {
                    return;
                }
                friendsTabFragment.A0a = true;
                C145666r4 c145666r42 = (C145666r4) friendsTabFragment.A10.get();
                FbUserSession fbUserSession3 = friendsTabFragment.A03;
                Preconditions.checkNotNull(fbUserSession3);
                C34365GKb c34365GKbA02 = c145666r42.A02(fbUserSession3, enumC143056mUA1X);
                c34365GKbA02.A0L = fv2A00.A01;
                c34365GKbA02.A01 = fv2A00.A00;
                c34365GKbA02.A0G = str3;
                c34365GKbA02.A04 = friendsTabFragment.A1C;
                AbstractC30342EIz c22647Ap9 = friendsTabFragment.A0S;
                if (c22647Ap9 == null) {
                    c22647Ap9 = new C22647Ap9(friendsTabFragment);
                    friendsTabFragment.A0S = c22647Ap9;
                }
                c34365GKbA02.A09 = c22647Ap9;
                c34365GKbA02.A02(friendsTabFragment.getChildFragmentManager());
                return;
            }
            c145666r4 = (C145666r4) friendsTabFragment.A10.get();
            strValueOf = String.valueOf(j2);
            fbUserSession = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession);
            str = "empty play queue";
        }
        c145666r4.A03(fbUserSession, enumC143056mUA1X, strValueOf, str);
    }
}
