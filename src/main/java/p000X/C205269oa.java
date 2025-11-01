package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.GenericAdminMessageInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.9oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C205269oa {
    public final C200769fo A00;

    public C205269oa(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, GenericAdminMessageInfo genericAdminMessageInfo, ThreadKey threadKey, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, String str, String str2) {
        if (!str.equals("AdminMessages")) {
            throw C18P.A0h(str);
        }
        C200769fo c200769fo = new C200769fo();
        c200769fo.A03 = C1Y9.A02;
        c200769fo.A0C = C1YE.A01;
        c200769fo.A00 = context;
        c200769fo.A08 = genericAdminMessageInfo;
        c200769fo.A0T = str2;
        c200769fo.A09 = threadKey;
        c200769fo.A0A = threadSummary;
        c200769fo.A01 = c0x0;
        c200769fo.A0D = interfaceC165037nE;
        c200769fo.A04 = interfaceC187048r6;
        c200769fo.A02 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c200769fo;
    }
}
