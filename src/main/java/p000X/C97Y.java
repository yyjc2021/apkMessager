package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.97Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C97Y {
    public final InterfaceC22223Ai0 A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C97Y(Context context, AbstractC10740Re abstractC10740Re, C0X0 c0x0, C0X0 c0x02, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThreadKey threadKey, ThreadSummary threadSummary, Capabilities capabilities, String str) {
        InterfaceC22223Ai0 dHu;
        switch (str.hashCode()) {
            case 2106303:
                if (str.equals("Core")) {
                    dHu = new C34712Ge4(context, abstractC10740Re, c0x0, c0x02, fbUserSession, interfaceC187048r6, threadKey, threadSummary, capabilities);
                    break;
                }
                throw C18P.A0h(str);
            case 271076033:
                if (str.equals("CommunityChat")) {
                    dHu = new C34711Ge3(context, abstractC10740Re, c0x0, c0x02, fbUserSession, interfaceC187048r6, threadKey, threadSummary, capabilities);
                    break;
                }
                throw C18P.A0h(str);
            case 586338158:
                if (str.equals("Public_Chat")) {
                    dHu = new DHu(context, abstractC10740Re, c0x0, c0x02, fbUserSession, interfaceC187048r6, threadKey, threadSummary, capabilities);
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = dHu;
    }
}
