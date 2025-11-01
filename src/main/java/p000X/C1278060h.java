package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;

/* renamed from: X.60h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1278060h implements InterfaceC09450Kv, CallerContextable {
    public static final String __redex_internal_original_name = "MontageMentionSendReceiver";
    public NavigationTrigger A00;
    public final FbUserSession A01;

    public C1278060h(FbUserSession fbUserSession, NavigationTrigger navigationTrigger) {
        this.A01 = fbUserSession;
        this.A00 = navigationTrigger;
    }

    @Override // p000X.InterfaceC09450Kv
    public void CO9(final Context context, Intent intent, C0NL c0nl) {
        int i;
        int iA00 = C0D8.A00(992217019);
        if (this.A00 == null) {
            this.A00 = NavigationTrigger.A01(null, "thread_view_messages_fragment_unknown", "messenger_inbox:in_thread");
        }
        final Message message = (Message) intent.getParcelableExtra(AbstractC76793hO.A00(185));
        ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("mention_ids");
        final String stringExtra = intent.getStringExtra(C18M.A00(493));
        final String stringExtra2 = intent.getStringExtra("thumbnail_url");
        final String stringExtra3 = intent.getStringExtra(C18M.A00(586));
        final String stringExtra4 = intent.getStringExtra("story_id");
        final boolean booleanExtra = intent.getBooleanExtra(C18M.A00(1569), false);
        if (this.A00 == null || message == null || stringArrayListExtra == null || stringArrayListExtra.isEmpty() || stringExtra == null || stringExtra2 == null || stringExtra3 == null || stringExtra3.isEmpty()) {
            C18960nH.A0F(__redex_internal_original_name, "Unable to send montage mention xma to E2EE thread due to missing required params");
            i = -1815052813;
        } else {
            final C112695Px c112695Px = (C112695Px) AbstractC272018e.A07(context, 82912);
            final ExecutorService executorService = (ExecutorService) C272118f.A01(16437);
            final ImmutableMap immutableMap = message.A1B;
            Iterator<String> it = stringArrayListExtra.iterator();
            while (it.hasNext()) {
                final UserKey userKeyA0a = C18N.A0a(AnonymousClass001.A0h(it));
                FbUserSession fbUserSession = this.A01;
                User userA00 = ((C48332Ba) C1C7.A04(fbUserSession, 65744)).A00(userKeyA0a);
                final String strA00 = userA00 != null ? userA00.A0a.A00() : "";
                ((C2BR) AbstractC272018e.A07(context, 66826)).A00(context, fbUserSession, userKeyA0a).A02(new InterfaceC75793dd() { // from class: X.GkT
                    @Override // p000X.InterfaceC75793dd
                    public final void CQL(User user) {
                        C1278060h c1278060h = this;
                        C112695Px c112695Px2 = c112695Px;
                        Context context2 = context;
                        String str = stringExtra;
                        Message message2 = message;
                        ImmutableMap immutableMap2 = immutableMap;
                        String str2 = strA00;
                        String str3 = stringExtra2;
                        String str4 = stringExtra3;
                        UserKey userKey = userKeyA0a;
                        String str5 = stringExtra4;
                        boolean z = booleanExtra;
                        ExecutorService executorService2 = executorService;
                        if (user != null) {
                            C1E6.A0E(new C35953H8r(context2, message2, c1278060h, userKey, immutableMap2, str, str2, str3, str4, str5, z), c112695Px2.A04(c1278060h.A01, user, false), executorService2);
                        }
                    }
                });
            }
            i = 185942257;
        }
        C0D8.A01(i, iA00);
    }
}
