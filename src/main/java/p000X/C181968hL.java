package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.8hL */
/* loaded from: classes5.dex */
public final class C181968hL {
    public final C273418w A00 = C273518x.A00(16710);

    public final C114015Wm A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadKey threadKey2, MigColorScheme migColorScheme, long j) {
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(context.getResources().getString(2132034526));
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A00 = ((C45761zk) this.A00.A00.get()).A05(EnumC34131dQ.A3i, EnumC45771zl.SIZE_32);
        c141436jZ.A08 = "thread_view_title_bar_channel_invite_button";
        c141436jZ.A04 = new C22774ArR(context, fbUserSession, threadKey, threadKey2, this, j);
        return new C114015Wm(c141436jZ);
    }
}
