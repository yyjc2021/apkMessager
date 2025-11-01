package p000X;

import com.facebook.messaging.dataclasses.threadmetadata.ThreadMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.commmunitymessaging.role.participantmetadata.CommunityRoleParticipantMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;

/* renamed from: X.73e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1515373e implements InterfaceC164047lU {
    public static final C1515373e A00 = new C1515373e();
    public static final AnonymousClass289 A01 = C1515473f.A00;

    @Override // p000X.InterfaceC164047lU
    public /* bridge */ /* synthetic */ InterfaceC876546f A4l(ThreadMetadata threadMetadata, InterfaceC165077nI interfaceC165077nI, InterfaceC162797jO interfaceC162797jO, Capabilities capabilities, C5W0 c5w0) {
        HeterogeneousMap heterogeneousMapA02;
        CommunityRoleParticipantMetadata communityRoleParticipantMetadata;
        C24750yX.A0G(capabilities, 2);
        if (((c5w0 == null || (heterogeneousMapA02 = c5w0.A02()) == null || (communityRoleParticipantMetadata = (CommunityRoleParticipantMetadata) heterogeneousMapA02.A00(CommunityRoleParticipantMetadata.A01)) == null) ? null : communityRoleParticipantMetadata.A00) == EnumC182658ij.A02 || capabilities.A00(223)) {
            return C1515473f.A01;
        }
        return null;
    }

    @Override // p000X.InterfaceC164047lU
    public AnonymousClass289 Auy() {
        return A01;
    }
}
