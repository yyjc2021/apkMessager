package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* renamed from: X.MmY, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47688MmY {
    public final C46901MVm A00;

    public C47688MmY(Context context, FbUserSession fbUserSession, C48028MsM c48028MsM, ThreadSummary threadSummary, InterfaceC165037nE interfaceC165037nE, InterfaceC1519378y interfaceC1519378y, Capabilities capabilities, String str) {
        if (!AbstractC22352AkD.A1Z(str)) {
            throw C18P.A0h(str);
        }
        C46901MVm c46901MVm = new C46901MVm();
        c46901MVm.A02 = C1Y9.A02;
        c46901MVm.A05 = C1YE.A01;
        c46901MVm.A00 = context;
        c46901MVm.A04 = threadSummary;
        c46901MVm.A03 = c48028MsM;
        c46901MVm.A06 = interfaceC165037nE;
        c46901MVm.A01 = fbUserSession;
        c46901MVm.A08 = capabilities;
        c46901MVm.A07 = interfaceC1519378y;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = c46901MVm;
    }
}
