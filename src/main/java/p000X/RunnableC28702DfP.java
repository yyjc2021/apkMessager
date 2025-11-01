package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;

/* renamed from: X.DfP, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28702DfP implements Runnable {
    public static final String __redex_internal_original_name = "CommunityEditingProfileFragment$saveCommunityProfileChange$1$1$1";
    public final /* synthetic */ CommunityEditingProfileFragment A00;
    public final /* synthetic */ BRF A01;

    public RunnableC28702DfP(CommunityEditingProfileFragment communityEditingProfileFragment, BRF brf) {
        this.A00 = communityEditingProfileFragment;
        this.A01 = brf;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0070  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        boolean z;
        CommunityEditingProfileFragment communityEditingProfileFragment = this.A00;
        C93834aM c93834aM = (C93834aM) C273418w.A0D(communityEditingProfileFragment.A0B);
        LithoView lithoView = communityEditingProfileFragment.A00;
        if (lithoView == null) {
            str = "lithoView";
        } else {
            MigColorScheme migColorScheme = communityEditingProfileFragment.A07;
            if (migColorScheme == null) {
                str = "colorScheme";
            } else {
                c93834aM.A04(lithoView, migColorScheme, AbstractC22354AkF.A0x(communityEditingProfileFragment, 2132020517));
                CommunityEditingProfileFragment.A08(communityEditingProfileFragment);
                D4P d4p = communityEditingProfileFragment.A02;
                if (d4p == null) {
                    str = "communityProfileLogger";
                } else {
                    Community community = communityEditingProfileFragment.A03;
                    str = "community";
                    if (community != null) {
                        long jA0B = AbstractC22357AkI.A0B(community);
                        Community community2 = communityEditingProfileFragment.A03;
                        if (community2 != null) {
                            long jA09 = AbstractC22358AkJ.A09(community2);
                            long jA0B2 = AbstractC22358AkJ.A0B((User) C273418w.A0D(communityEditingProfileFragment.A0A));
                            BRF brf = this.A01;
                            String strValueOf = String.valueOf(brf.A00);
                            String strValueOf2 = String.valueOf(brf.A01);
                            String strValueOf3 = String.valueOf(brf.A06);
                            String str2 = brf.A02;
                            if (str2 != null) {
                                z = str2.length() > 0;
                            }
                            C24750yX.A0G(strValueOf, 3);
                            C18O.A1N(strValueOf2, 4, strValueOf3);
                            D4P.A01(d4p, strValueOf, strValueOf2, strValueOf3, 4, jA0B, jA09, jA0B2, z);
                            return;
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
