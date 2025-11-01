package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fte, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33676Fte {
    public final C34439GRz A00;

    public C33676Fte(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities, C33901cz c33901cz, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C34439GRz c34439GRz = new C34439GRz();
        c34439GRz.A04 = C1Y9.A02;
        c34439GRz.A00 = -1;
        c34439GRz.A0B = C1YE.A01;
        c34439GRz.A01 = context;
        c34439GRz.A09 = threadKey;
        c34439GRz.A0A = threadSummary;
        c34439GRz.A0C = user;
        c34439GRz.A02 = c0x0;
        c34439GRz.A0D = capabilities;
        c34439GRz.A0E = c33901cz;
        c34439GRz.A03 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34439GRz;
    }
}
