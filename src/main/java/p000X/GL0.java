package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.messaging.rtc.links.api.VideoChatLinkRingableParticipant;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkParticipant;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyRoomOptionsModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyTopicModel;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GL0 {
    public final Context A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C40611px A03;
    public final User A04;

    public GL0(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A02 = C273318u.A01(context, 98757);
        this.A04 = (User) AbstractC272018e.A07(context, 66265);
        this.A03 = (C40611px) C1C7.A02(context, fbUserSession, 66479);
    }

    public static final void A00(View view, GL0 gl0, Integer num, String str, String str2) {
        String str3;
        String str4;
        String str5;
        ImmutableList immutableListBuild;
        String str6;
        Integer num2 = num;
        FbUserSession fbUserSession = gl0.A01;
        Context context = gl0.A00;
        C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context, fbUserSession, 68187);
        C40611px c40611px = gl0.A03;
        String strA09 = c40611px.A09();
        if (strA09 == null) {
            strA09 = "";
        }
        C8JM.A09(c8jm, "rooms_incall_invite_people_tap", strA09, str);
        C78353kW c78353kW = C78343kV.A03;
        c78353kW.A05("VideoChatLinksAnalyticsLogger", "Event: %s., Link: %s, Surface: %s", "rooms_incall_invite_people_tap", strA09, str);
        GCj gCj = new GCj();
        VideoChatLink videoChatLink = c40611px.A01;
        if (videoChatLink == null || (str3 = videoChatLink.A0M) == null) {
            str3 = "";
        }
        gCj.A01(str3);
        VideoChatLink videoChatLink2 = c40611px.A01;
        if (videoChatLink2 == null || (str4 = videoChatLink2.A0E) == null) {
            str4 = "";
        }
        gCj.A00(str4);
        ((C33877FxR) AbstractC29061Hl.A04(context, fbUserSession, 66070)).A00 = true;
        if (num == null) {
            num2 = C0RG.A00;
        }
        FOP fop = FOP.A02;
        C2N6.A07(num2, "audiencePickerOption");
        String strA092 = c40611px.A09();
        if (strA092 == null) {
            strA092 = "";
        }
        User user = gl0.A04;
        C2N6.A07(user, "loggedInUser");
        VideoChatLink videoChatLink3 = c40611px.A01;
        if (videoChatLink3 == null || (str5 = videoChatLink3.A0H) == null) {
            str5 = "";
        }
        C2N6.A07(str5, "roomId");
        SpeakeasyTopicModel speakeasyTopicModel = new SpeakeasyTopicModel(gCj);
        ImmutableList.Builder builder = ImmutableList.builder();
        ImmutableList.Builder builder2 = ImmutableList.builder();
        ImmutableList immutableList = c40611px.A02;
        if (immutableList == null) {
            immutableListBuild = ImmutableList.m410of();
        } else {
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                User user2 = ((VideoChatLinkRingableParticipant) C18N.A0o(c4ggA0e)).A00;
                String str7 = user2.A17;
                String strA0z = AbstractC22353AkE.A0z(user2);
                ECF.A1X(strA0z);
                builder2.add((Object) new CallLinkParticipant(str7, strA0z, null));
            }
            immutableListBuild = builder2.build();
        }
        C24750yX.A0C(immutableListBuild);
        builder.addAll(immutableListBuild);
        C4FH c4fh = (C4FH) AbstractC29061Hl.A04(context, fbUserSession, 65714);
        c4fh.AdH();
        C4GG c4ggA0e2 = C18N.A0e(c4fh.AdH());
        while (c4ggA0e2.hasNext()) {
            C8MC c8mc = (C8MC) C18N.A0o(c4ggA0e2);
            String str8 = c8mc.A07;
            if (str8 == null) {
                str8 = "";
            }
            String str9 = c8mc.A03.A03;
            ECF.A1X(str8);
            builder.add((Object) new CallLinkParticipant(str9, str8, null));
        }
        ImmutableList immutableListBuild2 = builder.build();
        C0CW c0cwA00 = C0CW.A01.A00(null);
        Object objA0R = AbstractC93744aC.A0R(ECF.A15());
        Object obj = c0cwA00.A00;
        if (obj != null) {
            objA0R = obj;
        }
        ImmutableMap immutableMap = (ImmutableMap) objA0R;
        C2N6.A07(immutableMap, "roomsInvitedNotJoinedUserActionsMap");
        C2N6.A07(str2, "broadcastFlowEntryPoint");
        ImmutableList immutableListM410of = ImmutableList.m410of();
        ImmutableList immutableListM410of2 = ImmutableList.m410of();
        UserKey userKeyA08 = c40611px.A08();
        if (userKeyA08 == null || (str6 = userKeyA08.f3830id) == null) {
            str6 = "";
        }
        C2N6.A07(str6, "linkCreatorId");
        SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = new SpeakeasyRoomOptionsModel();
        speakeasyRoomOptionsModel.A00 = false;
        speakeasyRoomOptionsModel.A01 = false;
        speakeasyRoomOptionsModel.A02 = true;
        speakeasyRoomOptionsModel.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        SpeakeasyShareSheetModel speakeasyShareSheetModel = new SpeakeasyShareSheetModel(fop, null, new CallLinkModel(null, speakeasyRoomOptionsModel, immutableListM410of, immutableListM410of2, null, null, "", null, str6, "", "", null, "", "", "", "", 0, 0L, 0L, false, false, false, false, false, false), speakeasyTopicModel, user, immutableListBuild2, null, immutableMap, num2, null, str2, "edit_mode", strA092, str5, false, false);
        if (((C49W) AbstractC29061Hl.A04(context, fbUserSession, 65713)).BYq()) {
            AbstractC165627oS.A0v(((C8GQ) AbstractC29061Hl.A04(context, fbUserSession, 68174)).A00).A0j(C0RG.A0C, "InviteParticipantLauncher_pause_camera");
        }
        try {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            FVV fvv = (FVV) C273418w.A0D(gl0.A02);
            Context contextA0B = AbstractC93734aB.A0B(view);
            C24750yX.A0G(interfaceC875145mA00, 2);
            Intent intentA03 = AbstractC76803hP.A03();
            intentA03.putExtra("ShareType", "ShareType.speakeasyRoomShareType");
            intentA03.putExtra("parcelable_share_extras", speakeasyShareSheetModel);
            intentA03.putExtra(AbstractC76793hO.A00(67), true);
            Intent intentA00 = ((C32911Fee) C273418w.A0D(fvv.A01)).A00(contextA0B, intentA03, fbUserSession, false);
            EW4 ew4 = new EW4();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("fragment_host_intent", intentA00);
            ew4.setArguments(bundleA0G);
            interfaceC875145mA00.DA5(ew4, EW4.__redex_internal_original_name);
        } catch (Exception e) {
            c78353kW.A01("InviteParticipantLauncher", "Cannot open invitation flow", e, new Object[0]);
        }
    }

    public final void A01(View view) {
        C24750yX.A0G(view, 0);
        A02(view, null, "call_controls_meetups_drawer", "rooms_incall_invite");
    }

    public final void A02(View view, Integer num, String str, String str2) {
        C8QY c8qy = (C8QY) C273318u.A05(this.A00, 66427);
        if (c8qy.A02()) {
            c8qy.A01(new GzC(view, this, num, str, str2));
        } else {
            A00(view, this, num, str, str2);
        }
    }
}
