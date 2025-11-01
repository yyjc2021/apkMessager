package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.7BU */
/* loaded from: classes4.dex */
public abstract class C7BU {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C114015Wm A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, MigColorScheme migColorScheme, EA0 ea0, boolean z) {
        boolean z2;
        int iA01 = ((C30400ELj) AbstractC272018e.A05(81996)).A01(threadKey);
        if (iA01 != 0) {
            z2 = iA01 == 6;
        }
        EnumC34131dQ enumC34131dQ = (z || !z2) ? EnumC34131dQ.A15 : EnumC34131dQ.A14;
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        int i = AbstractC93944aY.A00;
        C141436jZ c141436jZ = new C141436jZ(context.getResources().getString(2132029314));
        c141436jZ.A06 = migColorScheme;
        c141436jZ.A00 = c45761zkA0O.A04(enumC34131dQ);
        c141436jZ.A04 = new DSB(2, context, fbUserSession, ea0, threadKey);
        return new C114015Wm(c141436jZ);
    }
}
