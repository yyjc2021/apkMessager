package com.facebook.messaging.communitymessaging.intent;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.io.Serializable;
import p000X.AbstractC76803hP;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C18M;
import p000X.EnumC28021Bz;

/* loaded from: classes3.dex */
public final class CommunitySubThreadIntentHandler {
    public Intent A00(Intent intent) throws NumberFormatException {
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        try {
            String queryParameter = data.getQueryParameter(C18M.A00(57));
            if (queryParameter == null) {
                throw AnonymousClass001.A0O();
            }
            ThreadKey threadKeyA06 = ThreadKey.A06(Long.parseLong(queryParameter));
            String queryParameter2 = data.getQueryParameter(AbstractC93724aA.A00(194));
            ThreadKey threadKeyA05 = queryParameter2 == null ? null : ThreadKey.A05(Long.parseLong(queryParameter2));
            String queryParameter3 = data.getQueryParameter("group_id");
            String queryParameter4 = data.getQueryParameter("community_id");
            if (queryParameter3 != null) {
                Long.parseLong(queryParameter3);
            }
            if (queryParameter4 != null) {
                Long.parseLong(queryParameter4);
            }
            Serializable serializableExtra = Build.VERSION.SDK_INT >= 33 ? intent.getSerializableExtra("extra_thread_view_source", EnumC28021Bz.class) : intent.getSerializableExtra("extra_thread_view_source");
            EnumC28021Bz enumC28021Bz = EnumC28021Bz.A0g;
            Intent intentA03 = AbstractC76803hP.A03();
            if (serializableExtra == enumC28021Bz) {
                intentA03.putExtra("intent_handler_delegate_method", "openThreadWithThreadKey");
                intentA03.putExtra("intent_handler_delegate_arg1", threadKeyA06);
                return intentA03;
            }
            intentA03.putExtra("intent_handler_delegate_method", "openCommunitySubThread");
            intentA03.putExtra("intent_handler_delegate_arg1", threadKeyA06);
            intentA03.putExtra("intent_handler_delegate_arg2", threadKeyA05);
            intentA03.putExtra("intent_handler_delegate_arg3", queryParameter3);
            intentA03.putExtra("intent_handler_delegate_arg4", queryParameter4);
            return intentA03;
        } catch (Exception e) {
            C18960nH.A0H("CommunitySubThreadIntentHandler", AnonymousClass001.A0Z(data, "Failed to parse URI: ", AnonymousClass001.A0k()), e);
            return null;
        }
    }
}
