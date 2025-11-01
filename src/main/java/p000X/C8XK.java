package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadview.plugins.defaults.usertileview.UserTileViewImplementation;
import com.facebook.user.model.UserKey;

/* renamed from: X.8XK, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8XK {
    public UserTileViewImplementation A00;
    public Object A01;
    public Object A02;
    public final Context A03;
    public final FbUserSession A04;
    public final Message A06;
    public final ThreadKey A07;
    public final ThreadSummary A08;
    public final UserKey A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final C4H2 A05 = C1Y9.A02;
    public final C1YE A09 = C1YE.A01;

    public C8XK(Context context, FbUserSession fbUserSession, Message message, ThreadKey threadKey, ThreadSummary threadSummary, UserKey userKey, String str, String str2, String str3) {
        this.A03 = context;
        this.A06 = message;
        this.A0A = userKey;
        this.A0D = str;
        this.A07 = threadKey;
        this.A0B = str2;
        this.A0C = str3;
        this.A08 = threadSummary;
        this.A04 = fbUserSession;
    }
}
