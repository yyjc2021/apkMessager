package p000X;

import com.facebook.messaging.communitymessaging.model.CommunityExtraData;

/* renamed from: X.D2g */
/* loaded from: classes6.dex */
public final class C27745D2g {
    public final C273418w A00 = C273318u.A00(83050);

    public static void A00(C27745D2g c27745D2g, CommunityExtraData communityExtraData, EnumC28011By enumC28011By, Integer num, Long l, String str, int i) throws NumberFormatException {
        String str2;
        String str3;
        long j;
        long j2;
        C56332fO c56332fO;
        String str4;
        C24750yX.A0G(num, 1);
        AbstractC33037Fip abstractC33037Fip = AbstractC33037Fip.$redex_init_class;
        int iOrdinal = enumC28011By.ordinal();
        if (iOrdinal != 16) {
            if (iOrdinal != 17) {
                str2 = "CommunityMemberFragmentLoggingUtil";
                str3 = "FolderName was neither COMMUNITY_FOLDER nor COMMUNITY_CHANNELS";
            } else {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c27745D2g.A00);
                CNQ cnq = i == 1 ? CNQ.ADMIN_MOD : CNQ.ALL;
                if (communityExtraData == null || str == null || l == null) {
                    str2 = "CommunityMemberFragmentLoggingUtil";
                    str3 = "Encountered an unexpected null communityId, groupId, threadId, or loggingSessionId while preparing to log.";
                } else {
                    j = Long.parseLong(communityExtraData.A07);
                    j2 = communityExtraData.A00;
                    CNP cnp = CNP.CM_CHANNEL;
                    int iIntValue = num.intValue();
                    InterfaceC12540aG interfaceC12540aGA03 = C273418w.A03(((C26782CjT) c0m4A0I.get()).A00);
                    if (iIntValue == 0) {
                        c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA03, "msgr_member_list_session_start"), 164);
                        if (!C0JZ.A00(c56332fO)) {
                            return;
                        } else {
                            c56332fO.A08(cnp, "entry_point");
                        }
                    } else if (iIntValue != 1) {
                        c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA03, "msgr_member_list_tab_click"), 165);
                        if (!C0JZ.A00(c56332fO)) {
                            return;
                        }
                        c56332fO.A08(cnq, "tab");
                        c56332fO.A0C("session_id", str);
                        c56332fO.A0B("thread_id", l);
                        l = Long.valueOf(j2);
                        str4 = "community_id";
                    } else {
                        c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA03, "msgr_member_list_session_end"), 163);
                        if (!C0JZ.A00(c56332fO)) {
                            return;
                        }
                    }
                    c56332fO.A0C("session_id", str);
                    c56332fO.A0B("community_id", Long.valueOf(j2));
                    str4 = "thread_id";
                }
            }
            C18960nH.A0E(str2, str3);
            return;
        }
        C0M4 c0m4A0I2 = AbstractC165607oQ.A0I(c27745D2g.A00);
        CNQ cnq2 = i == 1 ? CNQ.ADMIN_MOD : CNQ.ALL;
        if (communityExtraData == null || str == null) {
            str2 = "CommunityMemberFragmentLoggingUtil";
            str3 = "Encountered an unexpected null communityId, groupId, or loggingSessionId while preparing to log.";
            C18960nH.A0E(str2, str3);
            return;
        }
        j = Long.parseLong(communityExtraData.A07);
        j2 = communityExtraData.A00;
        CNP cnp2 = CNP.CM_GROUP;
        int iIntValue2 = num.intValue();
        InterfaceC12540aG interfaceC12540aGA032 = C273418w.A03(((C26782CjT) c0m4A0I2.get()).A00);
        if (iIntValue2 == 0) {
            c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA032, "msgr_member_list_session_start"), 164);
            if (!C0JZ.A00(c56332fO)) {
                return;
            } else {
                c56332fO.A08(cnp2, "entry_point");
            }
        } else if (iIntValue2 != 1) {
            c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA032, "msgr_member_list_tab_click"), 165);
            if (!C0JZ.A00(c56332fO)) {
                return;
            } else {
                c56332fO.A08(cnq2, "tab");
            }
        } else {
            c56332fO = new C56332fO(C18O.A0A(interfaceC12540aGA032, "msgr_member_list_session_end"), 163);
            if (!C0JZ.A00(c56332fO)) {
                return;
            }
        }
        c56332fO.A0C("session_id", str);
        l = Long.valueOf(j2);
        str4 = "community_id";
        c56332fO.A0B(str4, l);
        c56332fO.A0B("group_id", Long.valueOf(j));
        c56332fO.Beo();
    }
}
