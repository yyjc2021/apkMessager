package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationRequestStatus;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.CommunityChannelPrivacyType;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class BPI extends AbstractC878046y {
    public static final C27807D5h A00(C45U c45u) {
        C1Ae c1Ae = new C1Ae(c45u, new int[0]);
        C27807D5h c27807D5h = new C27807D5h();
        c27807D5h.A03 = c1Ae;
        c27807D5h.A05 = AbstractC22354AkF.A0F();
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        c27807D5h.A04 = C273318u.A03(interfaceC76673fl, 82552);
        CommunityChannelPrivacyType communityChannelPrivacyType = CommunityChannelPrivacyType.PUBLIC;
        C17700kr c17700kr = C17700kr.A00;
        c27807D5h.A00 = AbstractC22352AkD.A0B(new ChannelCreationViewState(ChannelCreationRequestStatus.A04, communityChannelPrivacyType, MessengerApprovalMode.A04, null, null, null, null, "", "", null, null, null, null, c17700kr, false, false, false, false));
        C271918d c271918d = new C271918d(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        c27807D5h.A02 = C1BN.A06((InterfaceC90234Iy) c271918d.get());
        c27807D5h.A01 = new DGJ(c27807D5h, 1);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27807D5h;
    }
}
