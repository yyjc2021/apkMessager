package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.communityprofile.CommunityEditingProfileFragment;

/* renamed from: X.Cxy */
/* loaded from: classes6.dex */
public final class C27580Cxy {
    public C27113Cp4 A00;
    public BRF A01;

    public C27580Cxy() {
        BRF brf = new BRF();
        brf.A05 = null;
        brf.A03 = null;
        brf.A00 = null;
        brf.A04 = null;
        brf.A01 = null;
        brf.A06 = null;
        brf.A02 = null;
        this.A01 = brf;
    }

    public final void A00(Long l, String str) {
        BRF brf = this.A01;
        brf.A03 = str;
        brf.A00 = l;
        C27113Cp4 c27113Cp4 = this.A00;
        if (c27113Cp4 != null) {
            CommunityEditingProfileFragment communityEditingProfileFragment = c27113Cp4.A01;
            LithoView lithoView = communityEditingProfileFragment.A00;
            if (lithoView == null) {
                AbstractC22352AkD.A12();
                throw C0RU.createAndThrow();
            }
            lithoView.A11(CommunityEditingProfileFragment.A06(c27113Cp4.A00, communityEditingProfileFragment));
        }
    }

    public final void A01(Long l, String str) {
        BRF brf = this.A01;
        brf.A04 = str;
        brf.A01 = l;
        C27113Cp4 c27113Cp4 = this.A00;
        if (c27113Cp4 != null) {
            CommunityEditingProfileFragment communityEditingProfileFragment = c27113Cp4.A01;
            LithoView lithoView = communityEditingProfileFragment.A00;
            if (lithoView == null) {
                AbstractC22352AkD.A12();
                throw C0RU.createAndThrow();
            }
            lithoView.A11(CommunityEditingProfileFragment.A06(c27113Cp4.A00, communityEditingProfileFragment));
        }
    }
}
