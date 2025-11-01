package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftf, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33677Ftf {
    public final GT8 A00;

    public C33677Ftf(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, User user, Capabilities capabilities, C33901cz c33901cz, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        GT8 gt8 = new GT8();
        gt8.A03 = C1Y9.A02;
        gt8.A00 = -1;
        gt8.A0C = C1YE.A01;
        gt8.A01 = context;
        gt8.A0A = threadKey;
        gt8.A0B = threadSummary;
        gt8.A0H = user;
        gt8.A0I = capabilities;
        gt8.A0J = c33901cz;
        gt8.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = gt8;
    }
}
