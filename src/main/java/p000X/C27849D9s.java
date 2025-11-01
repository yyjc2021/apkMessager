package p000X;

import com.facebook.messaging.communitymessaging.invitelink.model.CommunityMessagingInviteLinkData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingJoinFlowEntrypoint;
import com.facebook.msys.mci.PrivacyContext;
import com.facebook.msys.mci.PrivacyContextCoding;
import com.facebook.msys.mci.TransportAgnosticLogging;

/* renamed from: X.D9s */
/* loaded from: classes6.dex */
public final class C27849D9s {
    public long A00;
    public long A01;
    public String A02;
    public final C273418w A03 = AbstractC165607oQ.A0P();
    public final PrivacyContext A04;

    public C27849D9s() {
        PrivacyContext privacyContextNewPrivacyContextWithTransportKeyNative = PrivacyContextCoding.newPrivacyContextWithTransportKeyNative(null, "FBLegacyBroker");
        C24750yX.A0C(privacyContextNewPrivacyContextWithTransportKeyNative);
        this.A04 = privacyContextNewPrivacyContextWithTransportKeyNative;
    }

    public static final long A00(CommunityMessagingFbGroupType communityMessagingFbGroupType) {
        int iOrdinal = communityMessagingFbGroupType.ordinal();
        if (iOrdinal == 0) {
            return 0L;
        }
        if (iOrdinal == 1) {
            return 1L;
        }
        if (iOrdinal == 2) {
            return 2L;
        }
        throw C18N.A16();
    }

    public static final long A01(CommunityMessagingFbGroupType communityMessagingFbGroupType, Integer num) {
        if (communityMessagingFbGroupType == CommunityMessagingFbGroupType.A02 || communityMessagingFbGroupType == CommunityMessagingFbGroupType.A04) {
            return -1L;
        }
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == 0) {
            return 0L;
        }
        if (iIntValue != 1) {
            return iIntValue == 2 ? 2L : 0L;
        }
        return 1L;
    }

    public static final long A02(CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint) {
        if (communityMessagingJoinFlowEntrypoint == null) {
            return -1L;
        }
        switch (communityMessagingJoinFlowEntrypoint.ordinal()) {
            case 0:
                return 0L;
            case 1:
                return 1L;
            case 2:
                return 2L;
            case 3:
                return 3L;
            case 4:
                return 4L;
            case 5:
                return 5L;
            case 6:
                return 6L;
            case 7:
            case 8:
            case 9:
            case 10:
            case 12:
            case 17:
            case 18:
            case 19:
            case 20:
            default:
                return -1L;
            case 11:
                return 7L;
            case 13:
                return 8L;
            case 14:
                return 9L;
            case 15:
                return 10L;
            case 16:
                return 11L;
            case 21:
                return 14L;
            case 22:
                return 15L;
        }
    }

    public final void A03(Pj8 pj8, CommunityMessagingInviteLinkData communityMessagingInviteLinkData, CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint, Integer num, long j) {
        C24750yX.A0G(num, 2);
        String strA0z = AbstractC22358AkJ.A0z(communityMessagingInviteLinkData.A0C);
        String strA0z2 = AbstractC22358AkJ.A0z(communityMessagingInviteLinkData.A0A);
        boolean zA1W = C18O.A1W(communityMessagingInviteLinkData.A07, C0RG.A01);
        Integer num2 = communityMessagingInviteLinkData.A09;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        C24750yX.A0C(communityMessagingFbGroupType);
        Long l = communityMessagingInviteLinkData.A0B;
        String string = l != null ? l.toString() : null;
        FLX flx = communityMessagingInviteLinkData.A03;
        C24750yX.A0C(flx);
        long jA01 = this.A01 != 0 ? C273418w.A01(this.A03) - this.A01 : 0L;
        String str = this.A02;
        this.A02 = null;
        if (str != null && strA0z != null) {
            PrivacyContext privacyContext = this.A04;
            long jA00 = A00(communityMessagingFbGroupType);
            long jA02 = A02(communityMessagingJoinFlowEntrypoint);
            long jA05 = AbstractC22363AkO.A05(flx.ordinal());
            Long lValueOf = Long.valueOf(jA01);
            long jA012 = A01(communityMessagingFbGroupType, num2);
            long j2 = num.intValue() != 0 ? 1L : 0L;
            long jA002 = AbstractC26324Cbb.A00(pj8);
            Object[] objArr = new Object[56];
            Long lA0Z = C18O.A0Z();
            Long lValueOf2 = Long.valueOf(j);
            Integer numA11 = AbstractC165607oQ.A11();
            System.arraycopy(new Object[]{0, lA0Z, (byte) 0, lValueOf2, numA11, lA0Z, (byte) 0, strA0z2, numA11, lA0Z, (byte) 1, strA0z, 0, lA0Z, (byte) 1, Long.valueOf(jA00), 0, lA0Z, (byte) 1, Long.valueOf(jA02), numA11, lA0Z, (byte) 0, string, 0, lA0Z, (byte) 0}, 0, objArr, 0, 27);
            System.arraycopy(new Object[]{-1L, 0, lA0Z, (byte) 1, Long.valueOf(jA05), 22, lA0Z, (byte) 0, lValueOf, numA11, lA0Z, (byte) 1, str, 0, lA0Z, (byte) 0, Long.valueOf(jA012), 2, lA0Z, (byte) 1, Boolean.valueOf(zA1W), 0, lA0Z, (byte) 0, Long.valueOf(j2), 0, lA0Z}, 0, objArr, 27, 27);
            System.arraycopy(new Object[]{(byte) 0, Long.valueOf(jA002)}, 0, objArr, 54, 2);
            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 14, objArr, AbstractC26666Cha.A00);
        }
        this.A01 = 0L;
    }

    public final void A04(Pj8 pj8, CommunityMessagingInviteLinkData communityMessagingInviteLinkData, CommunityMessagingJoinFlowEntrypoint communityMessagingJoinFlowEntrypoint, boolean z) {
        System.out.println(this.A00);
        String strA0z = AbstractC22358AkJ.A0z(communityMessagingInviteLinkData.A0C);
        String strA0z2 = AbstractC22358AkJ.A0z(communityMessagingInviteLinkData.A0A);
        boolean zA1W = C18O.A1W(communityMessagingInviteLinkData.A07, C0RG.A01);
        Integer num = communityMessagingInviteLinkData.A09;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = communityMessagingInviteLinkData.A05;
        C24750yX.A0C(communityMessagingFbGroupType);
        Long l = communityMessagingInviteLinkData.A0B;
        String string = l != null ? l.toString() : null;
        FLX flx = communityMessagingInviteLinkData.A03;
        C24750yX.A0C(flx);
        long jA01 = this.A00 == 0 ? 0L : C273418w.A01(this.A03) - this.A00;
        String strA0s = AbstractC93754aD.A0s(AbstractC066106z.A00());
        this.A02 = strA0s;
        if (strA0s != null && strA0z != null) {
            PrivacyContext privacyContext = this.A04;
            long jA00 = A00(communityMessagingFbGroupType);
            long jA02 = A02(communityMessagingJoinFlowEntrypoint);
            long j = z ? 0L : 1L;
            long jA05 = AbstractC22363AkO.A05(flx.ordinal());
            Long lValueOf = Long.valueOf(jA01);
            long jA012 = A01(communityMessagingFbGroupType, num);
            long jA002 = AbstractC26324Cbb.A00(pj8);
            Object[] objArr = new Object[56];
            Integer numA11 = AbstractC165607oQ.A11();
            System.arraycopy(new Object[]{0, 0L, (byte) 0, -1L, numA11, 0L, (byte) 0, strA0z2, numA11, 0L, (byte) 1, strA0z, 0, 0L, (byte) 1, Long.valueOf(jA00), 0, 0L, (byte) 1, Long.valueOf(jA02), numA11, 0L, (byte) 0, string, 0, 0L, (byte) 0}, 0, objArr, 0, 27);
            System.arraycopy(new Object[]{Long.valueOf(j), 0, 0L, (byte) 1, Long.valueOf(jA05), 22, 0L, (byte) 0, lValueOf, numA11, 0L, (byte) 1, strA0s, 0, 0L, (byte) 0, Long.valueOf(jA012), 2, 0L, (byte) 1, Boolean.valueOf(zA1W), 0, 0L, (byte) 0, -1L, 0, 0L}, 0, objArr, 27, 27);
            System.arraycopy(new Object[]{(byte) 0, Long.valueOf(jA002)}, 0, objArr, 54, 2);
            TransportAgnosticLogging.logTalEventToPipe(privacyContext, 0, false, 14, objArr, AbstractC26668Chc.A00);
        }
        this.A00 = 0L;
    }
}
