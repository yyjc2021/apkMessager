package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.invites.settingsurface.InviteFriendSettingActivity;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.user.model.User;
import com.google.common.base.Platform;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* renamed from: X.H8z */
/* loaded from: classes7.dex */
public final class C35961H8z implements C4LW {

    /* renamed from: $t */
    public final int f2053$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;

    public C35961H8z(Object obj, Object obj2, Object obj3, String str, int i) {
        this.f2053$t = i;
        this.A03 = str;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A00 = obj;
    }

    public static Function1 A00(C35961H8z c35961H8z) {
        ((C32907FeZ) c35961H8z.A02).A03.A00((ThreadKey) c35961H8z.A01, c35961H8z.A03);
        return (Function1) c35961H8z.A00;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C62082rd b3l;
        Function1 function1A00;
        switch (this.f2053$t) {
            case 0:
                C24750yX.A0G(th, 0);
                GE3 ge3 = ((GSA) this.A02).A08;
                ge3.A04("tag_fetch_failed", th.getMessage());
                String message = th.getMessage();
                Long l = ge3.A00;
                if (l == null) {
                    C18960nH.A0G("FrxReliabilityLogger", "flowid is null");
                } else {
                    AbstractC93744aC.A0O(ge3.A01).flowEndFail(l.longValue(), "tag_fetch_failed", message);
                    ge3.A00 = null;
                }
                AbstractC22352AkD.A1Q(this.A01);
                return;
            case 1:
                C0X0 c0x0 = (C0X0) this.A01;
                if (!C0A8.A01(c0x0) || c0x0.A0B) {
                    return;
                }
                InviteFriendSettingActivity inviteFriendSettingActivity = (InviteFriendSettingActivity) this.A02;
                if (AnonymousClass001.A1O(AbstractC08530Ft.A00((Context) this.A00, AnonymousClass000.A00(0)))) {
                    CJ5 cj5 = CJ5.A02;
                    String str = this.A03;
                    CJZ cjz = inviteFriendSettingActivity.A01;
                    if (cjz != null) {
                        b3l = AbstractC26506Cef.A00(cj5, cjz, str);
                        inviteFriendSettingActivity.A3H(b3l, false);
                        return;
                    }
                    C24750yX.A0O("inviteEntryPoint");
                    throw C0RU.createAndThrow();
                }
                String str2 = this.A03;
                CJZ cjz2 = inviteFriendSettingActivity.A01;
                if (cjz2 != null) {
                    b3l = new B3l();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("invite_link", str2);
                    bundleA0G.putSerializable(AbstractC22351AkC.A00(26), cjz2);
                    b3l.setArguments(bundleA0G);
                    inviteFriendSettingActivity.A3H(b3l, false);
                    return;
                }
                C24750yX.A0O("inviteEntryPoint");
                throw C0RU.createAndThrow();
            case 2:
                HRT.A00((HRT) this.A00, "Failed to encrypt location");
                return;
            case 3:
                C6WN c6wn = (C6WN) this.A00;
                ((C135256Vv) c6wn.A07.get()).A05(AbstractC93724aA.A00(1371), this.A03);
                C23061AwO c23061AwOA0Y = ECI.A0Y(((C41681s6) this.A01).A0C, c6wn.A06);
                c23061AwOA0Y.A0M(2132025206);
                c23061AwOA0Y.A05(2132025205);
                c23061AwOA0Y.A0A(null);
                AbstractC22355AkG.A17(c23061AwOA0Y);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C18960nH.A0R("MessengerThreadViewOpenHandler", th, "failed to fetch shouldOpenAdvancedCryptOneToOneThreadAsync");
                return;
            case 5:
                C24750yX.A0G(th, 0);
                FbUserSession fbUserSession = ((CU3) this.A02).A00;
                String str3 = this.A03;
                AbstractC22363AkO.A1T(str3 != null ? C18O.A0c(str3) : null, AbstractC22354AkF.A04(fbUserSession, 0), fbUserSession, "biim_private_reply_send_failure");
                ((C4LW) this.A01).onFailure(th);
                D38 d38 = (D38) this.A00;
                C24750yX.A0G(str3, 0);
                d38.A02.remove(str3);
                D38.A00(d38);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                function1A00 = A00(this);
                Object obj = ((th instanceof LGD) && ((LGD) th).error.code == 1915001) ? F2w.A00 : F2v.A00;
                function1A00.invoke(obj);
                return;
            case 7:
                function1A00 = A00(this);
                if (function1A00 == null) {
                    return;
                }
                function1A00.invoke(obj);
                return;
            case 8:
                return;
            default:
                C18960nH.A0Q(C1073952q.__redex_internal_original_name, th, "Unable to fetch server thread key");
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException, Resources.NotFoundException {
        C62082rd b3l;
        Function1 function1A00;
        switch (this.f2053$t) {
            case 0:
                FeedbackSubmissionResult feedbackSubmissionResult = (FeedbackSubmissionResult) obj;
                if (feedbackSubmissionResult != null) {
                    GSA gsa = (GSA) this.A02;
                    gsa.A08.A03("report_completed");
                    GSA.A03(gsa, feedbackSubmissionResult, null, this.A03);
                    return;
                }
                return;
            case 1:
                String str = (String) obj;
                if (str == null) {
                    str = this.A03;
                }
                C0X0 c0x0 = (C0X0) this.A01;
                if (!C0A8.A01(c0x0) || c0x0.A0B) {
                    return;
                }
                InviteFriendSettingActivity inviteFriendSettingActivity = (InviteFriendSettingActivity) this.A02;
                if (AnonymousClass001.A1O(AbstractC08530Ft.A00((Context) this.A00, AnonymousClass000.A00(0)))) {
                    CJ5 cj5 = CJ5.A02;
                    CJZ cjz = inviteFriendSettingActivity.A01;
                    if (cjz != null) {
                        b3l = AbstractC26506Cef.A00(cj5, cjz, str);
                        inviteFriendSettingActivity.A3H(b3l, false);
                        return;
                    }
                    C24750yX.A0O("inviteEntryPoint");
                    throw C0RU.createAndThrow();
                }
                CJZ cjz2 = inviteFriendSettingActivity.A01;
                if (cjz2 != null) {
                    C24750yX.A0G(str, 0);
                    b3l = new B3l();
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putString("invite_link", str);
                    bundleA0G.putSerializable(AbstractC22351AkC.A00(26), cjz2);
                    b3l.setArguments(bundleA0G);
                    inviteFriendSettingActivity.A3H(b3l, false);
                    return;
                }
                C24750yX.A0O("inviteEntryPoint");
                throw C0RU.createAndThrow();
            case 2:
                C24750yX.A0G(obj, 0);
                C34964GiH c34964GiH = (C34964GiH) this.A02;
                String str2 = this.A03;
                String str3 = ((LiveLocationSession) this.A01).A08;
                C24750yX.A0C(str3);
                Object obj2 = this.A00;
                C1OB c1obA02 = C1O9.A02(c34964GiH.A01);
                long jA00 = C273418w.A00(c34964GiH.A02);
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, str2, "thread_key");
                C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, obj, "encrypted_coordinates");
                C06T.A00(c06tA0Q2, Integer.valueOf((int) jA00), "timestamp_ms");
                c06tA0Q.A0I(c06tA0Q2, "live_location_data");
                GraphQlQueryParamSet graphQlQueryParamSetA0E = AbstractC93744aC.A0E(c06tA0Q, str3, "session_id");
                GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0E, "input");
                C1E6.A0E(EDM.A00(obj2, 28), c1obA02.A05(C99824lL.A02(graphQlQueryParamSetA0E, new C84803wu(C31064EgT.class, "LiveLocationShareUpdateMutation", null, "input", "fbandroid", 1232835342, 96, 3731822976L, 3731822976L, false, true)), C1081055s.A01), C4aJ.A00);
                return;
            case 3:
                return;
            case 4:
                if (C18O.A1Y(obj, true)) {
                    ((AdvancedCryptoThreadOpener) AbstractC29061Hl.A06((AnonymousClass473) this.A01, 82943)).A04((Context) this.A00, EnumC28021Bz.A1r, (User) this.A02);
                    return;
                } else {
                    ((C1289265n) AbstractC93744aC.A0c((Context) this.A00, 1, 68269)).A04((FbUserSession) this.A01, (User) this.A02, this.A03);
                    return;
                }
            case 5:
                C24750yX.A0G(obj, 0);
                FbUserSession fbUserSession = ((CU3) this.A02).A00;
                String str4 = this.A03;
                AbstractC22363AkO.A1T(str4 != null ? C18O.A0c(str4) : null, AbstractC22354AkF.A04(fbUserSession, 0), fbUserSession, "biim_private_reply_send_success");
                ((C4LW) this.A01).onSuccess(obj);
                return;
            case 6:
                function1A00 = A00(this);
                break;
            case 7:
                function1A00 = A00(this);
                if (function1A00 == null) {
                    return;
                }
                break;
            case 8:
                String str5 = this.A03;
                if (str5 == null || str5.length() == 0) {
                    return;
                }
                C32756Fax c32756Fax = (C32756Fax) this.A02;
                A6P a6p = (A6P) C273418w.A0D(c32756Fax.A03);
                FbUserSession fbUserSession2 = c32756Fax.A01;
                ((C5QQ) AbstractC29061Hl.A04(c32756Fax.A00, fbUserSession2, 49653)).A0O(C5QV.A1H, a6p.A0J(fbUserSession2, (ThreadKey) this.A01, str5), ((BroadcastFlowIntentModel) this.A00).B1c(), "ContactShareSender");
                return;
            default:
                String str6 = (String) obj;
                C35956H8u c35956H8u = (C35956H8u) this.A00;
                C1073952q c1073952q = (C1073952q) c35956H8u.A01;
                FbUserSession fbUserSession3 = (FbUserSession) c35956H8u.A02;
                C2NK c2nk = (C2NK) ((C0M4) c35956H8u.A04).get();
                ParticipantInfo participantInfo = (ParticipantInfo) c35956H8u.A05;
                String strA00 = c2nk.A00(participantInfo);
                String str7 = participantInfo.A0G.f3830id;
                Message message = (Message) c35956H8u.A03;
                String str8 = message.A1f;
                String strA13 = AbstractC93734aB.A13(message);
                long j = message.A05;
                ThreadKey threadKey = (ThreadKey) c35956H8u.A06;
                boolean zA1C = threadKey.A1C();
                String str9 = this.A03;
                if (Platform.stringIsNullOrEmpty(str9)) {
                    str9 = null;
                }
                ImmutableList immutableList = (ImmutableList) this.A01;
                ImmutableList immutableList2 = (ImmutableList) C18N.A0p(immutableList);
                ImmutableList immutableList3 = (ImmutableList) immutableList.get(1);
                ImmutableList immutableList4 = C1073952q.A0E;
                String strA01 = ((C209239xC) c1073952q.A04.get()).A01(message);
                ImmutableList immutableList5 = message.A10;
                boolean zA15 = threadKey.A15();
                String str10 = c35956H8u.A07;
                int iA00 = C1073952q.A00(message, c1073952q);
                ThreadSummary threadSummary = (ThreadSummary) this.A02;
                Uri uri = threadSummary.A0S;
                String string = uri != null ? uri.toString() : null;
                ImmutableList immutableList6 = (ImmutableList) immutableList.get(2);
                String string2 = Long.toString(threadKey.A05);
                Long l = threadSummary.A1Y;
                C1073952q.A04(fbUserSession3, c1073952q, immutableList2, immutableList3, immutableList5, immutableList6, strA00, str7, str8, strA13, str6, str9, strA01, str10, string, string2, l != null ? ECG.A13(l) : null, c35956H8u.A08, c35956H8u.A09, iA00, j, c35956H8u.A00, zA1C, zA15);
                return;
        }
        function1A00.invoke(F2x.A00);
    }
}
