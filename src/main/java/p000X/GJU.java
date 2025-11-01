package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GJU {
    public static final ImmutableList A00(ImmutableList immutableList) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String strA11 = ECI.A11(c4ggA0e);
            if (strA11 != null) {
                builder.add((Object) strA11);
            }
        }
        return C1C4.A01(builder);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0043 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, boolean z) {
        boolean z2;
        boolean zA01;
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0W(context, threadKey, capabilities);
        if (threadSummary != null) {
            z2 = C2P5.A0G(threadSummary);
        }
        int i = z ? 24 : 25;
        AbstractC272018e.A05(131336);
        C2M9 c2m9 = threadKey.A06;
        if (c2m9 != null) {
            int iOrdinal = c2m9.ordinal();
            if (iOrdinal != 12) {
                if (iOrdinal == 13) {
                    zA01 = C2W8.A00();
                }
                if (capabilities.A00(i)) {
                }
            } else {
                zA01 = C2W8.A01();
            }
            if (zA01) {
            }
        } else if (capabilities.A00(i)) {
            if (!ECJ.A1U(threadSummary) && !z2) {
                if (z) {
                    if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 37)) {
                    }
                }
                return true;
            }
        }
        return false;
    }
}
