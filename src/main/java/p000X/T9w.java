package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class T9w {
    public final InterfaceC162047i6 A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public T9w(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary, User user, C34441dx c34441dx, C33901cz c33901cz, String str) {
        C58833TdR c58833TdR;
        switch (str.hashCode()) {
            case -552510078:
                if (str.equals(AbstractC93724aA.A00(815))) {
                    C58834TdS c58834TdS = new C58834TdS();
                    c58834TdS.A02 = C1Y9.A02;
                    c58834TdS.A0A = C1YE.A01;
                    c58834TdS.A00 = context;
                    c58834TdS.A09 = threadSummary;
                    c58834TdS.A0D = c34441dx;
                    c58834TdS.A01 = fbUserSession;
                    c58834TdS.A0C = user;
                    c58834TdS.A0E = c33901cz;
                    c58833TdR = c58834TdS;
                    break;
                }
                throw C18P.A0h(str);
            case 64897:
                if (str.equals("ALL")) {
                    C58835TdT c58835TdT = new C58835TdT();
                    c58835TdT.A02 = C1Y9.A02;
                    c58835TdT.A0X = C1YE.A01;
                    c58835TdT.A00 = context;
                    c58835TdT.A0W = threadSummary;
                    c58835TdT.A0a = c34441dx;
                    c58835TdT.A01 = fbUserSession;
                    c58835TdT.A0Z = user;
                    c58835TdT.A0b = c33901cz;
                    c58833TdR = c58835TdT;
                    break;
                }
                throw C18P.A0h(str);
            case 1249280224:
                if (str.equals(AbstractC93724aA.A00(816))) {
                    C58833TdR c58833TdR2 = new C58833TdR();
                    c58833TdR2.A02 = C1Y9.A02;
                    c58833TdR2.A08 = C1YE.A01;
                    c58833TdR2.A00 = context;
                    c58833TdR2.A07 = threadSummary;
                    c58833TdR2.A0B = c34441dx;
                    c58833TdR2.A01 = fbUserSession;
                    c58833TdR2.A0A = user;
                    c58833TdR2.A0C = c33901cz;
                    c58833TdR = c58833TdR2;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c58833TdR;
    }
}
