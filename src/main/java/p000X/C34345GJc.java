package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.invitelink.join.model.GroupInviteLinkData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.InviteLinkShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUIConfigModel;
import com.facebook.orca.R$drawable.C01892;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.GJc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34345GJc {
    public static final C34345GJc A00 = new C34345GJc();

    public final void A00(Context context, Uri uri, FbUserSession fbUserSession, FLX flx, ThreadKey threadKey, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, boolean z, boolean z2) {
        String str8 = str2;
        C5QF c5qf = new C5QF();
        C5QF.A00(c5qf, str);
        Message messageA0g = AbstractC93734aB.A0g(c5qf);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        if (str2 == null) {
            str8 = "";
        }
        if (uri == null) {
            Resources resources = context.getResources();
            uri = ECG.A06(new Uri.Builder().scheme("android.resource").authority(resources.getResourcePackageName(C01892.messenger_logo_light)).appendPath(resources.getResourceTypeName(C01892.messenger_logo_light)).appendPath("messenger_logo_light"));
        }
        int iLongValue = l != null ? (int) l.longValue() : 0;
        GroupInviteLinkData groupInviteLinkData = new GroupInviteLinkData();
        groupInviteLinkData.A0I = false;
        groupInviteLinkData.A0J = false;
        groupInviteLinkData.A07 = str5;
        groupInviteLinkData.A08 = null;
        groupInviteLinkData.A09 = null;
        groupInviteLinkData.A0A = str7;
        groupInviteLinkData.A0B = null;
        groupInviteLinkData.A01 = 0L;
        groupInviteLinkData.A0C = null;
        groupInviteLinkData.A0D = str6;
        groupInviteLinkData.A03 = uri;
        groupInviteLinkData.A0K = false;
        groupInviteLinkData.A0L = false;
        groupInviteLinkData.A0M = false;
        groupInviteLinkData.A02 = 0L;
        groupInviteLinkData.A0E = str;
        groupInviteLinkData.A04 = flx;
        groupInviteLinkData.A00 = iLongValue;
        groupInviteLinkData.A0F = str3;
        groupInviteLinkData.A0N = false;
        groupInviteLinkData.A05 = threadKey;
        groupInviteLinkData.A06 = null;
        groupInviteLinkData.A0G = str8;
        groupInviteLinkData.A0H = Collections.unmodifiableSet(hashSetA0x);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!z && !z2) {
            GDE gde = (GDE) C28231Dh.A01(context, 99999);
            NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03(str4);
            Intent intentA08 = AnonymousClass001.A08("com.facebook.orca.notify.SECURE_VIEW");
            AbstractC93734aB.A1H(intentA08, "fb-messenger://share");
            intentA08.putExtra("ShareType", "ShareType.inviteLinkShareType");
            intentA08.putExtra("parcelable_share_extras", groupInviteLinkData);
            intentA08.putExtra("trigger2", navigationTriggerA03);
            intentA08.putExtra("message", AbstractC157347Zq.A01(messageA0g));
            AbstractC22362AkN.A15(context, intentA08, gde.A00);
            return;
        }
        NavigationTrigger navigationTriggerA032 = NavigationTrigger.A03(str4);
        InviteLinkShareIntentModel inviteLinkShareIntentModel = new InviteLinkShareIntentModel();
        inviteLinkShareIntentModel.A04 = true;
        inviteLinkShareIntentModel.A01 = messageA0g;
        inviteLinkShareIntentModel.A03 = AbstractC93734aB.A13(messageA0g);
        inviteLinkShareIntentModel.A02 = navigationTriggerA032;
        inviteLinkShareIntentModel.A00 = groupInviteLinkData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA03 = AbstractC76803hP.A03();
        intentA03.putExtra("ShareType", "ShareType.inviteLinkShareType");
        intentA03.putExtra("extra_share_model", inviteLinkShareIntentModel);
        BroadcastFlowUIConfigModel broadcastFlowUIConfigModel = new BroadcastFlowUIConfigModel();
        broadcastFlowUIConfigModel.A00 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        intentA03.putExtra("extra_config_ui_model", broadcastFlowUIConfigModel);
        intentA03.putExtra(AbstractC76793hO.A00(67), true);
        if (z) {
            intentA03.putExtra("extra_sharable_link_options_config", z);
        }
        if (z2) {
            intentA03.putExtra("extra_share_to_facebook_options_config", z);
        }
        AbstractC10200Or.A09(context, ((C32911Fee) AbstractC272018e.A07(context, 100013)).A00(context, intentA03, fbUserSession, false));
    }
}
