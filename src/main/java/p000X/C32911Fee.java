package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowConfigModel;
import com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowRealTimeFetchParam;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collection;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fee */
/* loaded from: classes7.dex */
public final class C32911Fee {
    public C1Ae A00;
    public C273418w A01;
    public C273418w A02;
    public C31351Sk A03;

    /* JADX WARN: Removed duplicated region for block: B:86:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Intent A00(Context context, Intent intent, FbUserSession fbUserSession, boolean z) {
        Parcelable parcelableAIP;
        boolean z2;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        intent.getStringExtra("ShareType");
        intent.getStringExtra(AbstractC76793hO.A00(17));
        Bundle extras = intent.getExtras();
        if (extras == null) {
            throw AnonymousClass001.A0O();
        }
        Intent className = AbstractC76803hP.A03().setClassName(context, "com.facebook.messaging.sharing.broadcastflow.BroadcastFlowActivity");
        C24750yX.A0C(className);
        if (extras.containsKey("extra_share_model")) {
            parcelableAIP = extras.getParcelable("extra_share_model");
            C24750yX.A0K(parcelableAIP, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel");
        } else {
            C34105G5m c34105G5m = (C34105G5m) C273418w.A0D(this.A02);
            ImmutableMap immutableMapA16 = c34105G5m.A00;
            if (immutableMapA16 == null) {
                ImmutableMap.Builder builderA15 = ECF.A15();
                builderA15.put("ShareType.forward", c34105G5m.A08);
                builderA15.put(AbstractC76793hO.A00(54), c34105G5m.A07);
                builderA15.put("ShareType.urlShare", c34105G5m.A06);
                builderA15.put("ShareType.montage", c34105G5m.A0A);
                builderA15.put("ShareType.games", c34105G5m.A09);
                C0M4 c0m4 = c34105G5m.A04.A00;
                builderA15.put("ShareType.platformLinkShare", c0m4.get());
                builderA15.put("ShareType.platformExtensionOpenGraph", c0m4.get());
                builderA15.put("ShareType.platformExtension", C273418w.A0D(c34105G5m.A03));
                builderA15.put("ShareType.speakeasyRoomShareType", C273418w.A0D(c34105G5m.A05));
                builderA15.put("ShareType.cowatchShareType", C273418w.A0D(c34105G5m.A01));
                immutableMapA16 = ECF.A16(builderA15, "ShareType.inviteLinkShareType", C273418w.A0D(c34105G5m.A02));
                c34105G5m.A00 = immutableMapA16;
            }
            if (immutableMapA16 == null) {
                throw AnonymousClass001.A0O();
            }
            InterfaceC36309HNk interfaceC36309HNk = (InterfaceC36309HNk) immutableMapA16.get(extras.getString("ShareType"));
            parcelableAIP = interfaceC36309HNk != null ? interfaceC36309HNk.AIP(extras, fbUserSession) : null;
        }
        if (parcelableAIP != null) {
            className.putExtra("extra_share_model", parcelableAIP);
            className.putExtra("is_message_forward_or_room_call_create", zA0Q);
        } else {
            className.putExtras(intent);
        }
        G13 g13 = (G13) C273418w.A0D(this.A01);
        ImmutableList immutableListA00 = G13.A00(extras, g13, "preselected_recipients");
        ImmutableList immutableListA002 = G13.A00(extras, g13, "suggested_recipients");
        ImmutableList immutableListA003 = G13.A00(extras, g13, "android.intent.extra.shortcut.ID");
        HashSet hashSetA0x = AnonymousClass001.A0x();
        hashSetA0x.addAll(immutableListA00);
        hashSetA0x.addAll(immutableListA002);
        hashSetA0x.addAll(immutableListA003);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) hashSetA0x);
        if (!immutableListA002.isEmpty()) {
            z2 = C18N.A1X(C1CO.A08(), 36312724423382597L) ? false : true;
        }
        String string = extras.getString("private_story_banner_text");
        BroadcastFlowConfigModel broadcastFlowConfigModel = new BroadcastFlowConfigModel();
        broadcastFlowConfigModel.A00 = immutableListCopyOf;
        broadcastFlowConfigModel.A02 = z2;
        broadcastFlowConfigModel.A01 = string;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        className.putExtra("extra_config_model", broadcastFlowConfigModel);
        className.putExtra("extra_config_ui_model", intent.getParcelableExtra("extra_config_ui_model"));
        className.putExtra("extra_sharable_link_options_config", intent.getBooleanExtra("extra_sharable_link_options_config", false));
        className.putExtra("extra_share_to_facebook_options_config", intent.getBooleanExtra("extra_share_to_facebook_options_config", false));
        className.setAction(intent.getAction());
        className.setDataAndType(intent.getData(), intent.getType());
        if (!z && !intent.getBooleanExtra("launch_for_result", false) && !intent.getBooleanExtra("extra_should_bcf_return_result", false)) {
            className.setFlags(402653184);
        }
        C061604x c061604x = new C061604x();
        c061604x.A01();
        if (c061604x.A00().A04(context, className, null)) {
            AbstractC76803hP.A0N(intent, className, AbstractC76793hO.A00(156));
        }
        if (intent.hasExtra("should_show_nudity_warning")) {
            className.putExtra("should_show_nudity_warning", intent.getBooleanExtra("should_show_nudity_warning", false));
        }
        AbstractC76803hP.A0O(intent, className, "extra_tracking_codes");
        AbstractC76803hP.A0O(intent, className, "fb_share_suggestion_bcf_entrypoint");
        AbstractC76803hP.A0O(intent, className, "post_owner_id");
        if (intent.hasExtra("extra_tracking_codes") && (C18N.A1X(C1CO.A08(), 36315932763236818L) || C18N.A1X(C1CO.A08(), 36315932763367891L))) {
            String strA00 = AbstractC93724aA.A00(326);
            C34093G4m c34093G4m = new C34093G4m();
            if (intent.getStringExtra("extra_tracking_codes") != null) {
                try {
                    JSONObject jSONObjectA18 = C18N.A18(intent.getStringExtra("extra_tracking_codes"));
                    if (jSONObjectA18.has("story_attachment_style")) {
                        c34093G4m.A02 = jSONObjectA18.getString("story_attachment_style");
                    }
                    if (jSONObjectA18.has("top_level_post_id")) {
                        c34093G4m.A04 = jSONObjectA18.getString("top_level_post_id");
                    }
                    if (jSONObjectA18.has(strA00)) {
                        c34093G4m.A05 = jSONObjectA18.getString(strA00);
                    }
                    if (jSONObjectA18.has("original_content_id")) {
                        c34093G4m.A00 = jSONObjectA18.getString("original_content_id");
                    }
                    if (jSONObjectA18.has("original_content_owner_id")) {
                        c34093G4m.A01 = jSONObjectA18.getString("original_content_owner_id");
                    }
                } catch (JSONException e) {
                    C18960nH.A0S("RealTimeRankingIntentParser", e, "Error parsing real time params for fb shares intent");
                }
            }
            className.putExtra("real_time_fetch_param", new BroadcastFlowRealTimeFetchParam(c34093G4m));
        }
        AbstractC76803hP.A0O(intent, className, "attribution_id_v2");
        AbstractC76803hP.A0O(intent, className, "fb_sharing_logging_share_session_id");
        if (intent.hasExtra("extra_should_bcf_skip_navigation_after_share")) {
            className.putExtra("extra_should_bcf_skip_navigation_after_share", intent.getBooleanExtra("extra_should_bcf_skip_navigation_after_share", false));
        }
        return className;
    }
}
