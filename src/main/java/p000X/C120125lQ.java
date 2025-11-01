package p000X;

import android.content.Context;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.5lQ */
/* loaded from: classes4.dex */
public final class C120125lQ extends AbstractC152327Ap {
    public final ThreadKey A00;
    public final String A01;
    public final Context A02;

    public C120125lQ(Context context, ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 2);
        this.A02 = context;
        this.A00 = threadKey;
        this.A01 = AbstractC10760Rg.A0V("MsysMailboxData", threadKey.hashCode());
    }
}
