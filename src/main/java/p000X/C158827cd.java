package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import redex.C$StoreFenceHelper;

/* renamed from: X.7cd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C158827cd implements InterfaceC163657ko {
    public AnonymousClass289 A00;
    public C6D5 A01;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    @Override // p000X.InterfaceC163657ko
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC161477hB A4o(FbUserSession fbUserSession, InterfaceC21890AcA interfaceC21890AcA, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities) {
        boolean z;
        HeterogeneousMap heterogeneousMapA02;
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata;
        AbstractC93754aD.A1K(fbUserSession, interfaceC162797jO);
        C24750yX.A0G(interfaceC21890AcA, 4);
        boolean z2 = true;
        int integer = ((ECS) interfaceC162797jO).mResultSet.getInteger(0, 1);
        switch (integer) {
            case MapboxConstants.ANIMATION_DURATION_SHORT /* 150 */:
            case 151:
            case 152:
            case 153:
            case 154:
            case 155:
                break;
            default:
                z2 = false;
                break;
        }
        EnumC182658ij enumC182658ij = null;
        if (!z2) {
            return null;
        }
        C5W0 c5w0A06 = this.A01.A06(interfaceC21890AcA, integer);
        if (c5w0A06 != null && (heterogeneousMapA02 = c5w0A06.A02()) != null && (communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) heterogeneousMapA02.A00(CommunityRoleParticipantMetadata.A01)) != null) {
            enumC182658ij = communityRoleParticipantMetadata.A00;
        }
        if (integer == 151 || integer == 153) {
            z = true;
        } else {
            z = false;
            if (integer == 155) {
            }
        }
        C145906rS c145906rS = new C145906rS();
        c145906rS.A01 = !z;
        c145906rS.A00 = enumC182658ij;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c145906rS;
    }

    @Override // p000X.InterfaceC163657ko
    public AnonymousClass289 Auy() {
        return this.A00;
    }
}
