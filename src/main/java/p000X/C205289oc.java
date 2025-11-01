package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oc */
/* loaded from: classes5.dex */
public final class C205289oc {
    public final C200729fi A00;

    public C205289oc(Context context, C0X0 c0x0, FbUserSession fbUserSession, EnumC28011By enumC28011By, Message message, C8YU c8yu, ThreadSummary threadSummary, User user, String str) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        C200729fi c200729fi = new C200729fi();
        c200729fi.A03 = C1Y9.A02;
        c200729fi.A09 = C1YE.A01;
        c200729fi.A02 = fbUserSession;
        c200729fi.A00 = context;
        c200729fi.A0A = user;
        c200729fi.A05 = enumC28011By;
        c200729fi.A01 = c0x0;
        c200729fi.A08 = threadSummary;
        c200729fi.A06 = message;
        c200729fi.A07 = c8yu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c200729fi;
    }
}
