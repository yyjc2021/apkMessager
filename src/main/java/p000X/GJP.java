package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class GJP {
    public static final C30604EVu A00(Pj8 pj8, CLR clr, ThreadKey threadKey, Integer num, Integer num2, Integer num3, Long l, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, ArrayList arrayList, boolean z) {
        C30604EVu c30604EVu = new C30604EVu();
        int iA00 = AbstractC33026Fie.A00(C0RG.A00);
        if (z) {
            iA00 = AbstractC33026Fie.A00(C0RG.A0C);
        }
        if ((threadKey != null ? threadKey.A06 : null) == C2M9.A0C) {
            iA00 = AbstractC33026Fie.A00(C0RG.A01);
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("session_id", str);
        ECF.A1K(bundleA0G, threadKey);
        if (str2 != null) {
            bundleA0G.putString("group_id", str2);
        }
        bundleA0G.putString("fragment_layout_mode", AbstractC33025Fid.A00(num2));
        if (num != null) {
            bundleA0G.putInt("preset_source", num.intValue());
        }
        if (num3 != null) {
            bundleA0G.putInt("group_thread_results_surface", AbstractC33074FjW.A00(num3));
        }
        if (l != null) {
            bundleA0G.putLong("suggested_group_thread_result_id", l.longValue());
        }
        bundleA0G.putString("page_title", str3);
        bundleA0G.putString("logging_title", str4);
        bundleA0G.putSerializable("entry_point", clr);
        bundleA0G.putString("member_selection_mode", num2 == C0RG.A01 ? "SELECTED" : "NONE");
        bundleA0G.putInt("is_community_channel", iA00);
        bundleA0G.putString("search_session_id", str5);
        if (str6 != null) {
            bundleA0G.putString("invite_link", str6);
        }
        bundleA0G.putParcelable("channel_creation_view_state", null);
        if (str7 != null) {
            bundleA0G.putString("composer_prefill_text", str7);
        }
        if (arrayList != null) {
            bundleA0G.putParcelableArrayList("selected_group_threads", arrayList);
        }
        if (str8 != null) {
            bundleA0G.putString("community_image_url", str8);
        }
        bundleA0G.putSerializable("creation_flow_entrypoint", pj8);
        c30604EVu.setArguments(bundleA0G);
        return c30604EVu;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Context context, FbUserSession fbUserSession, InterfaceC875145m interfaceC875145m, CLR clr, ThreadKey threadKey, Long l, String str, String str2, String str3, String str4, String str5, String str6, int i, boolean z) {
        Integer num;
        AbstractC93764aE.A13(context, str, interfaceC875145m);
        AbstractC93754aD.A1M(clr, str3);
        AbstractC165637oT.A1O(str4, str5);
        C24750yX.A0G(fbUserSession, 11);
        C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession, 67855);
        if (i != CommunityMemberListSource.A08.value || AbstractC18180ln.A0g(str5) == null) {
            num = C0RG.A01;
        } else {
            if ((threadKey != null ? threadKey.A06 : null) == C2M9.A0C || ((C52712Wn) c29931LmA0L.get()).A00(57, Long.parseLong(str5))) {
                num = C0RG.A0j;
            }
        }
        interfaceC875145m.DA5(A00(Pj8.A0u, clr, threadKey, Integer.valueOf(i), num, null, l, str, str2, str3, str4, str6, null, null, null, null, z), num == C0RG.A0j ? "OmnipickerInviteToChannelFragment_fb_preset_invite_flow" : "OmnipickerInviteToChannelFragment_bulk_invite");
    }
}
