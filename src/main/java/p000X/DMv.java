package p000X;

import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.messaging.communitymessaging.events.extension.LegacyCommunityEventExtensionParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.publicchats.plugins.events.createeventcomposerentrypoint.params.PublicChatsEventExtensionParams;
import java.lang.ref.WeakReference;
import java.util.Calendar;

/* loaded from: classes6.dex */
public final class DMv implements InterfaceC164217lm {
    @Override // p000X.InterfaceC164217lm
    public C62082rd AnQ(Parcelable parcelable) {
        C25664C0w c25664C0w;
        Bundle bundleA0G;
        if (parcelable instanceof PublicChatsEventExtensionParams) {
            int i = B4N.A09;
            ThreadKey threadKey = ((PublicChatsEventExtensionParams) parcelable).A00;
            Pi7 pi7 = Pi7.A04;
            C24750yX.A0G(threadKey, 0);
            c25664C0w = new C25664C0w();
            bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("arg_thread_key", threadKey);
            bundleA0G.putString("arg_event_thread_type", "PUBLIC_CHATS");
            bundleA0G.putSerializable("arg_creation_entrypoint", pi7);
        } else {
            C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.communitymessaging.events.extension.LegacyCommunityEventExtensionParams");
            LegacyCommunityEventExtensionParams legacyCommunityEventExtensionParams = (LegacyCommunityEventExtensionParams) parcelable;
            int i2 = B4N.A09;
            long j = legacyCommunityEventExtensionParams.A00;
            ThreadKey threadKey2 = legacyCommunityEventExtensionParams.A02;
            Pi7 pi72 = legacyCommunityEventExtensionParams.A01;
            Calendar calendar = legacyCommunityEventExtensionParams.A05;
            String str = legacyCommunityEventExtensionParams.A03;
            C18P.A1I(threadKey2, pi72);
            c25664C0w = new C25664C0w();
            bundleA0G = C18N.A0G();
            bundleA0G.putLong("arg_community_id", j);
            bundleA0G.putParcelable("arg_thread_key", threadKey2);
            bundleA0G.putString("arg_event_thread_type", "COMMUNITY_MESSAGING");
            bundleA0G.putSerializable("arg_creation_entrypoint", pi72);
            bundleA0G.putSerializable("arg_start_date_time", calendar);
            bundleA0G.putString("arg_initial_event_name", str);
        }
        c25664C0w.setArguments(bundleA0G);
        return c25664C0w;
    }

    @Override // p000X.InterfaceC164217lm
    public EnumC32538FOo AnS() {
        return EnumC32538FOo.A0C;
    }

    @Override // p000X.InterfaceC164217lm
    public /* synthetic */ C62082rd AnT(Parcelable parcelable, WeakReference weakReference) {
        return null;
    }
}
