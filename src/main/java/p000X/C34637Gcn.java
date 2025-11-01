package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyShareSheetModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.rooms.SpeakeasyRoomShareIntentModel;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.Gcn */
/* loaded from: classes7.dex */
public final class C34637Gcn implements CallerContextable {
    public static final String __redex_internal_original_name = "SpeakeasyRoomShareSender";
    public C0M4 A00;
    public C1Ae A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;

    /* JADX WARN: Removed duplicated region for block: B:100:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ListenableFuture A00(FbUserSession fbUserSession, BroadcastFlowIntentModel broadcastFlowIntentModel, C33932FyL c33932FyL, ImmutableList immutableList, String str) {
        String str2;
        ThreadKey threadKey;
        int i;
        Object[] objArr;
        C2AC c2acA00;
        AbstractC93764aE.A0k(0, fbUserSession, immutableList, c33932FyL);
        C24750yX.A0G(str, 5);
        SpeakeasyShareSheetModel speakeasyShareSheetModel = ((SpeakeasyRoomShareIntentModel) broadcastFlowIntentModel).A00;
        if (speakeasyShareSheetModel == null) {
            return AbstractC76803hP.A0E(false);
        }
        if (!speakeasyShareSheetModel.A0F) {
            ImmutableMap immutableMap = c33932FyL.A00;
            str2 = (immutableMap.containsKey("SHARE_ROOM_TO_FACEBOOK_ID") ? immutableMap.get("SHARE_ROOM_TO_FACEBOOK_ID") : FKH.INCOMPLETE) != FKH.COMPLETE ? "CUSTOM" : "FRIENDS_AND_CUSTOM";
        }
        String str3 = speakeasyShareSheetModel.A0D;
        C24750yX.A0C(str3);
        String str4 = speakeasyShareSheetModel.A0C;
        C24750yX.A0C(str4);
        String str5 = speakeasyShareSheetModel.A03.A02;
        C24750yX.A0C(str5);
        SettableFuture settableFutureA0f = C18N.A0f();
        ((C185128nE) AbstractC93754aD.A0m(this.A01, fbUserSession, 67152)).A04(new C209629xy(FOQ.A03, speakeasyShareSheetModel.A00, str3, null, null, "send_as_message", AnonymousClass001.A0x(), immutableList.size()));
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ThreadKey threadKeyA0m = ECF.A0m(c4ggA0e);
            C8BX c8bx = (C8BX) AbstractC93754aD.A0m(this.A01, fbUserSession, 65989);
            C24750yX.A0F(threadKeyA0m);
            ThreadKey threadKey2 = threadKeyA0m;
            C24750yX.A0G(threadKeyA0m, 1);
            if (!ThreadKey.A0Y(threadKeyA0m)) {
                C273418w.A0G(c8bx.A01);
                if (C31481Sx.A00()) {
                    threadKey = threadKeyA0m;
                    threadKey2 = threadKey;
                } else {
                    if (ThreadKey.A0q(threadKeyA0m)) {
                        c2acA00 = ((C184918mp) C273418w.A0D(c8bx.A00)).A01(threadKeyA0m.A02);
                    } else {
                        if (ThreadKey.A0m(threadKeyA0m)) {
                            c2acA00 = ((C184918mp) C273418w.A0D(c8bx.A00)).A00(threadKeyA0m.A04);
                        }
                        threadKey = threadKeyA0m;
                        threadKey2 = threadKey;
                    }
                    threadKey = (ThreadKey) c2acA00.get();
                    if (threadKey != null) {
                        threadKey2 = threadKey;
                    }
                }
            }
            if (threadKey2.A15() && C18N.A1X(C273418w.A09(this.A05), 36314743058539287L)) {
                String strA0Y = AbstractC18140lj.A0Y(AbstractC33265Fmf.A00(str4), "https://", "");
                String str6 = ((C3MV) C273418w.A0D(this.A06)).A03().A02;
                C24750yX.A0C(str6);
                A6P a6p = (A6P) this.A00.get();
                boolean zEquals = str6.equals(str5);
                Resources resourcesA06 = AbstractC93744aC.A06(this.A04);
                if (zEquals) {
                    i = 2132033326;
                    objArr = new Object[]{str6, strA0Y};
                } else {
                    i = 2132033325;
                    objArr = new Object[]{str6, str5, strA0Y};
                }
                AbstractC85763z2.A01(new H8A(11), ((C463822g) AbstractC93754aD.A0m(this.A01, fbUserSession, 65767)).A02(null, a6p.A0J(fbUserSession, threadKey2, resourcesA06.getString(i, objArr)), null, C51R.A9L, false, false), C273418w.A0E(this.A03));
            } else {
                builderA0x.add((Object) threadKeyA0m);
            }
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        if (immutableListA01.isEmpty()) {
            ECG.A1S(settableFutureA0f, true);
            return settableFutureA0f;
        }
        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
        C4GG c4ggA0e2 = C18N.A0e(immutableListA01);
        while (c4ggA0e2.hasNext()) {
            builderA0x2.add((Object) C18O.A0g(ECF.A0m(c4ggA0e2)));
        }
        ImmutableList.m410of();
        ImmutableList immutableListBuild = builderA0x2.build();
        C2N6.A07(immutableListBuild, "invitedList");
        String str7 = EnumC32517FNt.SINGLE_STEP.mValue;
        C2N6.A07(str7, "creationFlowVersion");
        String str8 = FOP.A01.mValue;
        C2N6.A07(str8, "clientActionSource");
        C2N6.A07(str8, "clientActionSource");
        C2N6.A07(str7, "creationFlowVersion");
        C2N6.A07(immutableListBuild, "invitedList");
        C32710FZp c32710FZp = (C32710FZp) C273418w.A0D(this.A02);
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        EZI ezi = new EZI(56);
        ezi.A0A("room_id", str3);
        ezi.A0A("invitee_type_to_update", str2);
        ezi.A0A(AbstractC76793hO.A00(525), str);
        ezi.A0B("added_invitee_ids", immutableListBuild);
        ezi.A0A("client_action_source", str8);
        ezi.A0A("creation_flow_version", str7);
        ezi.A07("skip_invite_message_send", false);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "data");
        C273418w.A0J(this.A07, EDM.A00(settableFutureA0f, 74), ECJ.A0Z(c32710FZp.A02, ECW.A01(new C22538AnI(16, fbUserSession, c32710FZp), 38), ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31295EkF.class, "SpeakeasyRoomUpdateInviteListGraphQL", null, "data", "fbandroid", -104766573, 192, 2355381763L, 2355381763L, false, true)), 3527223753976444L)));
        return settableFutureA0f;
    }
}
