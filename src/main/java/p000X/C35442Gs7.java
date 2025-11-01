package p000X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.facebook.messaging.wellbeing.harmfulcontent.informtreatment.common.data.XMAInformTreatmentParams;
import com.facebook.platform.opengraph.model.OpenGraphActionRobotext;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gs7 */
/* loaded from: classes7.dex */
public final class C35442Gs7 implements InterfaceC36309HNk {
    public static final NavigationTrigger A00 = NavigationTrigger.A03("send_as_message");

    public static String A00(BaseBundle baseBundle, String str) {
        return baseBundle.getString(AbstractC34268GFr.A01(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0329  */
    @Override // p000X.InterfaceC36309HNk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BroadcastFlowIntentModel AIP(Bundle bundle, FbUserSession fbUserSession) throws JSONException {
        String string;
        String string2;
        SendTamXMAMessageParams sendTamXMAMessageParams;
        Share share;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        NavigationTrigger navigationTriggerA06;
        FacebookStoryIntentModel facebookStoryIntentModel;
        C24750yX.A0I(fbUserSession, bundle);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (bundle.getString("share_media_url") != null) {
            arrayListA0t.add(new ShareMedia(ShareMedia.Type.A02, bundle.getString(AbstractC76793hO.A00(655)), null, bundle.getString("share_media_url"), bundle.getString(AbstractC76793hO.A00(697))));
        }
        if (bundle.getString("extra_tracking_codes") != null) {
            string2 = bundle.getString("extra_tracking_codes");
            try {
                string = C18N.A18(new JSONArray(bundle.getString("extra_tracking_codes")).getString(0)).getString("story_attachment_style");
                if (string == null) {
                }
            } catch (JSONException e) {
                C18960nH.A0S("FacebookShareExtrasConverter", e, "Error parsing share content type for fb shares intent");
                string = null;
            }
            String strA00 = AnonymousClass000.A00(79);
            String string8 = !bundle.containsKey(strA00) ? bundle.getString(strA00) : null;
            String string9 = !bundle.containsKey("fb_sharing_logging_share_session_id") ? bundle.getString("fb_sharing_logging_share_session_id") : null;
            String strA002 = AbstractC76793hO.A00(484);
            String string10 = !bundle.containsKey(strA002) ? bundle.getString(strA002) : null;
            String string11 = !bundle.containsKey("navigation_chain") ? bundle.getString("navigation_chain") : null;
            C24750yX.A0C(Collections.emptyList());
            List listEmptyList = Collections.emptyList();
            C24750yX.A0C(listEmptyList);
            String string12 = bundle.getString(AbstractC76793hO.A00(483));
            String string13 = bundle.getString("share_fbid");
            String string14 = bundle.getString("share_title");
            String string15 = bundle.getString("share_caption");
            String string16 = bundle.getString(AbstractC76793hO.A00(656));
            String string17 = bundle.getString(AbstractC76793hO.A00(660));
            OpenGraphActionRobotext openGraphActionRobotext = new OpenGraphActionRobotext(bundle.getString(AbstractC76793hO.A00(659)), C17700kr.A00);
            if (C18N.A1X(C1CO.A08(), 36319222707534963L)) {
                sendTamXMAMessageParams = bundle.getParcelable("share_tam_xma_meta") != null ? (SendTamXMAMessageParams) bundle.getParcelable("share_tam_xma_meta") : null;
            } else {
                if (bundle.isEmpty()) {
                    sendTamXMAMessageParams = null;
                } else {
                    long j = bundle.getLong(AbstractC34268GFr.A01(AbstractC76793hO.A00(706)));
                    int i = bundle.getInt(AbstractC34268GFr.A01(AbstractC76793hO.A00(700)));
                    int i2 = bundle.getInt(AbstractC34268GFr.A01(AbstractC76793hO.A00(711)));
                    int i3 = bundle.getInt(AbstractC34268GFr.A01(AbstractC76793hO.A00(712)));
                    String strA003 = A00(bundle, AbstractC76793hO.A00(714));
                    int i4 = bundle.getInt(AbstractC34268GFr.A01(AbstractC76793hO.A00(709)));
                    int i5 = bundle.getInt(AbstractC34268GFr.A01(AbstractC93724aA.A00(216)));
                    if (strA003 == null) {
                        strA003 = "none";
                    }
                    sendTamXMAMessageParams = new SendTamXMAMessageParams(i == -1 ? null : Integer.valueOf(i), i2 == -1 ? null : Integer.valueOf(i2), i3 != -1 ? Integer.valueOf(i3) : null, j == -1 ? null : Long.valueOf(j), strA003, A00(bundle, AbstractC76793hO.A00(705)), A00(bundle, AbstractC76793hO.A00(701)), A00(bundle, AbstractC76793hO.A00(702)), A00(bundle, AbstractC76793hO.A00(703)), A00(bundle, AbstractC76793hO.A00(713)), A00(bundle, AbstractC76793hO.A00(710)), A00(bundle, AbstractC76793hO.A00(716)), null, A00(bundle, AbstractC76793hO.A00(707)), A00(bundle, AbstractC76793hO.A00(704)), null, null, null, null, null, bundle.getStringArrayList(AbstractC34268GFr.A01(AbstractC76793hO.A00(715))), i4, i5, bundle.getBoolean(AbstractC34268GFr.A01(AbstractC76793hO.A00(708))));
                }
            }
            String strA004 = AbstractC93724aA.A00(202);
            share = new Share(null, bundle.getParcelable(strA004) != null ? (XMAInformTreatmentParams) bundle.getParcelable(strA004) : null, openGraphActionRobotext, sendTamXMAMessageParams, null, string15, string, null, string16, string12, string17, string14, string11, string8, string10, string9, string13, string2, arrayListA0t, listEmptyList);
            NavigationTrigger navigationTriggerA00 = AbstractC34291GGt.A00(bundle, A00);
            if (share.A0B != null && share.A0H == null) {
                return null;
            }
            String strA005 = AbstractC76793hO.A00(482);
            string3 = !bundle.containsKey(strA005) ? bundle.getString(strA005) : null;
            String strA006 = AbstractC76793hO.A00(480);
            string4 = !bundle.containsKey(strA006) ? bundle.getString(strA006) : null;
            String strA007 = AbstractC76793hO.A00(481);
            string5 = !bundle.containsKey(strA007) ? bundle.getString(strA007) : null;
            String strA008 = AbstractC76793hO.A00(11);
            string6 = !bundle.containsKey(strA008) ? bundle.getString(strA008) : null;
            string7 = !bundle.containsKey("share_media_url") ? bundle.getString("share_media_url") : null;
            String strA009 = AbstractC76793hO.A00(17);
            String string18 = !bundle.containsKey(strA009) ? bundle.getString(strA009) : null;
            navigationTriggerA06 = ECL.A06(bundle, navigationTriggerA00);
            if (string3 != null && string4 == null && string5 == null && string6 == null && string7 == null && string18 == null) {
                facebookStoryIntentModel = new FacebookStoryIntentModel();
                facebookStoryIntentModel.A00 = share;
                facebookStoryIntentModel.A01 = navigationTriggerA06;
                string18 = null;
                facebookStoryIntentModel.A04 = null;
                facebookStoryIntentModel.A02 = null;
                facebookStoryIntentModel.A03 = null;
                facebookStoryIntentModel.A05 = null;
                facebookStoryIntentModel.A07 = null;
            } else {
                facebookStoryIntentModel = new FacebookStoryIntentModel();
                facebookStoryIntentModel.A00 = share;
                facebookStoryIntentModel.A01 = navigationTriggerA06;
                facebookStoryIntentModel.A04 = string3;
                facebookStoryIntentModel.A02 = string4;
                facebookStoryIntentModel.A03 = string5;
                facebookStoryIntentModel.A05 = string6;
                facebookStoryIntentModel.A07 = string7;
            }
            facebookStoryIntentModel.A06 = string18;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return facebookStoryIntentModel;
        }
        string = null;
        string2 = null;
        if (bundle.containsKey("attribution_id_v2")) {
            string = AbstractC33350Fo5.A00(bundle.getString("attribution_id_v2")).shareType;
        }
        String strA0010 = AnonymousClass000.A00(79);
        if (!bundle.containsKey(strA0010)) {
        }
        if (!bundle.containsKey("fb_sharing_logging_share_session_id")) {
        }
        String strA0022 = AbstractC76793hO.A00(484);
        if (!bundle.containsKey(strA0022)) {
        }
        if (!bundle.containsKey("navigation_chain")) {
        }
        C24750yX.A0C(Collections.emptyList());
        List listEmptyList2 = Collections.emptyList();
        C24750yX.A0C(listEmptyList2);
        String string122 = bundle.getString(AbstractC76793hO.A00(483));
        String string132 = bundle.getString("share_fbid");
        String string142 = bundle.getString("share_title");
        String string152 = bundle.getString("share_caption");
        String string162 = bundle.getString(AbstractC76793hO.A00(656));
        String string172 = bundle.getString(AbstractC76793hO.A00(660));
        OpenGraphActionRobotext openGraphActionRobotext2 = new OpenGraphActionRobotext(bundle.getString(AbstractC76793hO.A00(659)), C17700kr.A00);
        if (C18N.A1X(C1CO.A08(), 36319222707534963L)) {
        }
        String strA0042 = AbstractC93724aA.A00(202);
        share = new Share(null, bundle.getParcelable(strA0042) != null ? (XMAInformTreatmentParams) bundle.getParcelable(strA0042) : null, openGraphActionRobotext2, sendTamXMAMessageParams, null, string152, string, null, string162, string122, string172, string142, string11, string8, string10, string9, string132, string2, arrayListA0t, listEmptyList2);
        NavigationTrigger navigationTriggerA002 = AbstractC34291GGt.A00(bundle, A00);
        if (share.A0B != null) {
        }
        String strA0052 = AbstractC76793hO.A00(482);
        if (!bundle.containsKey(strA0052)) {
        }
        String strA0062 = AbstractC76793hO.A00(480);
        if (!bundle.containsKey(strA0062)) {
        }
        String strA0072 = AbstractC76793hO.A00(481);
        if (!bundle.containsKey(strA0072)) {
        }
        String strA0082 = AbstractC76793hO.A00(11);
        if (!bundle.containsKey(strA0082)) {
        }
        if (!bundle.containsKey("share_media_url")) {
        }
        String strA0092 = AbstractC76793hO.A00(17);
        if (!bundle.containsKey(strA0092)) {
        }
        navigationTriggerA06 = ECL.A06(bundle, navigationTriggerA002);
        if (string3 != null) {
            facebookStoryIntentModel = new FacebookStoryIntentModel();
            facebookStoryIntentModel.A00 = share;
            facebookStoryIntentModel.A01 = navigationTriggerA06;
            facebookStoryIntentModel.A04 = string3;
            facebookStoryIntentModel.A02 = string4;
            facebookStoryIntentModel.A03 = string5;
            facebookStoryIntentModel.A05 = string6;
            facebookStoryIntentModel.A07 = string7;
        }
        facebookStoryIntentModel.A06 = string18;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return facebookStoryIntentModel;
    }
}
