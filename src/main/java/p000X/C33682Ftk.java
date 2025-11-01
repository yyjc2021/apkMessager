package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33682Ftk {
    public final GJI A00;

    public C33682Ftk(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, HRZ hrz, User user, Capabilities capabilities, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        GJI gji = new GJI();
        gji.A03 = C1Y9.A02;
        gji.A00 = -1;
        gji.A06 = C1YE.A01;
        gji.A01 = context;
        gji.A02 = fbUserSession;
        gji.A04 = threadKey;
        gji.A05 = threadSummary;
        gji.A0A = user;
        gji.A09 = hrz;
        gji.A0B = capabilities;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gji;
    }
}
