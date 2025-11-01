package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ftm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33684Ftm {
    public final HQU A00;

    /* JADX WARN: Multi-variable type inference failed */
    public C33684Ftm(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, Message message, ThreadSummary threadSummary, C6U0 c6u0, Capabilities capabilities, C33901cz c33901cz, String str) {
        C34767Gey c34767Gey;
        if (str.equals("Messages")) {
            C34767Gey c34767Gey2 = new C34767Gey();
            c34767Gey2.A04 = C1Y9.A02;
            c34767Gey2.A00 = -1;
            c34767Gey2.A08 = C1YE.A01;
            c34767Gey2.A01 = context;
            c34767Gey2.A06 = message;
            c34767Gey2.A0A = capabilities;
            c34767Gey2.A07 = threadSummary;
            c34767Gey2.A09 = c6u0;
            c34767Gey2.A05 = interfaceC187048r6;
            c34767Gey2.A0B = c33901cz;
            c34767Gey2.A03 = fbUserSession;
            c34767Gey2.A02 = lifecycleOwner;
            c34767Gey = c34767Gey2;
        } else {
            if (!str.equals(AbstractC93724aA.A00(696))) {
                throw C18P.A0h(str);
            }
            C34766Gex c34766Gex = new C34766Gex();
            c34766Gex.A04 = C1Y9.A02;
            c34766Gex.A00 = -1;
            c34766Gex.A08 = C1YE.A01;
            c34766Gex.A01 = context;
            c34766Gex.A06 = message;
            c34766Gex.A0A = capabilities;
            c34766Gex.A07 = threadSummary;
            c34766Gex.A09 = c6u0;
            c34766Gex.A05 = interfaceC187048r6;
            c34766Gex.A0B = c33901cz;
            c34766Gex.A03 = fbUserSession;
            c34766Gex.A02 = lifecycleOwner;
            c34767Gey = c34766Gex;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c34767Gey;
    }
}
