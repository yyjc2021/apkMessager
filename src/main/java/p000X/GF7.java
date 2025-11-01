package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class GF7 {
    public static final void A00(Context context, FbUserSession fbUserSession, C5QF c5qf, Message message, MontageCard montageCard, String str, String str2, String str3, String str4, Map map, boolean z) {
        C32974FgS c32974FgS = (C32974FgS) AbstractC272018e.A07(context, 99188);
        List listEmptyList = Collections.emptyList();
        C24750yX.A0C(listEmptyList);
        List listEmptyList2 = Collections.emptyList();
        C24750yX.A0C(listEmptyList2);
        Share share = new Share(null, null, null, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, listEmptyList, listEmptyList2);
        String str5 = montageCard.A0G;
        c5qf.A1k = str5;
        c5qf.A0S = GF5.A00(null, share, c32974FgS.A00(fbUserSession, montageCard, str2, str3, str4, z));
        c5qf.A1j = montageCard.A0I;
        MontageUser montageUser = montageCard.A08;
        c5qf.A1m = montageUser != null ? montageUser.A01.f3830id : null;
        ImmutableMap.Builder builderA15 = ECF.A15();
        builderA15.putAll(message.A1C);
        String str6 = montageCard.A0J;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        c2l6A0v.A0r("message_id", str5);
        if (str6 != null) {
            c2l6A0v.A0r("story_type", str6);
        }
        c5qf.A0K(ECF.A16(builderA15, "montage_reply_data", C24750yX.A03(c2l6A0v)));
        if (map != null) {
            c5qf.A0J(map);
        }
    }

    public static final void A01(Map map) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (builder.build().isEmpty()) {
            return;
        }
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C77173i9 c77173i9A0i = ECG.A0i();
        C4GG c4ggA0e = C18N.A0e(immutableListA01);
        while (c4ggA0e.hasNext()) {
            c77173i9A0i.A0h(new C2R9(AnonymousClass001.A0h(c4ggA0e)));
        }
        map.put("montage_supported_features", C24750yX.A03(c77173i9A0i));
    }
}
